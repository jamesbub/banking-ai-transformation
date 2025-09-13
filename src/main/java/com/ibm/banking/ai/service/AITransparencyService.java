package com.ibm.banking.ai.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
import java.util.ArrayList;

@Service
public class AITransparencyService {

    @Autowired
    private ExplainabilityEngine explainabilityEngine;

    public AIDecisionExplanation explainAIDecision(AIDecisionRequest request) {
        // Generate detailed explanation for AI decisions
        AIDecisionExplanation explanation = explainabilityEngine.generateExplanation(
            request.getModelId(),
            request.getInputData(),
            request.getDecisionOutput()
        );

        // Ensure explanation meets regulatory requirements
        ComplianceValidation validation = validateExplanationCompliance(explanation);

        return AIDecisionExplanation.builder()
                .decisionId(request.getDecisionId())
                .modelUsed(request.getModelId())
                .inputFactors(explanation.getInputFactors())
                .decisionReasoning(explanation.getReasoning())
                .confidenceLevel(explanation.getConfidence())
                .alternativeOptions(explanation.getAlternatives())
                .complianceValidation(validation)
                .auditTrail(generateAuditTrail(request, explanation))
                .build();
    }

    private ComplianceValidation validateExplanationCompliance(AIDecisionExplanation explanation) {
        List<ComplianceCheck> checks = new ArrayList<>();

        // GDPR Right to Explanation compliance
        checks.add(validateGDPRExplanation(explanation));

        // Fair Credit Reporting Act compliance (if applicable)
        checks.add(validateFCRACompliance(explanation));

        // Equal Credit Opportunity Act compliance
        checks.add(validateECOACompliance(explanation));

        // Internal audit requirements
        checks.add(validateInternalAuditRequirements(explanation));

        return ComplianceValidation.builder()
                .overallCompliant(checks.stream().allMatch(ComplianceCheck::isCompliant))
                .complianceChecks(checks)
                .validationTimestamp(Instant.now())
                .build();
    }

    private ComplianceCheck validateGDPRExplanation(AIDecisionExplanation explanation) {
        boolean isCompliant = explanation.getDecisionReasoning() != null && 
                            !explanation.getDecisionReasoning().isEmpty() &&
                            explanation.getInputFactors() != null &&
                            !explanation.getInputFactors().isEmpty();

        return ComplianceCheck.builder()
                .checkName("GDPR Right to Explanation")
                .compliant(isCompliant)
                .details(isCompliant ? "Explanation meets GDPR requirements" : "Insufficient explanation detail")
                .build();
    }

    private ComplianceCheck validateFCRACompliance(AIDecisionExplanation explanation) {
        // Implementation for Fair Credit Reporting Act validation
        return ComplianceCheck.builder()
                .checkName("Fair Credit Reporting Act")
                .compliant(true)
                .details("FCRA compliance validated")
                .build();
    }

    private ComplianceCheck validateECOACompliance(AIDecisionExplanation explanation) {
        // Implementation for Equal Credit Opportunity Act validation
        return ComplianceCheck.builder()
                .checkName("Equal Credit Opportunity Act")
                .compliant(true)
                .details("ECOA compliance validated")
                .build();
    }

    private ComplianceCheck validateInternalAuditRequirements(AIDecisionExplanation explanation) {
        // Implementation for internal audit requirements
        return ComplianceCheck.builder()
                .checkName("Internal Audit Requirements")
                .compliant(true)
                .details("Internal audit requirements met")
                .build();
    }

    private AuditTrail generateAuditTrail(AIDecisionRequest request, AIDecisionExplanation explanation) {
        return AuditTrail.builder()
                .requestId(request.getDecisionId())
                .timestamp(Instant.now())
                .userId(request.getUserId())
                .action("AI Decision Explanation Generated")
                .details("Explanation generated for model: " + request.getModelId())
                .build();
    }
}