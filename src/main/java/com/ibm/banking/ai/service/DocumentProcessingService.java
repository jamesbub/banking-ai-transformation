package com.ibm.banking.ai.service;

import com.ibm.banking.ai.model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DocumentProcessingService {

    private static final Logger log = LoggerFactory.getLogger(DocumentProcessingService.class);

    @Autowired
    private GraniteVisionService visionService;

    @Autowired
    private ComplianceValidationService complianceService;

    public DocumentProcessingResult processFinancialDocument(DocumentUploadRequest request) {
        try {
            // Extract text and structured data using Granite Vision
            DocumentAnalysis analysis = visionService.analyzeDocument(
                request.getDocumentData(), 
                request.getDocumentType()
            );

            // Validate extracted data for completeness and accuracy
            ValidationResult validation = validateExtractedData(analysis);

            // Perform compliance checks based on document type
            ComplianceResult compliance = complianceService.validateDocument(analysis);

            // Generate structured output
            return DocumentProcessingResult.builder()
                    .documentId(request.getDocumentId())
                    .extractedData(analysis.getStructuredData())
                    .confidence(analysis.getConfidence())
                    .validationResult(validation)
                    .complianceResult(compliance)
                    .processingTimeMs(System.currentTimeMillis() - request.getTimestamp())
                    .build();

        } catch (Exception e) {
            log.error("Error processing document: {}", request.getDocumentId(), e);
            return DocumentProcessingResult.error(request.getDocumentId(), e.getMessage());
        }
    }

    private ValidationResult validateExtractedData(DocumentAnalysis analysis) {
        ValidationResult.ValidationResultBuilder result = ValidationResult.builder();

        // Validate required fields based on document type
        var data = analysis.getStructuredData();
        var type = analysis.getDocumentType();

        switch (type) {
            case LOAN_APPLICATION:
                result.addCheck("applicant_name", data.containsKey("applicant_name"));
                result.addCheck("loan_amount", data.containsKey("loan_amount"));
                result.addCheck("income_verification", data.containsKey("annual_income"));
                break;
            case BANK_STATEMENT:
                result.addCheck("account_number", data.containsKey("account_number"));
                result.addCheck("statement_period", data.containsKey("statement_period"));
                result.addCheck("transactions", data.containsKey("transactions"));
                break;
            case ID_VERIFICATION:
                result.addCheck("document_number", data.containsKey("document_number"));
                result.addCheck("expiration_date", data.containsKey("expiration_date"));
                result.addCheck("photo_quality", analysis.getPhotoQualityScore() > 0.8);
                break;
        }

        return result.build();
    }
}