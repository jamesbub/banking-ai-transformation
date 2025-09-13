package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Interaction {
    private String interactionId;
    private String customerId;
    private String channel;
    private String type;
    private String content;
    private LocalDateTime timestamp;
    private double sentimentScore;
}