package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PrototypeRequest {
    private int weekNumber;
    private List<Feature> backlog;
    private String requirements;
}