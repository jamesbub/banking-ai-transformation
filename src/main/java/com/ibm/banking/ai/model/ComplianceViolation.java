package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.SensitivityLevel;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ComplianceViolation {
    private String violationType;
    private String description;
    private SensitivityLevel severity;
    private String remediation;
}