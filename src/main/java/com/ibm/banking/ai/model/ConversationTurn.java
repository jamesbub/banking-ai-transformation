package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class ConversationTurn {
    private String turnId;
    private String userMessage;
    private String aiResponse;
    private double confidence;
    private Instant timestamp;
    private boolean humanEscalation;
}