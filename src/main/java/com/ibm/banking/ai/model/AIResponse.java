package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.ComplianceStatus;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class AIResponse {
    private String response;
    private double confidence;
    private String modelUsed;
    private List<String> suggestedActions;
    private boolean escalationRequired;
    private ComplianceStatus complianceStatus;
    private long processingTimeMs;

    public static AIResponse error(String message) {
        return AIResponse.builder()
                .response(message)
                .confidence(0.0)
                .escalationRequired(true)
                .complianceStatus(ComplianceStatus.UNKNOWN)
                .build();
    }
}