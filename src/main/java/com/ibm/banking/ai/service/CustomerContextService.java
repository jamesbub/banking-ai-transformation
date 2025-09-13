package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.CustomerContext;
import com.ibm.banking.ai.model.CustomerProfile;
import org.springframework.stereotype.Service;

@Service
public class CustomerContextService {

    public CustomerContext getCustomerContext(String customerId) {
        // Implementation would fetch from database
        return CustomerContext.builder()
                .name("John Doe")
                .accountType("Premium")
                .relationshipDuration(5)
                .riskProfile("Low")
                .profile(CustomerProfile.builder()
                        .customerId(customerId)
                        .name("John Doe")
                        .build())
                .build();
    }
}