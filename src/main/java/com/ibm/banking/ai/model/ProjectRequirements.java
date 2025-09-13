package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProjectRequirements {
    private List<Feature> allFeatures;
    private String projectScope;
    private java.time.Duration timeline;
}