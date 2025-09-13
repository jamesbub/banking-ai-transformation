package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ModelEvaluationMetrics {
    private double accuracy;
    private double f1Score;
    private double biasScore;
    private long latency;
    private double precision;
    private double recall;
}