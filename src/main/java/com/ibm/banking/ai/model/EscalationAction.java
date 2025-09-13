package com.ibm.banking.ai.model;

public class EscalationAction extends ImmediateAction {

    public EscalationAction(String customerId, String reason) {
        super(customerId, "ESCALATION", reason);
    }
}