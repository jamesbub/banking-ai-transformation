package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ExperimentMetrics {
    private String experimentId;
    private String variant;
    private String customerId;
    private long responseTime;
    private double confidence;
    private boolean escalationRequired;
    private Instant timestamp;
}