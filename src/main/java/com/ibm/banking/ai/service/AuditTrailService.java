package com.ibm.banking.ai.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

@Service
@Transactional
public class AuditTrailService {

    private static final Logger logger = LoggerFactory.getLogger(AuditTrailService.class);
    private static final String PII_HASH_ALGORITHM = "SHA-256";

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Autowired
    private AuditSearchIndex auditSearchIndex;

    @Autowired
    private AuditAlertService auditAlertService;

    @Autowired
    private ComplianceRuleEngine complianceRuleEngine;

    @Autowired
    private RiskAssessmentService riskAssessmentService;

    @EventListener
    @Async
    public void logAIDecision(AIDecisionEvent event) {
        logger.debug("Processing AI decision event for user: {}, customer: {}", 
                    event.getUserId(), event.getCustomerId());

        try {
            AuditLogEntry entry = AuditLogEntry.builder()
                .eventId(UUID.randomUUID().toString())
                .eventType(AuditEventType.AI_DECISION)
                .timestamp(event.getTimestamp())
                .userId(event.getUserId())
                .customerId(event.getCustomerId())
                .sessionId(event.getSessionId())
                .details(buildAIDecisionDetails(event))
                .riskLevel(determineRiskLevel(event))
                .complianceFlags(checkComplianceFlags(event))
                .dataRetentionDate(calculateRetentionDate(event))
                .build();

            // Store in immutable audit log
            auditLogRepository.save(entry);
            logger.info("Audit log entry saved with ID: {}", entry.getEventId());

            // Index for efficient searching
            auditSearchIndex.index(entry);

            // Check for patterns requiring attention
            if (detectAuditPattern(entry)) {
                auditAlertService.sendAuditAlert(entry);
                logger.warn("Audit pattern detected for entry: {}", entry.getEventId());
            }

        } catch (Exception e) {
            logger.error("Failed to process AI decision event", e);
            // Send to dead letter queue for manual processing
            handleAuditFailure(event, e);
        }
    }

    private AIDecisionAuditDetails buildAIDecisionDetails(AIDecisionEvent event) {
        return AIDecisionAuditDetails.builder()
            .modelId(event.getModelId())
            .modelVersion(event.getModelVersion())
            .inputDataHash(hashPII(event.getInputData())) // Hash PII for privacy
            .outputData(sanitizeOutputData(event.getOutputData()))
            .confidence(event.getConfidence())
            .processingTime(event.getProcessingTime())
            .humanOverride(event.isHumanOverridden())
            .escalationReason(event.getEscalationReason())
            .biasScore(event.getBiasScore())
            .explainabilityScore(event.getExplainabilityScore())
            .featureImportance(event.getFeatureImportance())
            .decisionPath(event.getDecisionPath())
            .alternativeOptions(event.getAlternativeOptions())
            .ethicalAssessment(event.getEthicalAssessment())
            .build();
    }

    @EventListener
    @Async
    public void logUserAction(UserActionEvent event) {
        logger.debug("Processing user action event: {}", event.getActionType());

        try {
            AuditLogEntry entry = AuditLogEntry.builder()
                .eventId(UUID.randomUUID().toString())
                .eventType(AuditEventType.USER_ACTION)
                .timestamp(event.getTimestamp())
                .userId(event.getUserId())
                .customerId(event.getCustomerId())
                .sessionId(event.getSessionId())
                .details(buildUserActionDetails(event))
                .riskLevel(determineUserActionRisk(event))
                .complianceFlags(checkUserActionCompliance(event))
                .dataRetentionDate(calculateRetentionDate(event))
                .build();

            auditLogRepository.save(entry);
            auditSearchIndex.index(entry);

            if (detectSuspiciousUserActivity(entry)) {
                auditAlertService.sendSecurityAlert(entry);
            }

        } catch (Exception e) {
            logger.error("Failed to process user action event", e);
            handleAuditFailure(event, e);
        }
    }

    @EventListener
    @Async
    public void logSystemEvent(SystemEvent event) {
        logger.debug("Processing system event: {}", event.getEventType());

        try {
            AuditLogEntry entry = AuditLogEntry.builder()
                .eventId(UUID.randomUUID().toString())
                .eventType(AuditEventType.SYSTEM_EVENT)
                .timestamp(event.getTimestamp())
                .userId("SYSTEM")
                .details(buildSystemEventDetails(event))
                .riskLevel(determineSystemEventRisk(event))
                .complianceFlags(checkSystemEventCompliance(event))
                .dataRetentionDate(calculateRetentionDate(event))
                .build();

            auditLogRepository.save(entry);
            auditSearchIndex.index(entry);

        } catch (Exception e) {
            logger.error("Failed to process system event", e);
            handleAuditFailure(event, e);
        }
    }

