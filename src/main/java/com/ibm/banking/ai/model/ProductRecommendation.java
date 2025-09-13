package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductRecommendation {
    private String productId;
    private String productName;
    private double suitabilityScore;
    private BigDecimal potentialRevenue;
    private String rationale;
}