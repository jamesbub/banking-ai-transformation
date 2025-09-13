package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeliverableRequest {
    private String type;
    private java.util.List<String> requirements;
    private String clientContext;
}