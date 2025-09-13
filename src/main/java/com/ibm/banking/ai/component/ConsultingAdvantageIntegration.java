package com.ibm.banking.ai.component;

import com.ibm.banking.ai.enums.Industry;
import com.ibm.banking.ai.enums.ProjectType;
import com.ibm.banking.ai.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConsultingAdvantageIntegration {

    @Autowired
    private IBMConsultingAdvantage advantagePlatform;

    public ProjectDeliverable generateDeliverable(DeliverableRequest request) {
        // Leverage IBM Consulting Advantage for accelerated delivery
        return advantagePlatform.generateDeliverable(
            DeliverableConfiguration.builder()
                .projectType(ProjectType.GENERATIVE_AI_FINANCIAL_SERVICES)
                .clientIndustry(Industry.BANKING)
                .deliverableType(request.getType())
                .requirements(request.getRequirements())
                .complianceFrameworks(List.of("SOX", "PCI_DSS", "GDPR"))
                .build()
        );
    }
}