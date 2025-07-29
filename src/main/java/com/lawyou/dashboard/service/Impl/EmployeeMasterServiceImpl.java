package com.lawyou.dashboard.service.Impl;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
import com.lawyou.dashboard.model.DTO.Response.EmployeeNameAddResponse;
import com.lawyou.dashboard.repository.EmployeeMasterRepository;
import com.lawyou.dashboard.service.EmployeeMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeMasterServiceImpl implements EmployeeMasterService {

    @Autowired
    private EmployeeMasterRepository employeeMasterRepository;

    @Override
    public EmployeeNameAddResponse addEmployee(EmployeeMasterDao employee) {
        try {
            EmployeeMasterDao savedEmployee = employeeMasterRepository.save(employee);
            return new EmployeeNameAddResponse("Employee added successfully", savedEmployee);
        } catch (Exception e) {
            return new EmployeeNameAddResponse("Failed to add employee: " + e.getMessage(), null);
        }
    }

    @Override
    public Optional<EmployeeMasterDao> getEmployeeById(Integer id) {
        return employeeMasterRepository.findById(id);
    }

    @Override
    public List<EmployeeMasterDao> getAllEmployees() {
        return employeeMasterRepository.findAll();
    }

    @Override
    public EmployeeMasterDao updateEmployee(EmployeeMasterDao employee) {
        if (employee.getId() == null || !employeeMasterRepository.existsById(employee.getId())) {
            throw new IllegalArgumentException("Employee not found with id: " + employee.getId());
        }
        return employeeMasterRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Integer id) {
        if (!employeeMasterRepository.existsById(id)) {
            throw new IllegalArgumentException("Employee not found with id: " + id);
        }
        employeeMasterRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return employeeMasterRepository.existsById(id);
    }

    @Override
    public long getEmployeeCount() {
        return employeeMasterRepository.count();
    }
} 