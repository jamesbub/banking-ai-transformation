package com.ibm.banking.ai.controller;

import com.ibm.banking.ai.model.DocumentProcessingResult;
import com.ibm.banking.ai.model.DocumentUploadRequest;
import com.ibm.banking.ai.service.DocumentProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentProcessingController {

    @Autowired
    private DocumentProcessingService documentProcessingService;

    @PostMapping("/process")
    public ResponseEntity<DocumentProcessingResult> processDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam("documentType") String documentType) {

        try {
            DocumentUploadRequest request = DocumentUploadRequest.builder()
                    .documentId(java.util.UUID.randomUUID().toString())
                    .documentData(file.getBytes())
                    .documentType(com.ibm.banking.ai.enums.DocumentType.valueOf(documentType))
                    .timestamp(System.currentTimeMillis())
                    .build();

            DocumentProcessingResult result = documentProcessingService.processFinancialDocument(request);
            return ResponseEntity.ok(result);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}