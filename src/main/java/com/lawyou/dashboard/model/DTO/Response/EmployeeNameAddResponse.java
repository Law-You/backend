package com.lawyou.dashboard.model.DTO.Response;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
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