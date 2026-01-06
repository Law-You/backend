package com.lawyou.dashboard.model.dto.Response;

import com.lawyou.dashboard.model.enums.BidStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BidResponse {
    private Long id;
    private Long caseId;
    private String caseTitle;
    private Long lawyerId;
    private String lawyerName;
    private String lawyerEmail;
    private Double amount;
    private String proposal;
    private String estimatedDuration;
    private BidStatus status;
    private LocalDateTime createdAt;
}

