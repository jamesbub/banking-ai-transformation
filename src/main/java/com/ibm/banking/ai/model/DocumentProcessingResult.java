package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.DocumentType;
import com.ibm.banking.ai.enums.ProcessingStatus;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class DocumentProcessingResult {
    private String documentId;
    private DocumentType documentType;
    private Map<String, Object> extractedData;
    private double confidence;
    private ValidationResult validationResult;
    private ComplianceResult complianceResult;
    private List<String> warnings;
    private long processingTimeMs;
    private ProcessingStatus status;

    public static DocumentProcessingResult error(String documentId, String errorMessage) {
        return DocumentProcessingResult.builder()
                .documentId(documentId)
                .status(ProcessingStatus.ERROR)
                .warnings(List.of(errorMessage))
                .confidence(0.0)
                .build();
    }
}