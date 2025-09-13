package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.CustomerProfile;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    public CustomerProfile getCustomerProfile(String customerId) {
        return CustomerProfile.builder()
                .customerId(customerId)
                .name("Sample Customer")
                .email("customer@bank.com")
                .accountType("Premium")
                .build();
    }
}