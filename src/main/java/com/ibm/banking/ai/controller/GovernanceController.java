package com.ibm.banking.ai.controller;

import com.ibm.banking.ai.model.*;
import com.ibm.banking.ai.service.AIGovernanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/governance")
public class GovernanceController {

    @Autowired
    private AIGovernanceService governanceService;

    @PostMapping("/review-decision")
    public ResponseEntity<AIDecisionApproval> reviewHighRiskDecision(
            @RequestBody HighRiskDecisionRequest request) {
        AIDecisionApproval approval = governanceService.reviewHighRiskDecision(request);
        return ResponseEntity.ok(approval);
    }

    @GetMapping("/bias-report")
    public ResponseEntity<BiasAssessmentReport> getBiasReport() {
        BiasAssessmentReport report = governanceService.generateBiasReport();
        return ResponseEntity.ok(report);
    }

    @GetMapping("/compliance-status")
    public ResponseEntity<ComplianceAssessmentResult> getComplianceStatus() {
        ComplianceAssessmentResult result = governanceService.performComplianceAssessment();
        return ResponseEntity.ok(result);
    }
}