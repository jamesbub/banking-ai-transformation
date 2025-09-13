package com.ibm.banking.ai.controller;

import com.ibm.banking.ai.model.*;
import com.ibm.banking.ai.service.PredictiveAnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/analytics")
public class AnalyticsController {

    @Autowired
    private PredictiveAnalyticsService analyticsService;

    @GetMapping("/customer-insights/{customerId}")
    public ResponseEntity<CustomerInsights> getCustomerInsights(@PathVariable String customerId) {
        CustomerInsights insights = analyticsService.generateCustomerInsights(customerId);
        return ResponseEntity.ok(insights);
    }

    @GetMapping("/churn-prediction")
    public ResponseEntity<ChurnPredictionReport> getChurnPredictions(
            @RequestParam(defaultValue = "0.7") double threshold) {
        ChurnPredictionReport report = analyticsService.generateChurnReport(threshold);
        return ResponseEntity.ok(report);
    }

    @PostMapping("/product-recommendations")
    public ResponseEntity<List<ProductRecommendation>> getProductRecommendations(
            @RequestBody RecommendationRequest request) {
        List<ProductRecommendation> recommendations = 
                analyticsService.generateProductRecommendations(request);
        return ResponseEntity.ok(recommendations);
    }
}