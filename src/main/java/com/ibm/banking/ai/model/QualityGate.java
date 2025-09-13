package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.ProjectPhase;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class QualityGate {
    private String name;
    private ProjectPhase phase;
    private List<String> criteria;
    private List<String> approvers;
}