    private RiskLevel determineRiskLevel(AIDecisionEvent event) {
        try {
            RiskAssessmentCriteria criteria = RiskAssessmentCriteria.builder()
                .confidence(event.getConfidence())
                .biasScore(event.getBiasScore())
                .explainabilityScore(event.getExplainabilityScore())
                .humanOverride(event.isHumanOverridden())
                .customerImpact(event.getCustomerImpact())
                .financialImpact(event.getFinancialImpact())
                .datasensitivity(event.getDataSensitivity())
                .build();

            return riskAssessmentService.assessRisk(criteria);

        } catch (Exception e) {
            logger.warn("Failed to determine risk level, defaulting to MEDIUM", e);
            return RiskLevel.MEDIUM;
        }
    }

    private RiskLevel determineUserActionRisk(UserActionEvent event) {
        // Implement user action risk assessment logic
        if (event.getActionType() == UserActionType.DATA_EXPORT ||
            event.getActionType() == UserActionType.ADMIN_ACCESS) {
            return RiskLevel.HIGH;
        } else if (event.getActionType() == UserActionType.CONFIGURATION_CHANGE) {
            return RiskLevel.MEDIUM;
        } else {
            return RiskLevel.LOW;
        }
    }

    private RiskLevel determineSystemEventRisk(SystemEvent event) {
        // Implement system event risk assessment logic
        if (event.getEventType() == SystemEventType.SECURITY_BREACH ||
            event.getEventType() == SystemEventType.DATA_LOSS) {
            return RiskLevel.CRITICAL;
        } else if (event.getEventType() == SystemEventType.PERFORMANCE_DEGRADATION) {
            return RiskLevel.MEDIUM;
        } else {
            return RiskLevel.LOW;
        }
    }

    private List<ComplianceFlag> checkComplianceFlags(AIDecisionEvent event) {
        List<ComplianceFlag> flags = new ArrayList<>();

        try {
            // GDPR compliance check
            if (complianceRuleEngine.requiresGDPRCompliance(event)) {
                if (!complianceRuleEngine.isGDPRCompliant(event)) {
                    flags.add(ComplianceFlag.GDPR_VIOLATION);
                }
            }

            // Bias detection
            if (event.getBiasScore() != null && event.getBiasScore() > 0.3) {
                flags.add(ComplianceFlag.BIAS_DETECTED);
            }

            // Explainability requirement
            if (complianceRuleEngine.requiresExplainability(event) && 
                (event.getExplainabilityScore() == null || event.getExplainabilityScore() < 0.7)) {
                flags.add(ComplianceFlag.LOW_EXPLAINABILITY);
            }

            // Financial regulation compliance
            if (complianceRuleEngine.isFinancialDecision(event) && 
                !complianceRuleEngine.isFinanciallyCompliant(event)) {
                flags.add(ComplianceFlag.FINANCIAL_REGULATION_VIOLATION);
            }

            // Data retention compliance
            if (!complianceRuleEngine.hasValidDataRetention(event)) {
                flags.add(ComplianceFlag.DATA_RETENTION_VIOLATION);
            }

        } catch (Exception e) {
            logger.error("Error checking compliance flags", e);
            flags.add(ComplianceFlag.COMPLIANCE_CHECK_FAILED);
        }

        return flags;
    }

    private List<ComplianceFlag> checkUserActionCompliance(UserActionEvent event) {
        List<ComplianceFlag> flags = new ArrayList<>();

        // Implement user action compliance checks
        if (event.getActionType() == UserActionType.DATA_ACCESS && 
            !complianceRuleEngine.hasDataAccessPermission(event.getUserId(), event.getCustomerId())) {
            flags.add(ComplianceFlag.UNAUTHORIZED_ACCESS);
        }

        return flags;
    }

    private List<ComplianceFlag> checkSystemEventCompliance(SystemEvent event) {
        List<ComplianceFlag> flags = new ArrayList<>();

        // Implement system event compliance checks
        if (event.getEventType() == SystemEventType.DATA_BREACH_DETECTED) {
            flags.add(ComplianceFlag.BREACH_NOTIFICATION_REQUIRED);
        }

        return flags;
    }

    private String hashPII(String inputData) {
        if (inputData == null || inputData.isEmpty()) {
            return null;
        }

        try {
            MessageDigest digest = MessageDigest.getInstance(PII_HASH_ALGORITHM);
            byte[] hash = digest.digest(inputData.getBytes(StandardCharsets.UTF_8));

            // Convert to hex string
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            logger.error("Error hashing PII data", e);
            return "HASH_ERROR";
        }
    }

