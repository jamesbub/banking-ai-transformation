package com.ibm.banking.ai.model;

import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class ComplianceMonitor {

    public ComplianceCheckResult checkCompliance(CustomerRecord record) {
        return ComplianceCheckResult.builder()
                .isCompliant(true)
                .violations(new ArrayList<>())
                .build();
    }
}