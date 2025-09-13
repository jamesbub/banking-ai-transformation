package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TrainingJobRequest {
    private String baseModelId;
    private TrainingDataset trainingData;
    private Object hyperparameters;
    private double validationSplit;
    private int maxEpochs;
}