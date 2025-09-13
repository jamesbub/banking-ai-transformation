package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.Transaction;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionService {

    public List<Transaction> getRecentTransactions(String customerId) {
        // Implementation would fetch from database
        return new ArrayList<>();
    }
}