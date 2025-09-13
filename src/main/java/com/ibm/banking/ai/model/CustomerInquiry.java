package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.InquiryType;
import com.ibm.banking.ai.enums.Priority;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class CustomerInquiry {
    private String customerId;
    private String sessionId;
    private String message;
    private InquiryType type;
    private Priority priority;
    private CustomerContext context;
    private Map<String, Object> metadata;
    private String bankName;
}