package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WatsonxAiService {
    private String projectId;
    private String apiKey;
    private String baseUrl;
    private String region;

    public GenerationResponse generate(GenerationRequest request) {
        // Implementation would connect to actual Watsonx API
        return GenerationResponse.builder()
                .response("Generated response")
                .build();
    }
}