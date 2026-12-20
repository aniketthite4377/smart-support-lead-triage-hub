package com.winnoviz.smartsupport.ai;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.winnoviz.smartsupport.inquiry.InquiryCategory;
import com.winnoviz.smartsupport.inquiry.InquiryUrgency;

public class AiClassificationResponse {

    private InquiryCategory category;

    private InquiryUrgency urgency;

    private String summary;

    @JsonProperty("suggested_reply")
    private String suggestedReply;

    public AiClassificationResponse() {
    }

    public InquiryCategory getCategory() {
        return category;
    }

    public void setCategory(InquiryCategory category) {
        this.category = category;
    }

    public InquiryUrgency getUrgency() {
        return urgency;
    }

    public void setUrgency(InquiryUrgency urgency) {
        this.urgency = urgency;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getSuggestedReply() {
        return suggestedReply;
    }

    public void setSuggestedReply(String suggestedReply) {
        this.suggestedReply = suggestedReply;
    }
}