    private String sanitizeOutputData(String outputData) {
        if (outputData == null) {
            return null;
        }

        // Remove or mask any PII that might be in output data
        return outputData.replaceAll("\b\d{4}[-\s]?\d{4}[-\s]?\d{4}[-\s]?\d{4}\b", "****-****-****-****") // Credit cards
                          .replaceAll("\b\d{3}-\d{2}-\d{4}\b", "***-**-****") // SSN
                          .replaceAll("\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Z|a-z]{2,}\b", "***@***.***"); // Email
    }

    private boolean detectAuditPattern(AuditLogEntry entry) {
        try {
            // Pattern detection logic
            List<AuditLogEntry> recentEntries = auditLogRepository.findRecentEntriesByUser(
                entry.getUserId(), LocalDateTime.now().minusHours(1));

            // Check for suspicious patterns
            if (detectHighRiskPattern(recentEntries, entry)) {
                return true;
            }

            if (detectComplianceViolationPattern(recentEntries, entry)) {
                return true;
            }

            if (detectAnomalousActivityPattern(recentEntries, entry)) {
                return true;
            }

            return false;

        } catch (Exception e) {
            logger.error("Error detecting audit patterns", e);
            return false;
        }
    }

    private boolean detectSuspiciousUserActivity(AuditLogEntry entry) {
        // Implement suspicious activity detection
        if (entry.getRiskLevel() == RiskLevel.CRITICAL) {
            return true;
        }

        // Check for unusual access patterns
        List<AuditLogEntry> userHistory = auditLogRepository.findUserActivityHistory(
            entry.getUserId(), LocalDateTime.now().minusDays(7));

        return analyzeUserBehaviorAnomaly(userHistory, entry);
    }

    private boolean detectHighRiskPattern(List<AuditLogEntry> recentEntries, AuditLogEntry currentEntry) {
        long highRiskCount = recentEntries.stream()
            .filter(entry -> entry.getRiskLevel() == RiskLevel.HIGH || entry.getRiskLevel() == RiskLevel.CRITICAL)
            .count();

        return highRiskCount >= 3; // 3 or more high-risk events in the last hour
    }

    private boolean detectComplianceViolationPattern(List<AuditLogEntry> recentEntries, AuditLogEntry currentEntry) {
        long violationCount = recentEntries.stream()
            .filter(entry -> !entry.getComplianceFlags().isEmpty())
            .count();

        return violationCount >= 2; // 2 or more compliance violations in the last hour
    }

    private boolean detectAnomalousActivityPattern(List<AuditLogEntry> recentEntries, AuditLogEntry currentEntry) {
        // Implement anomaly detection logic
        return recentEntries.size() > 50; // More than 50 events in the last hour might be anomalous
    }

    private boolean analyzeUserBehaviorAnomaly(List<AuditLogEntry> userHistory, AuditLogEntry currentEntry) {
        // Implement user behavior anomaly detection
        // This could include ML-based anomaly detection
        return false; // Simplified implementation
    }

    private LocalDateTime calculateRetentionDate(Object event) {
        // Calculate data retention date based on compliance requirements
        LocalDateTime now = LocalDateTime.now();

        // Default retention period: 7 years for financial data, 3 years for others
        if (event instanceof AIDecisionEvent) {
            AIDecisionEvent aiEvent = (AIDecisionEvent) event;
            if (complianceRuleEngine.isFinancialDecision(aiEvent)) {
                return now.plusYears(7);
            }
        }

        return now.plusYears(3); // Default 3-year retention
    }

    private UserActionAuditDetails buildUserActionDetails(UserActionEvent event) {
        return UserActionAuditDetails.builder()
            .actionType(event.getActionType())
            .resourceAccessed(event.getResourceAccessed())
            .ipAddress(event.getIpAddress())
            .userAgent(event.getUserAgent())
            .actionResult(event.getActionResult())
            .dataModified(event.getDataModified())
            .permissions(event.getPermissions())
            .build();
    }

    private SystemEventAuditDetails buildSystemEventDetails(SystemEvent event) {
        return SystemEventAuditDetails.builder()
            .eventType(event.getEventType())
            .systemComponent(event.getSystemComponent())
            .errorCode(event.getErrorCode())
            .errorMessage(event.getErrorMessage())
            .systemMetrics(event.getSystemMetrics())
            .affectedUsers(event.getAffectedUsers())
            .recoveryActions(event.getRecoveryActions())
            .build();
    }

