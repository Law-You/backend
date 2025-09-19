package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.EmployeeAddRequest;
import com.lawyou.dashboard.model.dto.Response.EmployeeNameAddResponse;

public interface EmployeeMasterService {
    EmployeeNameAddResponse addEmployee(EmployeeAddRequest request);

} 