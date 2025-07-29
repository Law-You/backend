package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
import com.lawyou.dashboard.model.DTO.Response.EmployeeNameAddResponse;

import java.util.List;
import java.util.Optional;

public interface EmployeeMasterService {
    EmployeeNameAddResponse addEmployee(EmployeeMasterDao employee);
    Optional<EmployeeMasterDao> getEmployeeById(Integer id);
    List<EmployeeMasterDao> getAllEmployees();
    EmployeeMasterDao updateEmployee(EmployeeMasterDao employee);
    void deleteEmployee(Integer id);
    boolean existsById(Integer id);
    long getEmployeeCount();
} 