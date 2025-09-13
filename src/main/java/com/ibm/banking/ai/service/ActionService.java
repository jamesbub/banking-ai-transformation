package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.ImmediateAction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActionService {

    public void executeImmediateActions(List<ImmediateAction> actions) {
        for (ImmediateAction action : actions) {
            // Execute action based on type
        }
    }
}