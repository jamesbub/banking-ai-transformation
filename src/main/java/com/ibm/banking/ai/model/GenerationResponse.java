package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GenerationResponse {
    private String response;
    private double confidence;
    private long processingTimeMs;
}