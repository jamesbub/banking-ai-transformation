package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class EthicsBoardMember {
    private String name;
    private String role;
    private List<String> expertise;
    private boolean votingRights;
}