package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
import com.lawyou.dashboard.model.DTO.Response.EmployeeNameAddResponse;
import com.lawyou.dashboard.service.EmployeeMasterService;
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
    public ResponseEntity<EmployeeNameAddResponse> addEmployee(@RequestBody EmployeeMasterDao employee) {
        EmployeeNameAddResponse response = employeeMasterService.addEmployee(employee);
        return ResponseEntity.ok(response);
    }
} 