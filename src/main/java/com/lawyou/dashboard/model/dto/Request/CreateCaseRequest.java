package com.lawyou.dashboard.model.dto.Request;

import com.lawyou.dashboard.model.enums.CaseType;
import lombok.Data;

@Data
public class CreateCaseRequest {
    private String title;
    private String description;
    private CaseType caseType;
    private String city;
    private String state;
    private String country;
    private Double minBudget;
    private Double maxBudget;
    private Boolean isAnonymous;
}

