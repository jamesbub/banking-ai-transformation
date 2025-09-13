package com.ibm.banking.ai.component;

import com.ibm.banking.ai.model.*;
import com.ibm.banking.ai.service.ExperimentConfigurationService;
import com.ibm.banking.ai.service.MetricsCollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class ABTestingService {

    @Autowired
    private ExperimentConfigurationService configService;

    @Autowired
    private MetricsCollectionService metricsService;

    public AIResponse processWithABTesting(CustomerInquiry inquiry) {
        // Determine experiment assignment
        ExperimentAssignment assignment = assignCustomerToExperiment(inquiry.getCustomerId());

        AIResponse response;
        switch (assignment.getVariant()) {
            case "control":
                response = processWithControlModel(inquiry);
                break;
            case "treatment_a":
                response = processWithTreatmentModelA(inquiry);
                break;
            case "treatment_b":
                response = processWithTreatmentModelB(inquiry);
                break;
            default:
                response = processWithControlModel(inquiry);
        }

        // Record metrics for analysis
        recordExperimentMetrics(assignment, inquiry, response);

        return response;
    }

    private ExperimentAssignment assignCustomerToExperiment(String customerId) {
        // Consistent hash-based assignment
        int hash = Math.abs(customerId.hashCode());
        double assignmentValue = (hash % 100) / 100.0;

        ExperimentConfiguration config = configService.getCurrentExperiment();

        if (assignmentValue < config.getControlPercentage()) {
            return new ExperimentAssignment("control", config.getExperimentId());
        } else if (assignmentValue < config.getControlPercentage() + config.getTreatmentAPercentage()) {
            return new ExperimentAssignment("treatment_a", config.getExperimentId());
        } else {
            return new ExperimentAssignment("treatment_b", config.getExperimentId());
        }
    }

    private void recordExperimentMetrics(ExperimentAssignment assignment, 
                                       CustomerInquiry inquiry, 
                                       AIResponse response) {
        ExperimentMetrics metrics = ExperimentMetrics.builder()
                .experimentId(assignment.getExperimentId())
                .variant(assignment.getVariant())
                .customerId(inquiry.getCustomerId())
                .responseTime(response.getProcessingTimeMs())
                .confidence(response.getConfidence())
                .escalationRequired(response.isEscalationRequired())
                .timestamp(Instant.now())
                .build();

        metricsService.recordExperimentMetrics(metrics);
    }

    private AIResponse processWithControlModel(CustomerInquiry inquiry) {
        return AIResponse.builder().response("Control model response").build();
    }

    private AIResponse processWithTreatmentModelA(CustomerInquiry inquiry) {
        return AIResponse.builder().response("Treatment A model response").build();
    }

    private AIResponse processWithTreatmentModelB(CustomerInquiry inquiry) {
        return AIResponse.builder().response("Treatment B model response").build();
    }
}