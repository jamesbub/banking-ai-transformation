package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class CustomerRecord {
    private String recordId;
    private String customerId;
    private String email;
    private String phoneNumber;
    private BigDecimal accountBalance;
    private String notes;
}