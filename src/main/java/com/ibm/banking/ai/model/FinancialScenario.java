package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FinancialScenario {
    private String scenarioId;
    private String description;
    private String customerContext;
    private String marketConditions;
    private String riskFactors;
}