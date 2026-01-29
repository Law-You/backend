package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LawyouUserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByEmail(String email);
    
    List<User> findByRole(UserRole role);
    
    List<User> findByRoleAndCityAndIsActiveTrue(UserRole role, String city);
    
    List<User> findByRoleAndIsVerifiedTrueAndIsActiveTrue(UserRole role);
    
    List<User> findByRoleAndIsActiveTrue(UserRole role);
    
    List<User> findByRoleAndCityAndStateAndIsActiveTrue(UserRole role, String city, String state);
    
    List<User> findByRoleAndSpecializationContainingIgnoreCaseAndIsActiveTrue(UserRole role, String specialization);
    
    @Query("SELECT u FROM User u WHERE u.role = :role AND u.isActive = true " +
           "AND (:city IS NULL OR u.city = :city) " +
           "AND (:state IS NULL OR u.state = :state) " +
           "AND (:specialization IS NULL OR LOWER(u.specialization) LIKE LOWER(CONCAT('%', :specialization, '%'))) " +
           "AND (:isVerified IS NULL OR u.isVerified = :isVerified)")
    List<User> searchLawyers(@Param("role") UserRole role, 
                            @Param("city") String city, 
                            @Param("state") String state, 
                            @Param("specialization") String specialization,
                            @Param("isVerified") Boolean isVerified);
    
    boolean existsByEmail(String email);
}



