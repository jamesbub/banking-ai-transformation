package com.ibm.banking.ai.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "watsonx.ai")
public class WatsonxAiProperties {
    private String projectId;
    private String apiKey;
    private String baseUrl;
    private String region;
}