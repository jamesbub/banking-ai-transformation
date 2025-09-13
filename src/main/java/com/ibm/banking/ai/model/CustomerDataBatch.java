package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CustomerDataBatch {
    private String batchId;
    private List<CustomerRecord> records;
    private java.time.LocalDateTime processedAt;
}