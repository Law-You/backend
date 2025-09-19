package com.lawyou.dashboard.model.dto.Response;

import com.lawyou.dashboard.model.dao.EmployeeMasterDao;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeNameAddResponse {
    private String response;
    private EmployeeMasterDao addedDetails;
} 