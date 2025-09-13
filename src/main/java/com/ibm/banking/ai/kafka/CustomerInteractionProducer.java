package com.ibm.banking.ai.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ibm.banking.ai.model.CustomerInteractionEvent;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class CustomerInteractionProducer {

    private static final Logger log = LoggerFactory.getLogger(CustomerInteractionProducer.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public CustomerInteractionProducer(KafkaTemplate<String, Object> kafkaTemplate,
                                     ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    @Async
    public void publishCustomerInteraction(CustomerInteractionEvent event) {
        try {
            String eventJson = objectMapper.writeValueAsString(event);

            ProducerRecord<String, Object> record = new ProducerRecord<>(
                "customer-interactions",
                event.getCustomerId(),
                eventJson
            );

            // Add headers for routing and processing
            record.headers().add("eventType", event.getEventType().getBytes());
            record.headers().add("timestamp", String.valueOf(event.getTimestamp()).getBytes());
            record.headers().add("priority", event.getPriority().name().getBytes());

            kafkaTemplate.send(record).addCallback(
                result -> log.info("Sent interaction event for customer: {}", event.getCustomerId()),
                failure -> log.error("Failed to send interaction event", failure)
            );

        } catch (Exception e) {
            log.error("Error publishing customer interaction event", e);
        }
    }
}