package com.lawyou.dashboard.model.dto.Response;

import com.lawyou.dashboard.model.enums.CaseType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CaseResponse {
    private Long id;
    private Long clientId;
    private String clientName;
    private String title;
    private String description;
    private CaseType caseType;
    private String city;
    private String state;
    private String country;
    private Double minBudget;
    private Double maxBudget;
    private Boolean isOpen;
    private Boolean isAnonymous;
    private Integer bidCount;
    private LocalDateTime createdAt;
}

