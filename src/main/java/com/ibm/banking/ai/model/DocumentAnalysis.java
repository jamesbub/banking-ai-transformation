package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.DocumentType;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class DocumentAnalysis {
    private Map<String, Object> structuredData;
    private double confidence;
    private DocumentType documentType;
    private double photoQualityScore;
}