package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
import java.util.List;
import java.util.Optional;

public interface EmployeeMasterRepository {
    EmployeeMasterDao save(EmployeeMasterDao employee);
    boolean existsByEmail(String email);
    boolean existsByMobileNumber(String mobileNumber);
}