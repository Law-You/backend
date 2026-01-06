package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LawyouUserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByEmail(String email);
    
    List<User> findByRole(UserRole role);
    
    List<User> findByRoleAndCityAndIsActiveTrue(UserRole role, String city);
    
    List<User> findByRoleAndIsVerifiedTrueAndIsActiveTrue(UserRole role);
    
    boolean existsByEmail(String email);
}


