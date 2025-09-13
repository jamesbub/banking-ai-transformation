package com.ibm.banking.ai.service;

import com.ibm.banking.ai.config.GraniteModelConfiguration;
import com.ibm.banking.ai.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceAI {

    @Autowired
    private WatsonxAiService watsonxService;

    @Autowired
    private GraniteModelConfiguration graniteConfig;

    public AIResponse processCustomerInquiry(CustomerInquiry inquiry) {
        // Build contextual prompt with customer history
        String prompt = buildContextualPrompt(inquiry);

        // Generate response using Granite Instruct model
        GenerationRequest request = GenerationRequest.builder()
                .modelId(graniteConfig.getModelId())
                .input(prompt)
                .parameters(graniteConfig.toParameters())
                .build();

        GenerationResponse response = watsonxService.generate(request);

        // Post-process response for compliance and accuracy
        return processAIResponse(response, inquiry);
    }

    private String buildContextualPrompt(CustomerInquiry inquiry) {
        return String.format("""
            You are a professional financial services assistant for %s Bank.

            Customer Context:
            - Name: %s
            - Account Type: %s
            - Relationship Duration: %s years
            - Risk Profile: %s

            Customer Inquiry: %s

            Provide a helpful, accurate, and compliant response. 
            Always maintain data privacy and suggest escalation if needed.
            """, 
            inquiry.getBankName(),
            inquiry.getContext().getName(),
            inquiry.getContext().getAccountType(),
            inquiry.getContext().getRelationshipDuration(),
            inquiry.getContext().getRiskProfile(),
            inquiry.getMessage());
    }

    private AIResponse processAIResponse(GenerationResponse response, CustomerInquiry inquiry) {
        return AIResponse.builder()
                .response(response.getResponse())
                .confidence(response.getConfidence())
                .modelUsed("granite-3-2b-instruct")
                .processingTimeMs(response.getProcessingTimeMs())
                .build();
    }

    public ConversationHistory getConversationHistory(String sessionId) {
        // Implementation would fetch from database
        return ConversationHistory.builder()
                .sessionId(sessionId)
                .build();
    }
}