package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Data
@Builder
public class ComplianceAssessmentResult {
    private LocalDate assessmentDate;
    private Map<String, StandardAssessmentResult> standardResults;
    private Map<String, List<RemediationAction>> remediationActions;
    private double overallComplianceScore;
    private boolean fullyCompliant;

    public static class ComplianceAssessmentResultBuilder {
        public ComplianceAssessmentResultBuilder addStandardResult(String standard, StandardAssessmentResult result) {
            if (this.standardResults == null) {
                this.standardResults = new java.util.HashMap<>();
            }
            this.standardResults.put(standard, result);
            return this;
        }

        public ComplianceAssessmentResultBuilder addRemediationActions(String standard, List<RemediationAction> actions) {
            if (this.remediationActions == null) {
                this.remediationActions = new java.util.HashMap<>();
            }
            this.remediationActions.put(standard, actions);
            return this;
        }
    }
}