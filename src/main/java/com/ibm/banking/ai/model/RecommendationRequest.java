package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RecommendationRequest {
    private String customerId;
    private String currentProducts;
    private String customerSegment;
    private int maxRecommendations;
}