package com.ibm.banking.ai.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class CustomerTransparencyService {

    public CustomerAIDisclosure generateAIDisclosure(CustomerInteraction interaction) {
        return CustomerAIDisclosure.builder()
                .customerId(interaction.getCustomerId())
                .interactionId(interaction.getInteractionId())
                .aiUsageDescription("This interaction uses IBM's AI technology to provide personalized banking assistance")
                .modelsUsed(List.of("IBM Granite 3.2 Instruct for conversation", 
                                   "Sentiment analysis for service quality"))
                .dataUsage("Your conversation data is used to improve response quality and ensure regulatory compliance")
                .customerRights(generateCustomerRights())
                .optOutInstructions("You can request human-only service at any time by saying 'I want to speak to a human agent'")
                .contactInformation(generateContactInfo())
                .privacyPolicyLink("https://bank.com/ai-privacy-policy")
                .build();
    }

    private List<CustomerRight> generateCustomerRights() {
        return List.of(
            CustomerRight.builder()
                .right("Right to Explanation")
                .description("You can request an explanation for any AI-assisted decision")
                .howToExercise("Say 'explain this decision' during your conversation")
                .build(),
            CustomerRight.builder()
                .right("Right to Human Review")
                .description("You can request human review of AI decisions")
                .howToExercise("Say 'I want to speak to a human agent'")
                .build(),
            CustomerRight.builder()
                .right("Right to Data Correction")
                .description("You can request correction of inaccurate data used by AI")
                .howToExercise("Contact our customer service team to request data correction")
                .build(),
            CustomerRight.builder()
                .right("Right to Opt-Out")
                .description("You can opt out of AI-powered interactions")
                .howToExercise("Request human-only service through customer service")
                .build(),
            CustomerRight.builder()
                .right("Right to Data Portability")
                .description("You can request a copy of your data used by AI systems")
                .howToExercise("Submit a data portability request through our customer portal")
                .build()
        );
    }

    private ContactInformation generateContactInfo() {
        return ContactInformation.builder()
                .customerServicePhone("1-800-BANK-HELP")
                .aiEthicsEmail("ai-ethics@bank.com")
                .privacyOfficerEmail("privacy@bank.com")
                .complaintHandlingPhone("1-800-COMPLAINTS")
                .regulatoryContactEmail("regulatory@bank.com")
                .build();
    }

    public AIInteractionSummary generateInteractionSummary(CustomerInteraction interaction) {
        return AIInteractionSummary.builder()
                .interactionId(interaction.getInteractionId())
                .customerId(interaction.getCustomerId())
                .timestamp(interaction.getTimestamp())
                .aiModelsUsed(identifyModelsUsed(interaction))
                .dataProcessed(summarizeDataProcessed(interaction))
                .decisionsInfluenced(identifyAIDecisions(interaction))
                .privacyMeasures(listPrivacyMeasures(interaction))
                .transparencyLevel(calculateTransparencyLevel(interaction))
                .customerRightsDuringInteraction(getExercisedRights(interaction))
                .build();
    }

    private List<String> identifyModelsUsed(CustomerInteraction interaction) {
        // Logic to identify which AI models were used in the interaction
        return List.of(
            "IBM Granite 3.2 Instruct - Natural Language Processing",
            "Sentiment Analysis Model - Customer Satisfaction Monitoring",
            "Risk Assessment Model - Transaction Security"
        );
    }

    private DataProcessingSummary summarizeDataProcessed(CustomerInteraction interaction) {
        return DataProcessingSummary.builder()
                .personalDataUsed(List.of("Name", "Account Number", "Transaction History"))
                .sensitiveDataProtection("All sensitive data was encrypted and processed with differential privacy")
                .dataRetentionPeriod("90 days for interaction logs, 7 years for transaction records")
                .dataSharingStatus("No data shared with third parties")
                .build();
    }

    private List<AIDecisionPoint> identifyAIDecisions(CustomerInteraction interaction) {
        // Logic to identify decision points where AI influenced the interaction
        return List.of(
            AIDecisionPoint.builder()
                .decisionType("Response Generation")
                .aiInfluence("High - AI generated primary response content")
                .humanOversight("Medium - Human review for complex queries")
                .explanationAvailable(true)
                .build(),
            AIDecisionPoint.builder()
                .decisionType("Risk Assessment")
                .aiInfluence("Medium - AI provided risk scoring")
                .humanOversight("High - Human final approval required")
                .explanationAvailable(true)
                .build()
        );
    }

    private List<String> listPrivacyMeasures(CustomerInteraction interaction) {
        return List.of(
            "End-to-end encryption of all communications",
            "Differential privacy applied to sensitive data",
            "Automatic PII detection and protection",
            "Secure data storage with access controls",
            "Regular security audits and monitoring"
        );
    }

    private TransparencyLevel calculateTransparencyLevel(CustomerInteraction interaction) {
        // Logic to calculate how transparent the AI interaction was
        int transparencyScore = 0;

        // Check if AI usage was disclosed
        if (interaction.isAiUsageDisclosed()) transparencyScore += 25;

        // Check if models were identified
        if (interaction.areModelsIdentified()) transparencyScore += 25;

        // Check if explanations were available
        if (interaction.areExplanationsAvailable()) transparencyScore += 25;

        // Check if customer rights were communicated
        if (interaction.wereRightsCommunicated()) transparencyScore += 25;

        if (transparencyScore >= 90) return TransparencyLevel.VERY_HIGH;
        else if (transparencyScore >= 75) return TransparencyLevel.HIGH;
        else if (transparencyScore >= 50) return TransparencyLevel.MEDIUM;
        else if (transparencyScore >= 25) return TransparencyLevel.LOW;
        else return TransparencyLevel.VERY_LOW;
    }

    private List<CustomerRight> getExercisedRights(CustomerInteraction interaction) {
        // Logic to identify which customer rights were exercised during the interaction
        return interaction.getExercisedRights();
    }

    public CustomerConsentRecord recordCustomerConsent(CustomerConsentRequest request) {
        return CustomerConsentRecord.builder()
                .customerId(request.getCustomerId())
                .consentId(generateConsentId())
                .consentType(request.getConsentType())
                .consentScope(request.getConsentScope())
                .consentTimestamp(request.getTimestamp())
                .consentMethod(request.getConsentMethod())
                .ipAddress(request.getIpAddress())
                .userAgent(request.getUserAgent())
                .consentDetails(request.getConsentDetails())
                .withdrawalInstructions(generateWithdrawalInstructions())
                .dataProcessingPurposes(request.getDataProcessingPurposes())
                .dataRetentionPeriod(request.getDataRetentionPeriod())
                .thirdPartySharing(request.getThirdPartySharing())
                .consentStatus(ConsentStatus.ACTIVE)
                .build();
    }

    private String generateConsentId() {
        return "CONSENT-" + System.currentTimeMillis();
    }

    private WithdrawalInstructions generateWithdrawalInstructions() {
        return WithdrawalInstructions.builder()
                .method("Email or phone customer service")
                .contactEmail("privacy@bank.com")
                .contactPhone("1-800-PRIVACY")
                .onlinePortal("https://bank.com/privacy-portal")
                .processingTime("Up to 30 days")
                .implications("Some services may become unavailable")
                .build();
    }
}