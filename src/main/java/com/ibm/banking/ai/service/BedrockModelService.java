package com.ibm.banking.ai.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelRequest;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelResponse;

@Service
public class BedrockModelService {

    @Autowired
    private BedrockRuntimeClient bedrockRuntime;

    public String invokeGraniteModel(String prompt, String modelId) {
        InvokeModelRequest request = InvokeModelRequest.builder()
                .modelId(modelId)
                .contentType("application/json")
                .accept("application/json")
                .body(SdkBytes.fromUtf8String(buildRequestBody(prompt)))
                .build();

        InvokeModelResponse response = bedrockRuntime.invokeModel(request);
        return parseResponseBody(response.body().asUtf8String());
    }

    private String buildRequestBody(String prompt) {
        return String.format("""
            {
                "inputText": "%s",
                "textGenerationConfig": {
                    "maxTokenCount": 4096,
                    "stopSequences": [],
                    "temperature": 0.1,
                    "topP": 1.0
                }
            }
            """, prompt.replace(""", "\\""));
    }

    private String parseResponseBody(String responseBody) {
        // Parse JSON response and extract generated text
        // Implementation would use Jackson or similar JSON parser
        return responseBody;
    }
}