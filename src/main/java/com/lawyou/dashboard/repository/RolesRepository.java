package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.dao.UserRolesDao;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RolesRepository {
    List<String> getRolesByRoleIdsAndService(List<Long> roleIds, String service);
    List<Long> nonExistingRolesByService(List<Long> roleList, String service);
    List<UserRolesDao> findAllByIdsAndService(List<Long> roleIds, String service);
}
