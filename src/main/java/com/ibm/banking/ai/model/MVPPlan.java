package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class MVPPlan {
    private List<Feature> phase1Features;
    private Object successCriteria;
    private Object deliveryTimeline;
    private Object resourceRequirements;
    private Object riskMitigation;
}