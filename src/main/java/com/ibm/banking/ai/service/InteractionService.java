package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.Interaction;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InteractionService {

    public List<Interaction> getRecentInteractions(String customerId) {
        // Implementation would fetch from database
        return new ArrayList<>();
    }
}