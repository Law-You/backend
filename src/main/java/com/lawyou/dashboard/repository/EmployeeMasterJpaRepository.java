package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeMasterJpaRepository extends JpaRepository<EmployeeMasterDao, Integer> {
    // Spring Data JPA will provide all basic CRUD operations
} 