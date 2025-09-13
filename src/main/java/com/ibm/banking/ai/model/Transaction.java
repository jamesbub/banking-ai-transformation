package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class Transaction {
    private String transactionId;
    private String customerId;
    private BigDecimal amount;
    private String category;
    private String description;
    private LocalDateTime timestamp;
    private String merchantName;
}