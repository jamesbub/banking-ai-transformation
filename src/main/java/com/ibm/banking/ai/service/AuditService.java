package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.AIResponse;
import com.ibm.banking.ai.model.CustomerInquiry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    private static final Logger log = LoggerFactory.getLogger(AuditService.class);

    public void logCustomerInteraction(CustomerInquiry inquiry, AIResponse response) {
        log.info("Auditing customer interaction: {} -> {}", 
                inquiry.getCustomerId(), response.getConfidence());
        // Implementation would store audit record
    }
}