package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.ExperimentConfiguration;
import org.springframework.stereotype.Service;

@Service
public class ExperimentConfigurationService {

    public ExperimentConfiguration getCurrentExperiment() {
        return ExperimentConfiguration.builder()
                .experimentId("EXP-001")
                .controlPercentage(0.5)
                .treatmentAPercentage(0.25)
                .treatmentBPercentage(0.25)
                .build();
    }
}