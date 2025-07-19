package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.DashboardData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DashboardDataRepository extends JpaRepository<DashboardData, Long> {
    
    List<DashboardData> findByTitleContainingIgnoreCase(String title);
    
    List<DashboardData> findAllByOrderByCreatedAtDesc();
} 