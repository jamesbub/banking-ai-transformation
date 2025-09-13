package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class TrainingDataset {
    private String datasetId;
    private List<TrainingExample> examples;
    private int totalSize;
    private String version;
}