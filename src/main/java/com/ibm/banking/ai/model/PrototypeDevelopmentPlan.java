package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PrototypeDevelopmentPlan {
    private String planId;
    private java.util.List<String> tasks;
    private java.time.Duration estimatedDuration;
}