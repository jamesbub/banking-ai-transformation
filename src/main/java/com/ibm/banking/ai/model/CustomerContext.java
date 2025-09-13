package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerContext {
    private String name;
    private String accountType;
    private int relationshipDuration;
    private String riskProfile;
    private CustomerProfile profile;
}