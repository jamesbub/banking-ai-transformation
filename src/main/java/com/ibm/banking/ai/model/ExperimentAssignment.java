package com.ibm.banking.ai.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ExperimentAssignment {
    private String variant;
    private String experimentId;
}