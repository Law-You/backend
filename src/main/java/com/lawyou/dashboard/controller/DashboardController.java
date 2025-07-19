package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.DashboardData;
import com.lawyou.dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/health")
    public String health() {
        return "Dashboard API is running!";
    }

    @GetMapping("/status")
    public String getStatus() {
        return "Dashboard service is operational";
    }

    @GetMapping("/data")
    public ResponseEntity<List<DashboardData>> getAllData() {
        List<DashboardData> data = dashboardService.getAllDashboardData();
        return ResponseEntity.ok(data);
    }

    @GetMapping("/data/{id}")
    public ResponseEntity<DashboardData> getDataById(@PathVariable Long id) {
        Optional<DashboardData> data = dashboardService.getDashboardDataById(id);
        return data.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/data")
    public ResponseEntity<DashboardData> createData(@RequestBody DashboardData dashboardData) {
        DashboardData created = dashboardService.createDashboardData(dashboardData);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/data/{id}")
    public ResponseEntity<DashboardData> updateData(@PathVariable Long id, @RequestBody DashboardData dashboardData) {
        Optional<DashboardData> updated = dashboardService.updateDashboardData(id, dashboardData);
        return updated.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/data/{id}")
    public ResponseEntity<Void> deleteData(@PathVariable Long id) {
        boolean deleted = dashboardService.deleteDashboardData(id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/data/search")
    public ResponseEntity<List<DashboardData>> searchData(@RequestParam String title) {
        List<DashboardData> results = dashboardService.searchDashboardDataByTitle(title);
        return ResponseEntity.ok(results);
    }
} 