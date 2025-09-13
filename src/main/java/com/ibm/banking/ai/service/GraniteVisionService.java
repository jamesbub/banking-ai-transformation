package com.ibm.banking.ai.service;

import com.ibm.banking.ai.enums.DocumentType;
import com.ibm.banking.ai.model.DocumentAnalysis;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class GraniteVisionService {

    public DocumentAnalysis analyzeDocument(byte[] documentData, DocumentType documentType) {
        return DocumentAnalysis.builder()
                .structuredData(new HashMap<>())
                .confidence(0.9)
                .documentType(documentType)
                .photoQualityScore(0.85)
                .build();
    }
}