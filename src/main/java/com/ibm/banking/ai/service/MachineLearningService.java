package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MachineLearningService {

    public ChurnProbability predictChurnProbability(CustomerProfile profile, List<Transaction> transactions) {
        return ChurnProbability.builder()
                .probability(0.3)
                .riskLevel("Low")
                .build();
    }

    public SpendingPatterns analyzeSpendingPatterns(List<Transaction> transactions) {
        return SpendingPatterns.builder()
                .monthlySpending(java.math.BigDecimal.valueOf(2500))
                .historicalAverage(java.math.BigDecimal.valueOf(2000))
                .primaryCategory("Groceries")
                .build();
    }

    public SentimentAnalysis analyzeSentiment(List<Interaction> interactions) {
        return SentimentAnalysis.builder()
                .overallScore(0.5)
                .sentiment("Positive")
                .confidence(0.8)
                .build();
    }
}