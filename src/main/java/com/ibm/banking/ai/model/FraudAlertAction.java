package com.ibm.banking.ai.model;

public class FraudAlertAction extends ImmediateAction {

    private double fraudScore;

    public FraudAlertAction(String customerId, double fraudScore) {
        super(customerId, "FRAUD_ALERT", "High fraud score detected: " + fraudScore);
        this.fraudScore = fraudScore;
    }

    public double getFraudScore() {
        return fraudScore;
    }
}