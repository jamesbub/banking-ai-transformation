package com.ibm.banking.ai.kafka;

import com.ibm.banking.ai.model.CustomerInteractionEvent;
import com.ibm.banking.ai.model.ImmediateAction;
import com.ibm.banking.ai.service.CustomerInsightsService;
import com.ibm.banking.ai.service.RealTimeAnalyticsService;
import com.ibm.banking.ai.service.ActionService;
import com.ibm.banking.ai.service.DLQService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@KafkaListener(topics = "customer-interactions", groupId = "ai-processing-group")
@Component
public class CustomerInteractionProcessor {

    private static final Logger log = LoggerFactory.getLogger(CustomerInteractionProcessor.class);

    @Autowired
    private CustomerInsightsService insightsService;

    @Autowired
    private RealTimeAnalyticsService analyticsService;

    @Autowired
    private ActionService actionService;

    @Autowired
    private DLQService dlqService;

    @KafkaHandler
    public void handleCustomerInteraction(CustomerInteractionEvent event,
                                        @Header("eventType") String eventType,
                                        @Header Map<String, Object> headers) {
        try {
            log.info("Processing customer interaction: {} for customer: {}", 
                    eventType, event.getCustomerId());

            // Update real-time customer insights
            insightsService.updateCustomerInsights(event);

            // Process for real-time analytics
            analyticsService.processInteractionEvent(event);

            // Check for immediate actions required
            List<ImmediateAction> actions = determineImmediateActions(event);
            if (!actions.isEmpty()) {
                actionService.executeImmediateActions(actions);
            }

        } catch (Exception e) {
            log.error("Error processing customer interaction event", e);
            // Send to dead letter queue for manual review
            dlqService.sendToDeadLetterQueue(event, e.getMessage());
        }
    }

    private List<ImmediateAction> determineImmediateActions(CustomerInteractionEvent event) {
        List<ImmediateAction> actions = new ArrayList<>();

        // Check for high-priority escalation scenarios
        if (event.getSentimentScore() < -0.8 && event.getPriority() == com.ibm.banking.ai.enums.Priority.HIGH) {
            actions.add(new EscalationAction(event.getCustomerId(), "Negative sentiment detected"));
        }

        // Check for fraud indicators
        if (event.getFraudScore() > 0.9) {
            actions.add(new FraudAlertAction(event.getCustomerId(), event.getFraudScore()));
        }

        // Check for cross-sell opportunities
        if (event.getProductInterest() != null && event.getCustomerValue() > 5000) {
            actions.add(new CrossSellAction(event.getCustomerId(), event.getProductInterest()));
        }

        return actions;
    }
}