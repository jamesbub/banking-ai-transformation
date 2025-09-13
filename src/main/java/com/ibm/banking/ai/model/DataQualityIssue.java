package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DataQualityIssue {
    private String recordId;
    private String issueType;
    private String fieldName;
    private String description;
    private String severity;

    public static DataQualityIssue missingField(String recordId, String fieldName) {
        return DataQualityIssue.builder()
                .recordId(recordId)
                .issueType("MISSING_FIELD")
                .fieldName(fieldName)
                .description("Required field is missing")
                .severity("HIGH")
                .build();
    }

    public static DataQualityIssue invalidField(String recordId, String fieldName, String value) {
        return DataQualityIssue.builder()
                .recordId(recordId)
                .issueType("INVALID_FIELD")
                .fieldName(fieldName)
                .description("Field contains invalid value: " + value)
                .severity("MEDIUM")
                .build();
    }

    public static DataQualityIssue invalidFormat(String recordId, String fieldName) {
        return DataQualityIssue.builder()
                .recordId(recordId)
                .issueType("INVALID_FORMAT")
                .fieldName(fieldName)
                .description("Field format is invalid")
                .severity("MEDIUM")
                .build();
    }

    public static DataQualityIssue businessRuleViolation(String recordId, String description) {
        return DataQualityIssue.builder()
                .recordId(recordId)
                .issueType("BUSINESS_RULE_VIOLATION")
                .description(description)
                .severity("HIGH")
                .build();
    }

    public static DataQualityIssue piiExposure(String recordId, String fieldName) {
        return DataQualityIssue.builder()
                .recordId(recordId)
                .issueType("PII_EXPOSURE")
                .fieldName(fieldName)
                .description("Field may contain PII data")
                .severity("CRITICAL")
                .build();
    }

    public static DataQualityIssue complianceViolation(String recordId, ComplianceViolation violation) {
        return DataQualityIssue.builder()
                .recordId(recordId)
                .issueType("COMPLIANCE_VIOLATION")
                .description(violation.getDescription())
                .severity(violation.getSeverity().name())
                .build();
    }
}