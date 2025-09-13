package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
public class ChurnPredictionReport {
    private LocalDate reportDate;
    private List<CustomerChurnPrediction> predictions;
    private double averageChurnProbability;
    private int highRiskCustomers;
}