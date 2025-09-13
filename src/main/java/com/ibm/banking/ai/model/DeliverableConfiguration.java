package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.Industry;
import com.ibm.banking.ai.enums.ProjectType;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DeliverableConfiguration {
    private ProjectType projectType;
    private Industry clientIndustry;
    private String deliverableType;
    private List<String> requirements;
    private List<String> complianceFrameworks;
}