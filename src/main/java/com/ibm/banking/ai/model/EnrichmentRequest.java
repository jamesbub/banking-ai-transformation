package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.EnrichmentType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EnrichmentRequest {
    private String customerId;
    private SalesforceCustomer salesforceData;
    private EnrichmentType enrichmentType;
}