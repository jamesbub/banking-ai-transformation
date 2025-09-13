package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class CustomerProfile {
    private String customerId;
    private String name;
    private String email;
    private String phoneNumber;
    private String accountType;
    private BigDecimal accountBalance;
    private int relationshipDuration;
    private String riskProfile;
    private double customerValue;
}