package com.ibm.banking.ai.model;

import org.springframework.stereotype.Component;

@Component
public class IBMConsultingAdvantage {

    public ProjectDeliverable generateDeliverable(DeliverableConfiguration config) {
        return ProjectDeliverable.builder()
                .deliverableId("DELIV-" + System.currentTimeMillis())
                .type(config.getDeliverableType())
                .content("Generated deliverable content")
                .status("COMPLETED")
                .build();
    }
}