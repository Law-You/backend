package com.lawyou.dashboard.service.Impl;

import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.UserRole;
import com.lawyou.dashboard.model.dto.Request.EmployeeAddRequest;
import com.lawyou.dashboard.model.dto.Response.EmployeeNameAddResponse;
import com.lawyou.dashboard.repository.LawyouUserRepository;
import com.lawyou.dashboard.service.EmployeeMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class EmployeeMasterServiceImpl implements EmployeeMasterService {

    @Autowired
    private LawyouUserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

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

        // Check if employee with same email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            return new EmployeeNameAddResponse("Employee with this email already exists", null);
        }

        try {
            User employee = new User();
            
            // Split name into first and last name
            String[] nameParts = request.getName().trim().split(" ", 2);
            employee.setFirstName(nameParts[0]);
            employee.setLastName(nameParts.length > 1 ? nameParts[1] : "");
            
            employee.setPhoneNumber(request.getMobileNumber().trim());
            employee.setEmail(request.getEmail().trim().toLowerCase());
            employee.setPassword(passwordEncoder.encode(request.getPassword()));
            employee.setRole(UserRole.EMPLOYEE);
            
            // Employee specific
            employee.setEmployeeId("EMP" + System.currentTimeMillis());
            
            // Set status
            employee.setIsActive(request.getStatus() != null && request.getStatus() == 1);
            
            User savedEmployee = userRepository.save(employee);
            
            // Return simple response (no longer using EmployeeMasterDao)
            return new EmployeeNameAddResponse(
                "Employee added successfully. ID: " + savedEmployee.getId() + 
                ", Email: " + savedEmployee.getEmail() + 
                ", Role: " + savedEmployee.getRole(),
                null
            );
            
        } catch (Exception e) {
            return new EmployeeNameAddResponse("Error adding employee: " + e.getMessage(), null);
        }
    }
}