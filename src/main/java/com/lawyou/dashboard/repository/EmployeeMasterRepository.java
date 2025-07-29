package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
import java.util.List;
import java.util.Optional;

public interface EmployeeMasterRepository {
    EmployeeMasterDao save(EmployeeMasterDao employee);
    Optional<EmployeeMasterDao> findById(Integer id);
    List<EmployeeMasterDao> findAll();
    void deleteById(Integer id);
    boolean existsById(Integer id);
    long count();
} 