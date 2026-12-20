package com.winnoviz.smartsupport.dto;

import com.winnoviz.smartsupport.inquiry.Inquiry;
import com.winnoviz.smartsupport.inquiry.InquiryCategory;
import com.winnoviz.smartsupport.inquiry.InquiryUrgency;
import com.winnoviz.smartsupport.inquiry.InquiryStatus;

import java.time.LocalDateTime;

public class InquiryResponse {

    private Long id;
    private String customerName;
    private String email;
    private String phone;
    private String message;
    private InquiryCategory category;
    private InquiryUrgency urgency;
    private String summary;
    private String suggestedReply;
    private InquiryStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public InquiryResponse(Inquiry inquiry) {
        this.id = inquiry.getId();
        this.customerName = inquiry.getCustomerName();
        this.email = inquiry.getEmail();
        this.phone = inquiry.getPhone();
        this.message = inquiry.getMessage();
        this.category = inquiry.getCategory();
        this.urgency = inquiry.getUrgency();
        this.summary = inquiry.getSummary();
        this.suggestedReply = inquiry.getSuggestedReply();
        this.status = inquiry.getStatus();
        this.createdAt = inquiry.getCreatedAt();
        this.updatedAt = inquiry.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getMessage() {
        return message;
    }

    public InquiryCategory getCategory() {
        return category;
    }

    public InquiryUrgency getUrgency() {
        return urgency;
    }

    public String getSummary() {
        return summary;
    }

    public String getSuggestedReply() {
        return suggestedReply;
    }

    public InquiryStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}