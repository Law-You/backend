package com.lawyou.dashboard.model.dto.Request;

import lombok.Data;

@Data
public class CreateBidRequest {
    private Long caseId;
    private Double amount;
    private String proposal;
    private String estimatedDuration;
}

