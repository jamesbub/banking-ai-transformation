package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.Duration;
import java.util.Map;

@Data
@Builder
public class DecisionMakingProcess {
    private int quorumRequirement;
    private double votingThreshold;
    private Object recusalPolicy;
    private Object appealProcess;
    private Object documentationRequirements;
    private Map<String, Duration> timelineRequirements;
}