package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.Map;

@Data
@Builder
public class BiasAssessmentReport {
    private LocalDate assessmentDate;
    private Map<String, BiasMetrics> characteristicMetrics;
    private double overallBiasScore;
    private String status;

    public void addCharacteristicMetrics(String characteristic, BiasMetrics metrics) {
        if (characteristicMetrics == null) {
            characteristicMetrics = new java.util.HashMap<>();
        }
        characteristicMetrics.put(characteristic, metrics);
    }
}