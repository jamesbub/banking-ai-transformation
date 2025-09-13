package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TrainingExample {
    private String input;
    private String expectedOutput;
    private double weight;
}