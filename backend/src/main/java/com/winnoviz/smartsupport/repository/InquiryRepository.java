package com.winnoviz.smartsupport.repository;

import com.winnoviz.smartsupport.inquiry.Inquiry;
import com.winnoviz.smartsupport.inquiry.InquiryStatus;
import com.winnoviz.smartsupport.inquiry.InquiryCategory;
import com.winnoviz.smartsupport.inquiry.InquiryUrgency;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InquiryRepository extends JpaRepository<Inquiry, Long> {

    List<Inquiry> findAllByOrderByCreatedAtDesc();

    List<Inquiry> findByStatusOrderByCreatedAtDesc(InquiryStatus status);

    List<Inquiry> findByCategoryOrderByCreatedAtDesc(InquiryCategory category);

    List<Inquiry> findByUrgencyOrderByCreatedAtDesc(InquiryUrgency urgency);
}