package com.lawyou.dashboard.repository.Impl;

import com.lawyou.dashboard.model.DAO.EmployeeMasterDao;
import com.lawyou.dashboard.repository.EmployeeMasterRepository;
import com.lawyou.dashboard.repository.EmployeeMasterJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeMasterRepositoryImpl implements EmployeeMasterRepository {

    @Autowired
    private EmployeeMasterJpaRepository jpaRepository;

    @Override
    public EmployeeMasterDao save(EmployeeMasterDao employee) {
        return jpaRepository.save(employee);
    }

    @Override
    public Optional<EmployeeMasterDao> findById(Integer id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<EmployeeMasterDao> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteById(Integer id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }
} 