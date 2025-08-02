package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
import com.lawyou.dashboard.model.DTO.Request.EmployeeAddRequest;
import com.lawyou.dashboard.model.DTO.Response.EmployeeNameAddResponse;

import java.util.List;
import java.util.Optional;

public interface EmployeeMasterService {
    EmployeeNameAddResponse addEmployee(EmployeeAddRequest request);

} 