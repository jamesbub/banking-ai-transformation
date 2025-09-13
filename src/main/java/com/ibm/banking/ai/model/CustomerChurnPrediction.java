package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerChurnPrediction {
    private String customerId;
    private double churnProbability;
    private String riskLevel;
    private List<String> riskFactors;
}