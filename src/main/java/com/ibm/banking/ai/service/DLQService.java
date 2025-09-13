package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.CustomerInteractionEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DLQService {

    private static final Logger log = LoggerFactory.getLogger(DLQService.class);

    public void sendToDeadLetterQueue(CustomerInteractionEvent event, String errorMessage) {
        log.error("Sending to DLQ - Event: {}, Error: {}", event.getCustomerId(), errorMessage);
        // Implementation would send to dead letter queue
    }
}