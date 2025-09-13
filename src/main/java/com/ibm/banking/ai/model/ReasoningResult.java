package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReasoningResult {
    private String reasoning;
    private double confidence;
    private String recommendation;
    private java.util.List<String> steps;
}