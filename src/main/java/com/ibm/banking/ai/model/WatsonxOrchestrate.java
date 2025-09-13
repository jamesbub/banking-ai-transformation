package com.ibm.banking.ai.model;

import org.springframework.stereotype.Component;

@Component
public class WatsonxOrchestrate {

    public CustomerProfile enrichCustomerProfile(EnrichmentRequest request) {
        return CustomerProfile.builder()
                .customerId(request.getCustomerId())
                .name("Enriched Customer")
                .build();
    }
}