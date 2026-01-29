package com.lawyou.dashboard.model.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeNameAddResponse {
    private String response;
    private Object addedDetails; // Changed to Object for flexibility
} 