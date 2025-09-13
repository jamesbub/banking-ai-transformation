package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DataQualityService {

    @Autowired
    private DataValidationRules validationRules;

    @Autowired
    private ComplianceMonitor complianceMonitor;

    public DataQualityReport validateCustomerData(CustomerDataBatch batch) {
        DataQualityReport.DataQualityReportBuilder report = DataQualityReport.builder();
        report.batchId(batch.getBatchId());
        report.recordCount(batch.getRecords().size());
        report.validationStartTime(Instant.now());

        int validRecords = 0;
        int invalidRecords = 0;
        List<DataQualityIssue> issues = new ArrayList<>();

        for (CustomerRecord record : batch.getRecords()) {
            DataValidationResult result = validateSingleRecord(record);

            if (result.isValid()) {
                validRecords++;
            } else {
                invalidRecords++;
                issues.addAll(result.getIssues());
            }

            // Check for compliance violations
            ComplianceCheckResult complianceResult = complianceMonitor.checkCompliance(record);
            if (!complianceResult.isCompliant()) {
                issues.addAll(complianceResult.getViolations()
                    .stream()
                    .map(v -> DataQualityIssue.complianceViolation(record.getCustomerId(), v))
                    .collect(Collectors.toList()));
                invalidRecords++;
            }
        }

        return report
                .validRecords(validRecords)
                .invalidRecords(invalidRecords)
                .qualityScore(calculateQualityScore(validRecords, invalidRecords))
                .issues(issues)
                .validationEndTime(Instant.now())
                .build();
    }

    private DataValidationResult validateSingleRecord(CustomerRecord record) {
        List<DataQualityIssue> issues = new ArrayList<>();

        // Validate required fields
        if (isNullOrEmpty(record.getCustomerId())) {
            issues.add(DataQualityIssue.missingField(record.getRecordId(), "customerId"));
        }

        if (isNullOrEmpty(record.getEmail()) || !isValidEmail(record.getEmail())) {
            issues.add(DataQualityIssue.invalidField(record.getRecordId(), "email", record.getEmail()));
        }

        // Validate data formats
        if (record.getPhoneNumber() != null && !isValidPhoneNumber(record.getPhoneNumber())) {
            issues.add(DataQualityIssue.invalidFormat(record.getRecordId(), "phoneNumber"));
        }

        // Validate business rules
        if (record.getAccountBalance() != null && record.getAccountBalance().compareTo(java.math.BigDecimal.ZERO) < 0) {
            issues.add(DataQualityIssue.businessRuleViolation(record.getRecordId(), 
                "Account balance cannot be negative"));
        }

        // Check for PII exposure
        if (containsPII(record.getNotes())) {
            issues.add(DataQualityIssue.piiExposure(record.getRecordId(), "notes"));
        }

        return new DataValidationResult(issues.isEmpty(), issues);
    }

    private boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    private boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber != null && phoneNumber.matches("\\+?[1-9]\\d{1,14}");
    }

    private double calculateQualityScore(int valid, int invalid) {
        int total = valid + invalid;
        return total > 0 ? (double) valid / total : 0.0;
    }

    private boolean containsPII(String text) {
        if (text == null) return false;

        // Check for common PII patterns
        String[] piiPatterns = {
            "\\d{3}-\\d{2}-\\d{4}", // SSN pattern
            "\\d{4}\\s\\d{4}\\s\\d{4}\\s\\d{4}", // Credit card pattern
            "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}" // Email pattern
        };

        for (String pattern : piiPatterns) {
            if (text.matches(".*" + pattern + ".*")) {
                return true;
            }
        }

        return false;
    }
}