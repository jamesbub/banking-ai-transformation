package com.ibm.banking.ai.controller;

import com.ibm.banking.ai.model.*;
import com.ibm.banking.ai.service.CustomerServiceAI;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer-service")
public class CustomerServiceController {

    private static final Logger log = LoggerFactory.getLogger(CustomerServiceController.class);

    @Autowired
    private CustomerServiceAI customerServiceAI;

    @Autowired
    private CustomerContextService contextService;

    @Autowired
    private AuditService auditService;

    @PostMapping("/chat")
    public ResponseEntity<AIResponse> processCustomerChat(@RequestBody CustomerInquiry inquiry) {
        try {
            log.info("Processing customer inquiry for customer: {}", inquiry.getCustomerId());

            // Enrich inquiry with customer context
            CustomerContext context = contextService.getCustomerContext(inquiry.getCustomerId());
            inquiry.setContext(context);

            // Process inquiry using Granite models
            AIResponse response = customerServiceAI.processCustomerInquiry(inquiry);

            // Log interaction for compliance and training
            auditService.logCustomerInteraction(inquiry, response);

            log.info("Successfully processed inquiry with confidence: {}", response.getConfidence());
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("Error processing customer inquiry", e);
            return ResponseEntity.internalServerError()
                    .body(AIResponse.error("Unable to process request at this time"));
        }
    }

    @GetMapping("/conversation/{sessionId}")
    public ResponseEntity<ConversationHistory> getConversationHistory(@PathVariable String sessionId) {
        ConversationHistory history = customerServiceAI.getConversationHistory(sessionId);
        return ResponseEntity.ok(history);
    }
}