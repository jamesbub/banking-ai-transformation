package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class DataQualityReport {
    private String batchId;
    private int recordCount;
    private int validRecords;
    private int invalidRecords;
    private double qualityScore;
    private List<DataQualityIssue> issues;
    private Instant validationStartTime;
    private Instant validationEndTime;
}