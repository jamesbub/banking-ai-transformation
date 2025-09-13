package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Prototype {
    private int week;
    private List<Feature> features;
    private Object userStories;
    private Object technicalSpike;
}