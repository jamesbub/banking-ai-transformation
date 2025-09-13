package com.ibm.banking.ai.model;

import org.springframework.stereotype.Component;

@Component
public class SalesforceClient {

    public SalesforceCustomer getCustomer(String customerId) {
        return SalesforceCustomer.builder()
                .customerId(customerId)
                .name("Sample Customer")
                .email("customer@example.com")
                .accountType("Premium")
                .segment("High Value")
                .build();
    }
}