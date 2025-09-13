package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SentimentAnalysis {
    private double overallScore;
    private String sentiment;
    private double confidence;
}