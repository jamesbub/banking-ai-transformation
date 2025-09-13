package com.ibm.banking.ai.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@Service
@Slf4j
public class BiasMitigationService {

    private static final double ACCEPTABLE_BIAS_THRESHOLD = 0.1;

    @Autowired
    private BiasDetectionEngine biasDetector;

    @Autowired
    private FairnessMetricsCalculator fairnessCalculator;

    @Autowired
    private AIDecisionService aiDecisionService;

    @Autowired
    private BiasReportingService biasReportingService;

    @Autowired
    private MitigationActionService mitigationActionService;

    @Autowired
    private EthicsAlertService ethicsAlertService;

    @Scheduled(cron = "0 0 1 * * ?") // Daily bias monitoring at 1 AM
    public void performDailyBiasAssessment() {
        BiasAssessmentReport report = BiasAssessmentReport.builder()
                .assessmentDate(LocalDate.now())
                .build();

        // Assess bias across protected characteristics
        List<String> protectedCharacteristics = List.of(
            "age", "gender", "race", "ethnicity", "religion", 
            "disability_status", "marital_status", "national_origin"
        );

        for (String characteristic : protectedCharacteristics) {
            BiasMetrics metrics = assessBiasForCharacteristic(characteristic);
            report.addCharacteristicMetrics(characteristic, metrics);

            // Check if bias exceeds acceptable thresholds
            if (metrics.getBiasScore() > ACCEPTABLE_BIAS_THRESHOLD) {
                triggerBiasMitigationActions(characteristic, metrics);
            }
        }

        // Generate comprehensive report
        biasReportingService.publishBiasReport(report);
    }

    private BiasMetrics assessBiasForCharacteristic(String characteristic) {
        // Collect recent AI decisions for analysis
        List<AIDecision> recentDecisions = aiDecisionService.getRecentDecisions(
            Duration.ofDays(7), characteristic
        );

        // Calculate fairness metrics
        FairnessMetrics fairnessMetrics = fairnessCalculator.calculateFairness(
            recentDecisions, characteristic
        );

        // Detect specific bias patterns
        BiasDetectionResult biasDetection = biasDetector.detectBias(
            recentDecisions, characteristic
        );

        return BiasMetrics.builder()
                .characteristic(characteristic)
                .sampleSize(recentDecisions.size())
                .biasScore(biasDetection.getBiasScore())
                .disparateImpactRatio(fairnessMetrics.getDisparateImpactRatio())
                .equalOpportunityDifference(fairnessMetrics.getEqualOpportunityDifference())
                .demographicParity(fairnessMetrics.getDemographicParity())
                .detectedPatterns(biasDetection.getDetectedPatterns())
                .confidenceLevel(biasDetection.getConfidence())
                .build();
    }

    private void triggerBiasMitigationActions(String characteristic, BiasMetrics metrics) {
        log.warn("Bias threshold exceeded for characteristic: {} with score: {}", 
                characteristic, metrics.getBiasScore());

        // Immediate actions
        List<MitigationAction> immediateActions = List.of(
            new ModelRetrainingAction(characteristic, metrics),
            new DataAugmentationAction(characteristic),
            new ThresholdAdjustmentAction(characteristic, metrics),
            new ManualReviewFlagAction(characteristic)
        );

        mitigationActionService.executeActions(immediateActions);

        // Alert ethics board and stakeholders
        ethicsAlertService.sendBiasAlert(characteristic, metrics, immediateActions);
    }

    public BiasAnalysisResult analyzeBiasInModel(String modelId, BiasAnalysisRequest request) {
        log.info("Performing bias analysis for model: {}", modelId);

        try {
            // Step 1: Collect model decisions for analysis
            List<AIDecision> modelDecisions = aiDecisionService.getDecisionsByModel(
                modelId, request.getAnalysisPeriod()
            );

            // Step 2: Analyze bias across multiple dimensions
            MultidimensionalBiasAnalysis biasAnalysis = performMultidimensionalAnalysis(
                modelDecisions, request.getProtectedAttributes()
            );

            // Step 3: Calculate intersectional bias
            IntersectionalBiasAnalysis intersectionalAnalysis = analyzeIntersectionalBias(
                modelDecisions, request.getProtectedAttributes()
            );

            // Step 4: Generate mitigation recommendations
            List<BiasEvaluatorPrescriptions> recommendations = generateMitigationRecommendations(
                biasAnalysis, intersectionalAnalysis
            );

            // Step 5: Create comprehensive report
            BiasAnalysisReport report = createBiasAnalysisReport(
                modelId, biasAnalysis, intersectionalAnalysis, recommendations
            );

            return BiasAnalysisResult.builder()
                    .modelId(modelId)
                    .analysisTimestamp(java.time.Instant.now())
                    .biasAnalysis(biasAnalysis)
                    .intersectionalAnalysis(intersectionalAnalysis)
                    .recommendations(recommendations)
                    .report(report)
                    .overallBiasScore(calculateOverallBiasScore(biasAnalysis))
                    .riskLevel(determineRiskLevel(biasAnalysis))
                    .build();

        } catch (Exception e) {
            log.error("Error analyzing bias in model: {}", modelId, e);
            throw new BiasAnalysisException("Failed to analyze bias in model: " + modelId, e);
        }
    }

