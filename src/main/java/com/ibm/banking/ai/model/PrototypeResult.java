package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PrototypeResult {
    private Prototype prototype;
    private PrototypeImplementation implementation;
    private DemoFeedback feedback;
    private Object nextWeekRecommendations;
}