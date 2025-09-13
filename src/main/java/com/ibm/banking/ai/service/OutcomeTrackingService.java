package com.ibm.banking.ai.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@Service
public class OutcomeTrackingService {

    private static final Logger logger = LoggerFactory.getLogger(OutcomeTrackingService.class);

    @Autowired
    private MetricsService metricsService;

    @Autowired
    private ReportDistributionService reportDistributionService;

    @Autowired
    private AlertService alertService;

    @Scheduled(cron = "0 0 8 * * MON") // Weekly reporting on Mondays
    public void generateWeeklyOutcomeReport() {
        logger.info("Starting weekly outcome report generation");

        try {
            OutcomeReport report = OutcomeReport.builder()
                .reportingPeriod(getLastWeekPeriod())
                .customerExperienceMetrics(calculateCustomerMetrics())
                .operationalEfficiencyMetrics(calculateOperationalMetrics())
                .financialImpactMetrics(calculateFinancialMetrics())
                .aiPerformanceMetrics(calculateAIMetrics())
                .complianceMetrics(calculateComplianceMetrics())
                .generatedAt(LocalDateTime.now())
                .build();

            // Distribute report to stakeholders
            reportDistributionService.distributeOutcomeReport(report);

            // Check for any concerning trends
            List<OutcomeAlert> alerts = analyzeOutcomeTrends(report);
            if (!alerts.isEmpty()) {
                logger.warn("Found {} concerning trends in outcome report", alerts.size());
                alertService.sendOutcomeAlerts(alerts);
            }

            logger.info("Weekly outcome report generated and distributed successfully");

        } catch (Exception e) {
            logger.error("Error generating weekly outcome report", e);
            throw new RuntimeException("Failed to generate weekly outcome report", e);
        }
    }

    private CustomerExperienceMetrics calculateCustomerMetrics() {
        logger.debug("Calculating customer experience metrics");

        return CustomerExperienceMetrics.builder()
            .averageResponseTime(metricsService.getAverageResponseTime())
            .customerSatisfactionScore(metricsService.getCurrentCSAT())
            .firstContactResolutionRate(metricsService.getFCRRate())
            .customerRetentionRate(metricsService.getRetentionRate())
            .netPromoterScore(metricsService.getCurrentNPS())
            .totalInteractions(metricsService.getTotalInteractions())
            .escalationRate(metricsService.getEscalationRate())
            .build();
    }

    private OperationalEfficiencyMetrics calculateOperationalMetrics() {
        logger.debug("Calculating operational efficiency metrics");

        return OperationalEfficiencyMetrics.builder()
            .automationRate(metricsService.getAutomationRate())
            .agentProductivity(metricsService.getAgentProductivity())
            .processEfficiencyGain(metricsService.getProcessEfficiency())
            .costReductionPercentage(metricsService.getCostReduction())
            .systemUptime(metricsService.getSystemUptime())
            .averageHandlingTime(metricsService.getAverageHandlingTime())
            .throughputRate(metricsService.getThroughputRate())
            .build();
    }

    private FinancialImpactMetrics calculateFinancialMetrics() {
        logger.debug("Calculating financial impact metrics");

        return FinancialImpactMetrics.builder()
            .costSavings(metricsService.getTotalCostSavings())
            .revenueImpact(metricsService.getRevenueImpact())
            .returnOnInvestment(metricsService.getROI())
            .operationalCostReduction(metricsService.getOperationalCostReduction())
            .customerLifetimeValueChange(metricsService.getCLVChange())
            .efficiencyGainValue(metricsService.getEfficiencyGainValue())
            .build();
    }

    private AIPerformanceMetrics calculateAIMetrics() {
        logger.debug("Calculating AI performance metrics");

        return AIPerformanceMetrics.builder()
            .modelAccuracy(metricsService.getModelAccuracy())
            .predictionConfidenceScore(metricsService.getPredictionConfidence())
            .falsePositiveRate(metricsService.getFalsePositiveRate())
            .falseNegativeRate(metricsService.getFalseNegativeRate())
            .modelLatency(metricsService.getModelLatency())
            .dataQualityScore(metricsService.getDataQualityScore())
            .modelDriftDetection(metricsService.getModelDrift())
            .trainingDataFreshness(metricsService.getTrainingDataFreshness())
            .build();
    }

    private ComplianceMetrics calculateComplianceMetrics() {
        logger.debug("Calculating compliance metrics");

        return ComplianceMetrics.builder()
            .dataPrivacyCompliance(metricsService.getDataPrivacyCompliance())
            .regulatoryAdherence(metricsService.getRegulatoryAdherence())
            .auditTrailCompleteness(metricsService.getAuditTrailCompleteness())
            .securityIncidentCount(metricsService.getSecurityIncidentCount())
            .gdprComplianceScore(metricsService.getGDPRComplianceScore())
            .ethicalAIScore(metricsService.getEthicalAIScore())
            .biasDetectionResults(metricsService.getBiasDetectionResults())
            .build();
    }

    private ReportingPeriod getLastWeekPeriod() {
        LocalDate endDate = LocalDate.now().minusDays(1); // Yesterday
        LocalDate startDate = endDate.minusDays(6); // 7 days ago

        return ReportingPeriod.builder()
            .startDate(startDate)
            .endDate(endDate)
            .periodType("WEEKLY")
            .weekNumber(startDate.getDayOfYear() / 7 + 1)
            .year(startDate.getYear())
            .build();
    }

