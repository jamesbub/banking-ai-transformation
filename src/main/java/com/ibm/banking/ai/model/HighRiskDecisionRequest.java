package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class HighRiskDecisionRequest {
    private String decisionId;
    private String riskLevel;
    private String potentialImpact;
    private List<String> affectedCustomers;
    private String modelRationale;
    private List<String> alternativeOptions;
    private ComplianceAssessmentResult complianceAssessment;
}