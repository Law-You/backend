package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.DashboardData;
import com.lawyou.dashboard.repository.DashboardDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DashboardService {

    @Autowired
    private DashboardDataRepository dashboardDataRepository;

    public List<DashboardData> getAllDashboardData() {
        return dashboardDataRepository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<DashboardData> getDashboardDataById(Long id) {
        return dashboardDataRepository.findById(id);
    }

    public DashboardData createDashboardData(DashboardData dashboardData) {
        return dashboardDataRepository.save(dashboardData);
    }

    public Optional<DashboardData> updateDashboardData(Long id, DashboardData dashboardData) {
        return dashboardDataRepository.findById(id)
                .map(existingData -> {
                    existingData.setTitle(dashboardData.getTitle());
                    existingData.setDescription(dashboardData.getDescription());
                    return dashboardDataRepository.save(existingData);
                });
    }

    public boolean deleteDashboardData(Long id) {
        if (dashboardDataRepository.existsById(id)) {
            dashboardDataRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<DashboardData> searchDashboardDataByTitle(String title) {
        return dashboardDataRepository.findByTitleContainingIgnoreCase(title);
    }
} 