package com.ibm.banking.ai.config;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class GraniteModelConfiguration {
    private String modelId;
    private double temperature;
    private int maxTokens;
    private double topP;
    private double repetitionPenalty;
    private String decodingMethod;

    public Map<String, Object> toParameters() {
        return Map.of(
            "temperature", temperature,
            "max_tokens", maxTokens,
            "top_p", topP,
            "repetition_penalty", repetitionPenalty,
            "decoding_method", decodingMethod
        );
    }
}