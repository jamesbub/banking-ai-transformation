package com.ibm.banking.ai.model;

import com.ibm.banking.ai.enums.DocumentType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DocumentUploadRequest {
    private String documentId;
    private byte[] documentData;
    private DocumentType documentType;
    private long timestamp;
}