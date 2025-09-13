package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class SpendingPatterns {
    private BigDecimal monthlySpending;
    private BigDecimal historicalAverage;
    private String primaryCategory;
    private double volatilityScore;
    private String trendDirection;
}