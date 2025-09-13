package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class GenerationRequest {
    private String modelId;
    private String input;
    private Map<String, Object> parameters;
}