package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class CustomerInsights {
    private String customerId;
    private double churnProbability;
    private String riskLevel;
    private SpendingPatterns spendingPatterns;
    private double sentimentScore;
    private List<String> recommendedActions;
    private Instant generatedAt;
}