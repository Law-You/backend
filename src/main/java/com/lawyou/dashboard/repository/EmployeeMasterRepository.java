package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.dao.EmployeeMasterDao;

public interface EmployeeMasterRepository {
    EmployeeMasterDao save(EmployeeMasterDao employee);
    boolean existsByEmail(String email);
    boolean existsByMobileNumber(String mobileNumber);
}