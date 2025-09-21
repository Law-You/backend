package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.dao.UserRolesDao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RolesRepository extends JpaRepository<UserRolesDao, Long> {
    List<UserRolesDao> findAllByIdInAndApplicationSource(List<Long> roleIds, String applicationSource);
}
