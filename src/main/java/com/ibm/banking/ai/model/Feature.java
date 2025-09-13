package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.Complexity;
import com.ibm.banking.ai.enums.Priority;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Feature {
    private String featureId;
    private String name;
    private String description;
    private Priority priority;
    private Complexity complexity;
    private double businessValue;
    private int estimatedEffort;

    public boolean canBePrototyped() {
        return complexity != Complexity.VERY_HIGH;
    }
}