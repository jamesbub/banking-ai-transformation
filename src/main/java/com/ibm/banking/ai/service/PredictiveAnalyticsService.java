package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class PredictiveAnalyticsService {

    @Autowired
    private MachineLearningService mlService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private InteractionService interactionService;

    public CustomerInsights generateCustomerInsights(String customerId) {
        // Gather customer data from multiple sources
        CustomerProfile profile = customerService.getCustomerProfile(customerId);
        List<Transaction> recentTransactions = transactionService.getRecentTransactions(customerId);
        List<Interaction> serviceInteractions = interactionService.getRecentInteractions(customerId);

        // Generate ML-based insights
        ChurnProbability churnRisk = mlService.predictChurnProbability(profile, recentTransactions);
        SpendingPatterns patterns = mlService.analyzeSpendingPatterns(recentTransactions);
        SentimentAnalysis sentiment = mlService.analyzeSentiment(serviceInteractions);

        return CustomerInsights.builder()
                .customerId(customerId)
                .churnProbability(churnRisk.getProbability())
                .riskLevel(churnRisk.getRiskLevel())
                .spendingPatterns(patterns)
                .sentimentScore(sentiment.getOverallScore())
                .recommendedActions(generateRecommendedActions(churnRisk, patterns, sentiment))
                .generatedAt(Instant.now())
                .build();
    }

    public ChurnPredictionReport generateChurnReport(double threshold) {
        // Implementation would query all customers and predict churn
        return ChurnPredictionReport.builder().build();
    }

    public List<ProductRecommendation> generateProductRecommendations(RecommendationRequest request) {
        // Implementation would use ML models to generate recommendations
        return new ArrayList<>();
    }

    private List<String> generateRecommendedActions(ChurnProbability churn, 
                                                   SpendingPatterns patterns, 
                                                   SentimentAnalysis sentiment) {
        List<String> actions = new ArrayList<>();

        if (churn.getProbability() > 0.7) {
            actions.add("Schedule proactive customer outreach within 48 hours");
            actions.add("Review account for potential service improvements");
        }

        if (sentiment.getOverallScore() < -0.3) {
            actions.add("Prioritize customer service follow-up");
            actions.add("Consider service recovery initiatives");
        }

        if (patterns.getMonthlySpending().compareTo(patterns.getHistoricalAverage().multiply(java.math.BigDecimal.valueOf(1.5))) > 0) {
            actions.add("Offer premium banking services");
            actions.add("Consider investment product recommendations");
        }

        return actions;
    }
}