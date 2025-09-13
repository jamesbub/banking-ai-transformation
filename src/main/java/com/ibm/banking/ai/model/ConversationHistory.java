package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class ConversationHistory {
    private String sessionId;
    private String customerId;
    private List<ConversationTurn> turns;
    private Instant startTime;
    private Instant lastUpdateTime;
}