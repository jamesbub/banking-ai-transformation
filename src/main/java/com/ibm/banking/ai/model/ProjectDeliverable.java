package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProjectDeliverable {
    private String deliverableId;
    private String type;
    private String content;
    private String status;
}