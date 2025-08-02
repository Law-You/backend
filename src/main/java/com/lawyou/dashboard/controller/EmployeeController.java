package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.DTO.Request.EmployeeAddRequest;
import com.lawyou.dashboard.model.DTO.Response.BaseResponse;
import com.lawyou.dashboard.model.DTO.Response.EmployeeNameAddResponse;
import com.lawyou.dashboard.service.EmployeeMasterService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
@CrossOrigin(origins = "*")
public class EmployeeController {

    @Autowired
    private EmployeeMasterService employeeMasterService;

    @PostMapping("/add")
    public BaseResponse<EmployeeNameAddResponse> addEmployee(
            HttpServletRequest request, 
            @RequestBody EmployeeAddRequest employeeAddRequest) {
        
        EmployeeNameAddResponse response = employeeMasterService.addEmployee(employeeAddRequest);
        return new BaseResponse<>("SUCCESS", 200, "SUCCESS", response);
    }
} 