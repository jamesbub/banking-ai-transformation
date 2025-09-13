package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class StandardAssessmentResult {
    private String standardName;
    private int totalChecks;
    private int passingChecks;
    private double complianceScore;
    private List<ComplianceViolation> violations;
    private boolean fullyCompliant;
}