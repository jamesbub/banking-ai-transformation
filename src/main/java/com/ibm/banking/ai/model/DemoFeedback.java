package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DemoFeedback {
    private String feedbackId;
    private double satisfactionScore;
    private java.util.List<String> comments;
    private java.util.List<String> improvements;
}