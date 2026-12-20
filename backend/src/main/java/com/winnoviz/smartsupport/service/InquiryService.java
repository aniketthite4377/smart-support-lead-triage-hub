package com.winnoviz.smartsupport.service;

import com.winnoviz.smartsupport.ai.AiClassificationResponse;
import com.winnoviz.smartsupport.ai.GeminiService;
import com.winnoviz.smartsupport.dto.CreateInquiryRequest;
import com.winnoviz.smartsupport.dto.InquiryResponse;
import com.winnoviz.smartsupport.inquiry.Inquiry;
import com.winnoviz.smartsupport.inquiry.InquiryCategory;
import com.winnoviz.smartsupport.inquiry.InquiryUrgency;
import com.winnoviz.smartsupport.inquiry.InquiryStatus;
import com.winnoviz.smartsupport.repository.InquiryRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class InquiryService {

    private static final Logger logger =
            LoggerFactory.getLogger(InquiryService.class);

    private final InquiryRepository inquiryRepository;
    private final GeminiService geminiService;

    public InquiryService(
            InquiryRepository inquiryRepository,
            GeminiService geminiService) {

        this.inquiryRepository = inquiryRepository;
        this.geminiService = geminiService;
    }

    public InquiryResponse createInquiry(CreateInquiryRequest request) {

        String email = normalize(request.getEmail());
        String phone = normalize(request.getPhone());

        if (email == null && phone == null) {
            throw new IllegalArgumentException(
                    "At least one contact method is required"
            );
        }

        Inquiry inquiry = new Inquiry();

        inquiry.setCustomerName(request.getCustomerName().trim());
        inquiry.setEmail(email);
        inquiry.setPhone(phone);
        inquiry.setMessage(request.getMessage().trim());

        try {

            AiClassificationResponse aiResponse =
                    geminiService.classifyInquiry(inquiry.getMessage());

            inquiry.setCategory(aiResponse.getCategory());
            inquiry.setUrgency(aiResponse.getUrgency());
            inquiry.setSummary(aiResponse.getSummary());
            inquiry.setSuggestedReply(aiResponse.getSuggestedReply());

            logger.info(
                    "Gemini classification successful. Category: {}, Urgency: {}",
                    aiResponse.getCategory(),
                    aiResponse.getUrgency()
            );

        } catch (Exception ex) {

            logger.error(
                    "Gemini classification failed. Applying manual review fallback.",
                    ex
            );

            inquiry.setCategory(InquiryCategory.NEEDS_MANUAL_REVIEW);
            inquiry.setUrgency(InquiryUrgency.MEDIUM);

            inquiry.setSummary(
                    "AI classification could not be completed. Manual review is required."
            );

            inquiry.setSuggestedReply(
                    "Thank you for contacting us. Our team will review your inquiry and respond shortly."
            );
        }

        inquiry.setStatus(InquiryStatus.NEW);

        Inquiry savedInquiry = inquiryRepository.save(inquiry);

        return new InquiryResponse(savedInquiry);
    }

    @Transactional(readOnly = true)
    public List<InquiryResponse> getAllInquiries() {

        return inquiryRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(InquiryResponse::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public InquiryResponse getInquiryById(Long id) {

        Inquiry inquiry = inquiryRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Inquiry not found with ID: " + id
                        )
                );

        return new InquiryResponse(inquiry);
    }

    @Transactional
    public InquiryResponse updateStatus(Long id, InquiryStatus status) {

        if (status == null) {
            throw new IllegalArgumentException(
                    "Inquiry status is required"
            );
        }

        Inquiry inquiry = inquiryRepository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Inquiry not found with ID: " + id
                        )
                );

        inquiry.setStatus(status);

        Inquiry updatedInquiry = inquiryRepository.save(inquiry);

        return new InquiryResponse(updatedInquiry);
    }

    private String normalize(String value) {

        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}