package com.ibm.banking.ai.model;

public class CrossSellAction extends ImmediateAction {

    private String productInterest;

    public CrossSellAction(String customerId, String productInterest) {
        super(customerId, "CROSS_SELL", "Cross-sell opportunity for: " + productInterest);
        this.productInterest = productInterest;
    }

    public String getProductInterest() {
        return productInterest;
    }
}