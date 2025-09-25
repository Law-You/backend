package com.lawyou.dashboard.repository.Impl;

import com.lawyou.dashboard.model.dao.UserRolesDao;
import com.lawyou.dashboard.repository.RolesRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class RolesRepositoryImpl implements RolesRepository {

    @PersistenceContext
    private EntityManager entityManager;


    @Override
    public List<String> getRolesByRoleIdsAndService(List<Long> roleIds, String service) {
        return Collections.emptyList();
    }

    @Override
    public List<Long> nonExistingRolesByService(List<Long> roleList, String service) {
        return Collections.emptyList();
    }

    @Override
    public List<UserRolesDao> findAllByIdsAndService(List<Long> roleIds, String service) {
        return Collections.emptyList();
    }
}
