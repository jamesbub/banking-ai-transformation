package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class RemediationAction {
    private String actionId;
    private String description;
    private String priority;
    private LocalDate dueDate;
    private String assignedTo;
    private String status;
}