package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ModelTrainingResult {
    private String modelId;
    private ModelEvaluationMetrics evaluationMetrics;
    private String status;
    private long trainingTimeMs;
}