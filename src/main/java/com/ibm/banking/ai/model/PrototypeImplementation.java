package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PrototypeImplementation {
    private String implementationId;
    private String status;
    private double completionPercentage;
}