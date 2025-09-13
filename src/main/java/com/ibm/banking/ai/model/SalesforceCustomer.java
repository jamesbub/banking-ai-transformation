package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SalesforceCustomer {
    private String customerId;
    private String name;
    private String email;
    private String accountType;
    private String segment;
}