    private void handleAuditFailure(Object event, Exception e) {
        try {
            // Create a failure log entry
            AuditLogEntry failureEntry = AuditLogEntry.builder()
                .eventId(UUID.randomUUID().toString())
                .eventType(AuditEventType.AUDIT_FAILURE)
                .timestamp(LocalDateTime.now())
                .userId("SYSTEM")
                .details(buildAuditFailureDetails(event, e))
                .riskLevel(RiskLevel.HIGH)
                .complianceFlags(List.of(ComplianceFlag.AUDIT_LOG_FAILURE))
                .dataRetentionDate(LocalDateTime.now().plusYears(1))
                .build();

            // Try to save the failure entry
            auditLogRepository.save(failureEntry);

        } catch (Exception failureException) {
            logger.error("Critical: Failed to log audit failure", failureException);
            // At this point, consider external alerting mechanisms
        }
    }

    private Object buildAuditFailureDetails(Object originalEvent, Exception e) {
        return AuditFailureDetails.builder()
            .originalEventType(originalEvent.getClass().getSimpleName())
            .failureReason(e.getMessage())
            .stackTrace(Arrays.toString(e.getStackTrace()))
            .timestamp(LocalDateTime.now())
            .build();
    }

    // Public methods for audit trail management

    public List<AuditLogEntry> searchAuditLogs(AuditSearchCriteria criteria) {
        logger.info("Searching audit logs with criteria: {}", criteria);
        return auditSearchIndex.search(criteria);
    }

    public AuditReport generateAuditReport(AuditReportRequest request) {
        logger.info("Generating audit report for period: {} to {}", 
                   request.getStartDate(), request.getEndDate());

        List<AuditLogEntry> entries = auditLogRepository.findByDateRange(
            request.getStartDate(), request.getEndDate());

        return AuditReport.builder()
            .reportId(UUID.randomUUID().toString())
            .generatedAt(LocalDateTime.now())
            .reportPeriod(request.getStartDate() + " to " + request.getEndDate())
            .totalEntries(entries.size())
            .riskSummary(calculateRiskSummary(entries))
            .complianceSummary(calculateComplianceSummary(entries))
            .anomalySummary(calculateAnomalySummary(entries))
            .entries(entries)
            .build();
    }

    public CompletableFuture<Void> archiveOldAuditLogs() {
        return CompletableFuture.runAsync(() -> {
            try {
                logger.info("Starting audit log archival process");

                LocalDateTime cutoffDate = LocalDateTime.now().minusYears(1);
                List<AuditLogEntry> oldEntries = auditLogRepository.findOldEntries(cutoffDate);

                // Archive to long-term storage
                for (AuditLogEntry entry : oldEntries) {
                    if (entry.getDataRetentionDate().isBefore(LocalDateTime.now())) {
                        auditLogRepository.archive(entry);
                    }
                }

                logger.info("Archived {} old audit log entries", oldEntries.size());

            } catch (Exception e) {
                logger.error("Failed to archive old audit logs", e);
            }
        });
    }

    private Map<RiskLevel, Long> calculateRiskSummary(List<AuditLogEntry> entries) {
        return entries.stream()
            .collect(HashMap::new, 
                    (map, entry) -> map.merge(entry.getRiskLevel(), 1L, Long::sum),
                    (map1, map2) -> {
                        map2.forEach((key, value) -> map1.merge(key, value, Long::sum));
                        return map1;
                    });
    }

    private Map<ComplianceFlag, Long> calculateComplianceSummary(List<AuditLogEntry> entries) {
        Map<ComplianceFlag, Long> summary = new HashMap<>();

        entries.stream()
            .flatMap(entry -> entry.getComplianceFlags().stream())
            .forEach(flag -> summary.merge(flag, 1L, Long::sum));

        return summary;
    }

    private AnomalySummary calculateAnomalySummary(List<AuditLogEntry> entries) {
        // Implement anomaly summary calculation
        return AnomalySummary.builder()
            .totalAnomalies(0L) // Placeholder
            .highRiskAnomalies(0L)
            .securityAnomalies(0L)
            .complianceAnomalies(0L)
            .build();
    }
}

// Supporting enums and classes would typically be in separate files
enum AuditEventType {
    AI_DECISION, USER_ACTION, SYSTEM_EVENT, AUDIT_FAILURE
}

enum RiskLevel {
    LOW, MEDIUM, HIGH, CRITICAL
}

enum ComplianceFlag {
    GDPR_VIOLATION, BIAS_DETECTED, LOW_EXPLAINABILITY, 
    FINANCIAL_REGULATION_VIOLATION, DATA_RETENTION_VIOLATION,
    UNAUTHORIZED_ACCESS, BREACH_NOTIFICATION_REQUIRED,
    COMPLIANCE_CHECK_FAILED, AUDIT_LOG_FAILURE
}

enum UserActionType {
    DATA_ACCESS, DATA_EXPORT, ADMIN_ACCESS, CONFIGURATION_CHANGE
}

enum SystemEventType {
    SECURITY_BREACH, DATA_LOSS, PERFORMANCE_DEGRADATION, DATA_BREACH_DETECTED
}
