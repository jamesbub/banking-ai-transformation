package com.ibm.banking.ai.model;

import lombok.Data;

@Data
public abstract class ImmediateAction {
    protected String customerId;
    protected String actionType;
    protected String description;

    public ImmediateAction(String customerId, String actionType, String description) {
        this.customerId = customerId;
        this.actionType = actionType;
        this.description = description;
    }
}