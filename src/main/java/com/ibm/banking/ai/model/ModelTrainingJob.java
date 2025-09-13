package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ModelTrainingJob {
    private String jobId;
    private String status;
    private String modelId;
    private double progress;
}