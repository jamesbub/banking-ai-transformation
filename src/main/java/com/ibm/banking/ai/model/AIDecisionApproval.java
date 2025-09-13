package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class AIDecisionApproval {
    private boolean approved;
    private List<String> conditions;
    private String rationale;
    private List<String> reviewers;
    private Object auditTrail;
    private LocalDate validUntil;
}