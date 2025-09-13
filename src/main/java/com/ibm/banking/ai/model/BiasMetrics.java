package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class BiasMetrics {
    private String characteristic;
    private int sampleSize;
    private double biasScore;
    private double disparateImpactRatio;
    private double equalOpportunityDifference;
    private double demographicParity;
    private List<String> detectedPatterns;
    private double confidenceLevel;
}