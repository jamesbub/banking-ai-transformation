package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ComplianceCheckResult {
    private boolean isCompliant;
    private List<ComplianceViolation> violations;
}