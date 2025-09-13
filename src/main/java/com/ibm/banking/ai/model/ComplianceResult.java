package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ComplianceResult {
    private boolean isCompliant;
    private List<ComplianceViolation> violations;
    private String complianceFramework;
    private double complianceScore;
}