    private MultidimensionalBiasAnalysis performMultidimensionalAnalysis(
            List<AIDecision> decisions, List<String> protectedAttributes) {

        MultidimensionalBiasAnalysis.Builder analysisBuilder = MultidimensionalBiasAnalysis.builder();

        for (String attribute : protectedAttributes) {
            // Calculate bias metrics for each protected attribute
            BiasMetrics metrics = calculateBiasMetricsForAttribute(decisions, attribute);
            analysisBuilder.addAttributeMetrics(attribute, metrics);

            // Perform statistical significance testing
            StatisticalSignificanceResult significance = testStatisticalSignificance(decisions, attribute);
            analysisBuilder.addSignificanceResult(attribute, significance);
        }

        return analysisBuilder.build();
    }

    private BiasMetrics calculateBiasMetricsForAttribute(List<AIDecision> decisions, String attribute) {
        // Group decisions by attribute values
        var decisionsByGroup = decisions.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                    decision -> decision.getAttributeValue(attribute)
                ));

        // Calculate metrics for each group
        double disparateImpact = calculateDisparateImpact(decisionsByGroup);
        double equalOpportunity = calculateEqualOpportunity(decisionsByGroup);
        double demographicParity = calculateDemographicParity(decisionsByGroup);
        double equalizesOdds = calculateEqualizedOdds(decisionsByGroup);

        return BiasMetrics.builder()
                .characteristic(attribute)
                .disparateImpactRatio(disparateImpact)
                .equalOpportunityDifference(equalOpportunity)
                .demographicParity(demographicParity)
                .equalizedOdds(equalizesOdds)
                .biasScore(Math.max(Math.max(disparateImpact, equalOpportunity), demographicParity))
                .build();
    }

    private double calculateDisparateImpact(java.util.Map<String, List<AIDecision>> decisionsByGroup) {
        // Implementation of disparate impact calculation
        // Disparate Impact = (Positive Rate for Protected Group) / (Positive Rate for Reference Group)

        if (decisionsByGroup.size() < 2) return 1.0; // No bias if only one group

        var groupRates = decisionsByGroup.entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(
                    java.util.Map.Entry::getKey,
                    entry -> calculatePositiveRate(entry.getValue())
                ));

        double maxRate = groupRates.values().stream().mapToDouble(Double::doubleValue).max().orElse(1.0);
        double minRate = groupRates.values().stream().mapToDouble(Double::doubleValue).min().orElse(1.0);

        return minRate / maxRate; // Returns value between 0 and 1, where 1 is no bias
    }

    private double calculatePositiveRate(List<AIDecision> decisions) {
        if (decisions.isEmpty()) return 0.0;

        long positiveDecisions = decisions.stream()
                .mapToLong(decision -> decision.isPositiveOutcome() ? 1 : 0)
                .sum();

        return (double) positiveDecisions / decisions.size();
    }

    private double calculateEqualOpportunity(java.util.Map<String, List<AIDecision>> decisionsByGroup) {
        // Equal Opportunity: True Positive Rate should be equal across groups
        var truePositiveRates = decisionsByGroup.entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(
                    java.util.Map.Entry::getKey,
                    entry -> calculateTruePositiveRate(entry.getValue())
                ));

        if (truePositiveRates.size() < 2) return 0.0;

        double maxRate = truePositiveRates.values().stream().mapToDouble(Double::doubleValue).max().orElse(0.0);
        double minRate = truePositiveRates.values().stream().mapToDouble(Double::doubleValue).min().orElse(0.0);

        return Math.abs(maxRate - minRate); // Returns difference, where 0 is no bias
    }

    private double calculateTruePositiveRate(List<AIDecision> decisions) {
        List<AIDecision> actualPositives = decisions.stream()
                .filter(decision -> decision.isActualPositive())
                .collect(java.util.stream.Collectors.toList());

        if (actualPositives.isEmpty()) return 0.0;

        long truePositives = actualPositives.stream()
                .mapToLong(decision -> decision.isPredictedPositive() ? 1 : 0)
                .sum();

        return (double) truePositives / actualPositives.size();
    }

    private double calculateDemographicParity(java.util.Map<String, List<AIDecision>> decisionsByGroup) {
        // Demographic Parity: Positive prediction rate should be equal across groups
        var positiveRates = decisionsByGroup.entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(
                    java.util.Map.Entry::getKey,
                    entry -> calculatePositiveRate(entry.getValue())
                ));

        if (positiveRates.size() < 2) return 0.0;

        double maxRate = positiveRates.values().stream().mapToDouble(Double::doubleValue).max().orElse(0.0);
        double minRate = positiveRates.values().stream().mapToDouble(Double::doubleValue).min().orElse(0.0);

        return Math.abs(maxRate - minRate); // Returns difference, where 0 is no bias
    }

    private double calculateEqualizedOdds(java.util.Map<String, List<AIDecision>> decisionsByGroup) {
        // Equalized Odds: Both TPR and FPR should be equal across groups
        double tprDifference = calculateEqualOpportunity(decisionsByGroup);
        double fprDifference = calculateFalsePositiveRateDifference(decisionsByGroup);

        return Math.max(tprDifference, fprDifference);
    }

    private double calculateFalsePositiveRateDifference(java.util.Map<String, List<AIDecision>> decisionsByGroup) {
        var falsePositiveRates = decisionsByGroup.entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(
                    java.util.Map.Entry::getKey,
                    entry -> calculateFalsePositiveRate(entry.getValue())
                ));

        if (falsePositiveRates.size() < 2) return 0.0;

        double maxRate = falsePositiveRates.values().stream().mapToDouble(Double::doubleValue).max().orElse(0.0);
        double minRate = falsePositiveRates.values().stream().mapToDouble(Double::doubleValue).min().orElse(0.0);

        return Math.abs(maxRate - minRate);
    }

    private double calculateFalsePositiveRate(List<AIDecision> decisions) {
        List<AIDecision> actualNegatives = decisions.stream()
                .filter(decision -> !decision.isActualPositive())
                .collect(java.util.stream.Collectors.toList());

        if (actualNegatives.isEmpty()) return 0.0;

        long falsePositives = actualNegatives.stream()
                .mapToLong(decision -> decision.isPredictedPositive() ? 1 : 0)
                .sum();

        return (double) falsePositives / actualNegatives.size();
    }

    private StatisticalSignificanceResult testStatisticalSignificance(List<AIDecision> decisions, String attribute) {
        // Implement statistical significance testing (e.g., Chi-square test)
        // This is a simplified implementation
        return StatisticalSignificanceResult.builder()
                .attribute(attribute)
                .testStatistic(0.0)
                .pValue(0.05)
                .isSignificant(false)
                .confidenceLevel(0.95)
                .build();
    }

    private IntersectionalBiasAnalysis analyzeIntersectionalBias(List<AIDecision> decisions, List<String> protectedAttributes) {
        // Analyze bias at intersections of multiple protected attributes
        IntersectionalBiasAnalysis.Builder analysisBuilder = IntersectionalBiasAnalysis.builder();

        // Generate all combinations of protected attributes
        List<List<String>> attributeCombinations = generateAttributeCombinations(protectedAttributes);

        for (List<String> combination : attributeCombinations) {
            if (combination.size() > 1) { // Only analyze intersections
                IntersectionBiasMetrics metrics = calculateIntersectionBias(decisions, combination);
                analysisBuilder.addIntersectionMetrics(combination, metrics);
            }
        }

        return analysisBuilder.build();
    }

    private List<List<String>> generateAttributeCombinations(List<String> attributes) {
        List<List<String>> combinations = new ArrayList<>();

        // Generate all possible combinations of attributes
        for (int i = 0; i < attributes.size(); i++) {
            for (int j = i + 1; j < attributes.size(); j++) {
                combinations.add(List.of(attributes.get(i), attributes.get(j)));
            }
        }

        // Add three-way combinations if there are enough attributes
        if (attributes.size() >= 3) {
            for (int i = 0; i < attributes.size(); i++) {
                for (int j = i + 1; j < attributes.size(); j++) {
                    for (int k = j + 1; k < attributes.size(); k++) {
                        combinations.add(List.of(attributes.get(i), attributes.get(j), attributes.get(k)));
                    }
                }
            }
        }

        return combinations;
    }

    private IntersectionBiasMetrics calculateIntersectionBias(List<AIDecision> decisions, List<String> attributes) {
        // Group decisions by the intersection of multiple attributes
        var intersectionGroups = decisions.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                    decision -> attributes.stream()
                        .map(attr -> attr + ":" + decision.getAttributeValue(attr))
                        .collect(java.util.stream.Collectors.joining("|"))
                ));

        // Calculate bias metrics for the intersection
        double intersectionBiasScore = calculateIntersectionBiasScore(intersectionGroups);

        return IntersectionBiasMetrics.builder()
                .attributes(attributes)
                .intersectionBiasScore(intersectionBiasScore)
                .groupCount(intersectionGroups.size())
                .sampleSize(decisions.size())
                .significanceLevel(calculateSignificanceLevel(intersectionGroups))
                .build();
    }

    private double calculateIntersectionBiasScore(java.util.Map<String, List<AIDecision>> intersectionGroups) {
        if (intersectionGroups.size() < 2) return 0.0;

        var positiveRates = intersectionGroups.values().stream()
                .mapToDouble(this::calculatePositiveRate)
                .toArray();

        // Calculate coefficient of variation as a measure of bias
        double mean = java.util.Arrays.stream(positiveRates).average().orElse(0.0);
        double variance = java.util.Arrays.stream(positiveRates)
                .map(rate -> Math.pow(rate - mean, 2))
                .average().orElse(0.0);
        double stdDev = Math.sqrt(variance);

        return mean > 0 ? stdDev / mean : 0.0; // Coefficient of variation
    }

    private double calculateSignificanceLevel(java.util.Map<String, List<AIDecision>> intersectionGroups) {
        // Simplified significance calculation
        int totalSamples = intersectionGroups.values().stream()
                .mapToInt(List::size)
                .sum();

        return totalSamples > 100 ? 0.95 : 0.80; // Higher significance with more samples
    }

    private List<BiasEvaluatorPrescriptions> generateMitigationRecommendations(
            MultidimensionalBiasAnalysis biasAnalysis, 
            IntersectionalBiasAnalysis intersectionalAnalysis) {

        List<BiasEvaluatorPrescriptions> recommendations = new ArrayList<>();

        // Generate recommendations based on bias analysis results
        for (var entry : biasAnalysis.getAttributeMetrics().entrySet()) {
            String attribute = entry.getKey();
            BiasMetrics metrics = entry.getValue();

            if (metrics.getBiasScore() > ACCEPTABLE_BIAS_THRESHOLD) {
                recommendations.addAll(generateAttributeSpecificRecommendations(attribute, metrics));
            }
        }

        // Add intersectional bias recommendations
        for (var entry : intersectionalAnalysis.getIntersectionMetrics().entrySet()) {
            List<String> attributes = entry.getKey();
            IntersectionBiasMetrics metrics = entry.getValue();

            if (metrics.getIntersectionBiasScore() > ACCEPTABLE_BIAS_THRESHOLD) {
                recommendations.addAll(generateIntersectionalRecommendations(attributes, metrics));
            }
        }

        return recommendations;
    }

    private List<BiasEvaluatorPrescriptions> generateAttributeSpecificRecommendations(String attribute, BiasMetrics metrics) {
        List<BiasEvaluatorPrescriptions> recommendations = new ArrayList<>();

        if (metrics.getDisparateImpactRatio() < 0.8) {
            recommendations.add(BiasEvaluatorPrescriptions.builder()
                    .recommendationType("Data Augmentation")
                    .description("Increase representation of underrepresented groups in training data for attribute: " + attribute)
                    .priority(RecommendationPriority.HIGH)
                    .estimatedEffort("Medium")
                    .expectedImpact("High reduction in disparate impact")
                    .implementation("Collect additional training samples or use synthetic data generation")
                    .build());
        }

        if (metrics.getEqualOpportunityDifference() > 0.1) {
            recommendations.add(BiasEvaluatorPrescriptions.builder()
                    .recommendationType("Model Calibration")
                    .description("Calibrate model thresholds to ensure equal opportunity across groups for attribute: " + attribute)
                    .priority(RecommendationPriority.HIGH)
                    .estimatedEffort("Low")
                    .expectedImpact("Improved equal opportunity metrics")
                    .implementation("Adjust decision thresholds per group to equalize true positive rates")
                    .build());
        }

        return recommendations;
    }

    private List<BiasEvaluatorPrescriptions> generateIntersectionalRecommendations(List<String> attributes, IntersectionBiasMetrics metrics) {
        List<BiasEvaluatorPrescriptions> recommendations = new ArrayList<>();

        recommendations.add(BiasEvaluatorPrescriptions.builder()
                .recommendationType("Intersectional Analysis")
                .description("Implement specific bias mitigation for intersection of: " + String.join(", ", attributes))
                .priority(RecommendationPriority.MEDIUM)
                .estimatedEffort("High")
                .expectedImpact("Reduced intersectional bias")
                .implementation("Develop targeted interventions for identified intersectional groups")
                .build());

        return recommendations;
    }

    private BiasAnalysisReport createBiasAnalysisReport(String modelId, 
                                                       MultidimensionalBiasAnalysis biasAnalysis,
                                                       IntersectionalBiasAnalysis intersectionalAnalysis,
                                                       List<BiasEvaluatorPrescriptions> recommendations) {
        return BiasAnalysisReport.builder()
                .modelId(modelId)
                .analysisDate(LocalDate.now())
                .executiveSummary(generateExecutiveSummary(biasAnalysis, intersectionalAnalysis))
                .biasAnalysis(biasAnalysis)
                .intersectionalAnalysis(intersectionalAnalysis)
                .recommendations(recommendations)
                .overallRiskAssessment(assessOverallRisk(biasAnalysis, intersectionalAnalysis))
                .nextSteps(generateNextSteps(recommendations))
                .build();
    }

    private String generateExecutiveSummary(MultidimensionalBiasAnalysis biasAnalysis, 
                                          IntersectionalBiasAnalysis intersectionalAnalysis) {
        return "Comprehensive bias analysis completed for model. Key findings include analysis of " +
               biasAnalysis.getAttributeMetrics().size() + " protected attributes and " +
               intersectionalAnalysis.getIntersectionMetrics().size() + " intersectional combinations.";
    }

    private RiskAssessment assessOverallRisk(MultidimensionalBiasAnalysis biasAnalysis, 
                                           IntersectionalBiasAnalysis intersectionalAnalysis) {
        double maxBiasScore = biasAnalysis.getAttributeMetrics().values().stream()
                .mapToDouble(BiasMetrics::getBiasScore)
                .max().orElse(0.0);

        RiskLevel riskLevel;
        if (maxBiasScore > 0.3) {
            riskLevel = RiskLevel.HIGH;
        } else if (maxBiasScore > 0.1) {
            riskLevel = RiskLevel.MEDIUM;
        } else {
            riskLevel = RiskLevel.LOW;
        }

        return RiskAssessment.builder()
                .overallRiskLevel(riskLevel)
                .maxBiasScore(maxBiasScore)
                .riskFactors(identifyRiskFactors(biasAnalysis, intersectionalAnalysis))
                .mitigationRequired(maxBiasScore > ACCEPTABLE_BIAS_THRESHOLD)
                .build();
    }

    private List<String> identifyRiskFactors(MultidimensionalBiasAnalysis biasAnalysis, 
                                           IntersectionalBiasAnalysis intersectionalAnalysis) {
        List<String> riskFactors = new ArrayList<>();

        biasAnalysis.getAttributeMetrics().entrySet().stream()
                .filter(entry -> entry.getValue().getBiasScore() > ACCEPTABLE_BIAS_THRESHOLD)
                .forEach(entry -> riskFactors.add("High bias detected for attribute: " + entry.getKey()));

        if (!intersectionalAnalysis.getIntersectionMetrics().isEmpty()) {
            riskFactors.add("Intersectional bias patterns detected");
        }

        return riskFactors;
    }

    private List<String> generateNextSteps(List<BiasEvaluatorPrescriptions> recommendations) {
        return recommendations.stream()
                .filter(rec -> rec.getPriority() == RecommendationPriority.HIGH)
                .map(rec -> "Implement " + rec.getRecommendationType() + ": " + rec.getDescription())
                .collect(java.util.stream.Collectors.toList());
    }

    private double calculateOverallBiasScore(MultidimensionalBiasAnalysis biasAnalysis) {
        return biasAnalysis.getAttributeMetrics().values().stream()
                .mapToDouble(BiasMetrics::getBiasScore)
                .max().orElse(0.0);
    }

    private RiskLevel determineRiskLevel(MultidimensionalBiasAnalysis biasAnalysis) {
        double maxBiasScore = calculateOverallBiasScore(biasAnalysis);

        if (maxBiasScore > 0.3) return RiskLevel.HIGH;
        else if (maxBiasScore > 0.1) return RiskLevel.MEDIUM;
        else return RiskLevel.LOW;
    }
}