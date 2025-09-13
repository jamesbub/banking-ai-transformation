package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProjectGovernanceFramework {
    private Object steeringCommittee;
    private Object workStreams;
    private Object decisionRights;
    private Object escalationProcedures;
    private List<QualityGate> qualityGates;
}