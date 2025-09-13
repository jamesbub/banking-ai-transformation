package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Builder
public class ValidationResult {
    private boolean isValid;
    private Map<String, Boolean> fieldValidations;
    private List<String> errors;
    private double validationScore;

    public static class ValidationResultBuilder {
        private Map<String, Boolean> fieldValidations = new java.util.HashMap<>();

        public ValidationResultBuilder addCheck(String field, boolean isValid) {
            this.fieldValidations.put(field, isValid);
            return this;
        }
    }
}