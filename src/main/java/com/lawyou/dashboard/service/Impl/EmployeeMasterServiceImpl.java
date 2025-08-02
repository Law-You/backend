package com.lawyou.dashboard.service.Impl;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
import com.lawyou.dashboard.model.DTO.Request.EmployeeAddRequest;
import com.lawyou.dashboard.model.DTO.Response.EmployeeNameAddResponse;
import com.lawyou.dashboard.repository.EmployeeMasterRepository;
import com.lawyou.dashboard.service.EmployeeMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class EmployeeMasterServiceImpl implements EmployeeMasterService {

    @Autowired
    private EmployeeMasterRepository employeeMasterRepository;

    @Override
    public EmployeeNameAddResponse addEmployee(EmployeeAddRequest request) {
        // Validate request
        if (request == null) {
            return new EmployeeNameAddResponse("Request cannot be null", null);
        }

        // Validate required fields
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            return new EmployeeNameAddResponse("Employee name is required", null);
        }

        if (request.getMobileNumber() == null || request.getMobileNumber().trim().isEmpty()) {
            return new EmployeeNameAddResponse("Mobile number is required", null);
        }

        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            return new EmployeeNameAddResponse("Email is required", null);
        }

        if (request.getRoleMasterId() == null) {
            return new EmployeeNameAddResponse("Role ID is required", null);
        }

        // Check if employee with same email or mobile already exists
        if (employeeMasterRepository.existsByEmail(request.getEmail())) {
            return new EmployeeNameAddResponse("Employee with this email already exists", null);
        }

        if (employeeMasterRepository.existsByMobileNumber(request.getMobileNumber())) {
            return new EmployeeNameAddResponse("Employee with this mobile number already exists", null);
        }

        try {
            EmployeeMasterDao employee = new EmployeeMasterDao();
            
            employee.setName(request.getName().trim());
            employee.setMobileNumber(request.getMobileNumber().trim());
            employee.setEmail(request.getEmail().trim().toLowerCase());
            
            if (request.getMobileCountryCode() != null) {
                employee.setMobileCountryCode("+" + request.getMobileCountryCode());
            }

            employee.setStatus(request.getStatus() != null ? (byte) request.getStatus().intValue() : (byte) 1);

            employee.setCreatedDatetime(LocalDateTime.now());
            employee.setUpdatedDatetime(LocalDateTime.now());

            employee.setRoleMasterId(request.getRoleMasterId());
            employee.setPassword(request.getPassword());
            EmployeeMasterDao savedEmployee = employeeMasterRepository.save(employee);
            
            return new EmployeeNameAddResponse("Employee added successfully", savedEmployee);
            
        } catch (Exception e) {
            return new EmployeeNameAddResponse("Error adding employee: " + e.getMessage(), null);
        }
    }
}