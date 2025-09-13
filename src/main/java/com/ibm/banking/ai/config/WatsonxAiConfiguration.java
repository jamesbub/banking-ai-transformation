package com.ibm.banking.ai.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;

@Configuration
@EnableConfigurationProperties(WatsonxAiProperties.class)
public class WatsonxAiConfiguration {

    @Autowired
    private WatsonxAiProperties properties;

    @Bean
    public WatsonxAiService watsonxAiService() {
        return WatsonxAiService.builder()
                .projectId(properties.getProjectId())
                .apiKey(properties.getApiKey())
                .baseUrl(properties.getBaseUrl())
                .region(properties.getRegion())
                .build();
    }

    @Bean
    public GraniteModelConfiguration graniteConfig() {
        return GraniteModelConfiguration.builder()
                .modelId("ibm/granite-3-2b-instruct")
                .temperature(0.1)
                .maxTokens(4096)
                .topP(1.0)
                .repetitionPenalty(1.0)
                .decodingMethod("greedy")
                .build();
    }
}