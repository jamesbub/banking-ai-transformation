package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalesforceIntegrationService {

    @Autowired
    private WatsonxOrchestrate orchestrate;

    @Autowired
    private SalesforceClient salesforceClient;

    public CustomerProfile enrichCustomerProfile(String customerId) {
        // Retrieve customer data from Salesforce
        SalesforceCustomer sfCustomer = salesforceClient.getCustomer(customerId);

        // Use watsonx Orchestrate for intelligent data enrichment
        EnrichmentRequest request = EnrichmentRequest.builder()
                .customerId(customerId)
                .salesforceData(sfCustomer)
                .enrichmentType(com.ibm.banking.ai.enums.EnrichmentType.COMPREHENSIVE_PROFILE)
                .build();

        return orchestrate.enrichCustomerProfile(request);
    }
}