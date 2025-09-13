package com.ibm.banking.ai.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class AIEthicsBoard {
    private Object chairperson;
    private List<EthicsBoardMember> members;
    private Object meetingSchedule;
    private DecisionMakingProcess decisionMakingProcess;
    private Object escalationProcedures;
}