    private List<OutcomeAlert> analyzeOutcomeTrends(OutcomeReport report) {
        logger.debug("Analyzing outcome trends for alerts");

        List<OutcomeAlert> alerts = new ArrayList<>();

        // Customer Experience Alerts
        if (report.getCustomerExperienceMetrics().getCustomerSatisfactionScore() < 3.5) {
            alerts.add(createAlert("LOW_CUSTOMER_SATISFACTION", 
                "Customer satisfaction score below threshold: " + 
                report.getCustomerExperienceMetrics().getCustomerSatisfactionScore(),
                AlertSeverity.HIGH));
        }

        if (report.getCustomerExperienceMetrics().getFirstContactResolutionRate() < 0.70) {
            alerts.add(createAlert("LOW_FCR_RATE",
                "First contact resolution rate below 70%: " + 
                report.getCustomerExperienceMetrics().getFirstContactResolutionRate(),
                AlertSeverity.MEDIUM));
        }

        // Operational Efficiency Alerts
        if (report.getOperationalEfficiencyMetrics().getSystemUptime() < 0.99) {
            alerts.add(createAlert("LOW_SYSTEM_UPTIME",
                "System uptime below 99%: " + 
                report.getOperationalEfficiencyMetrics().getSystemUptime(),
                AlertSeverity.HIGH));
        }

        // AI Performance Alerts
        if (report.getAiPerformanceMetrics().getModelAccuracy() < 0.85) {
            alerts.add(createAlert("LOW_MODEL_ACCURACY",
                "AI model accuracy below 85%: " + 
                report.getAiPerformanceMetrics().getModelAccuracy(),
                AlertSeverity.HIGH));
        }

        // Financial Impact Alerts
        if (report.getFinancialImpactMetrics().getReturnOnInvestment() < 0.15) {
            alerts.add(createAlert("LOW_ROI",
                "ROI below expected threshold: " + 
                report.getFinancialImpactMetrics().getReturnOnInvestment(),
                AlertSeverity.MEDIUM));
        }

        // Compliance Alerts
        if (report.getComplianceMetrics().getDataPrivacyCompliance() < 0.95) {
            alerts.add(createAlert("COMPLIANCE_ISSUE",
                "Data privacy compliance below 95%: " + 
                report.getComplianceMetrics().getDataPrivacyCompliance(),
                AlertSeverity.CRITICAL));
        }

        return alerts;
    }

    private OutcomeAlert createAlert(String alertType, String message, AlertSeverity severity) {
        return OutcomeAlert.builder()
            .alertType(alertType)
            .message(message)
            .severity(severity)
            .timestamp(LocalDateTime.now())
            .requiresAction(severity == AlertSeverity.CRITICAL || severity == AlertSeverity.HIGH)
            .build();
    }

    // Manual trigger for generating reports (for testing or ad-hoc needs)
    public OutcomeReport generateOnDemandReport() {
        logger.info("Generating on-demand outcome report");

        return OutcomeReport.builder()
            .reportingPeriod(getLastWeekPeriod())
            .customerExperienceMetrics(calculateCustomerMetrics())
            .operationalEfficiencyMetrics(calculateOperationalMetrics())
            .financialImpactMetrics(calculateFinancialMetrics())
            .aiPerformanceMetrics(calculateAIMetrics())
            .complianceMetrics(calculateComplianceMetrics())
            .generatedAt(LocalDateTime.now())
            .build();
    }

    // Get historical trends for analysis
    public List<OutcomeReport> getHistoricalReports(int weeks) {
        logger.info("Retrieving historical outcome reports for {} weeks", weeks);

        // This would typically fetch from a database
        // Implementation depends on your data storage strategy
        return metricsService.getHistoricalReports(weeks);
    }

    // Calculate performance trends
    public TrendAnalysis calculatePerformanceTrends(int weeks) {
        List<OutcomeReport> historicalReports = getHistoricalReports(weeks);

        return TrendAnalysis.builder()
            .customerSatisfactionTrend(calculateTrend(historicalReports, 
                report -> report.getCustomerExperienceMetrics().getCustomerSatisfactionScore()))
            .operationalEfficiencyTrend(calculateTrend(historicalReports,
                report -> report.getOperationalEfficiencyMetrics().getAutomationRate()))
            .financialImpactTrend(calculateTrend(historicalReports,
                report -> report.getFinancialImpactMetrics().getReturnOnInvestment()))
            .aiPerformanceTrend(calculateTrend(historicalReports,
                report -> report.getAiPerformanceMetrics().getModelAccuracy()))
            .complianceTrend(calculateTrend(historicalReports,
                report -> report.getComplianceMetrics().getDataPrivacyCompliance()))
            .build();
    }

    private Double calculateTrend(List<OutcomeReport> reports, 
                                  java.util.function.Function<OutcomeReport, Double> metricExtractor) {
        if (reports.size() < 2) {
            return 0.0;
        }

        double firstValue = metricExtractor.apply(reports.get(0));
        double lastValue = metricExtractor.apply(reports.get(reports.size() - 1));

        return ((lastValue - firstValue) / firstValue) * 100; // Percentage change
    }
}

// Supporting enums and classes would typically be in separate files
enum AlertSeverity {
    LOW, MEDIUM, HIGH, CRITICAL
}
