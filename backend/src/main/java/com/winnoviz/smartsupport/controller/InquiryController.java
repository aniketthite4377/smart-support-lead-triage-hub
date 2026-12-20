package com.winnoviz.smartsupport.controller;

import com.winnoviz.smartsupport.dto.CreateInquiryRequest;
import com.winnoviz.smartsupport.dto.InquiryResponse;
import com.winnoviz.smartsupport.inquiry.InquiryStatus;
import com.winnoviz.smartsupport.service.InquiryService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inquiries")
public class InquiryController {

    private final InquiryService inquiryService;

    public InquiryController(InquiryService inquiryService) {
        this.inquiryService = inquiryService;
    }

    @PostMapping
    public ResponseEntity<InquiryResponse> createInquiry(
            @Valid @RequestBody CreateInquiryRequest request) {

        InquiryResponse response = inquiryService.createInquiry(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<InquiryResponse> getAllInquiries() {
        return inquiryService.getAllInquiries();
    }

    @GetMapping("/{id}")
    public InquiryResponse getInquiryById(@PathVariable Long id) {
        return inquiryService.getInquiryById(id);
    }

    @PatchMapping("/{id}/status")
    public InquiryResponse updateStatus(
            @PathVariable Long id,
            @RequestParam InquiryStatus status) {

        return inquiryService.updateStatus(id, status);
    }
}