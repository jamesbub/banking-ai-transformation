package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.ComplianceResult;
import com.ibm.banking.ai.model.DocumentAnalysis;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ComplianceValidationService {

    public ComplianceResult validateDocument(DocumentAnalysis analysis) {
        return ComplianceResult.builder()
                .isCompliant(true)
                .violations(new ArrayList<>())
                .complianceFramework("SOX")
                .complianceScore(0.95)
                .build();
    }
}