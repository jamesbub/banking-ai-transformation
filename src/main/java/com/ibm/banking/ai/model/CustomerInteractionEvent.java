package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.Priority;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class CustomerInteractionEvent {
    private String customerId;
    private String eventType;
    private Priority priority;
    private Instant timestamp;
    private double sentimentScore;
    private double fraudScore;
    private String productInterest;
    private double customerValue;
}