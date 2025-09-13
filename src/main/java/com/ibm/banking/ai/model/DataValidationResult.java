package com.ibm.banking.ai.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class DataValidationResult {
    private boolean isValid;
    private List<DataQualityIssue> issues;
}