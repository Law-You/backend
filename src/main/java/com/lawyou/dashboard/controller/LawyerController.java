package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.CreateLawyerRequest;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.model.dto.Response.LawyerProfileResponse;
import com.lawyou.dashboard.service.LawyerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lawyers")
@CrossOrigin(origins = "*")
public class LawyerController {

    @Autowired
    private LawyerService lawyerService;

    /**
     * Get all available lawyers
     * GET /api/lawyers
     */
    @GetMapping
    public ResponseEntity<BaseResponse<List<LawyerProfileResponse>>> getAllLawyers() {
        try {
            List<LawyerProfileResponse> lawyers = lawyerService.getAllLawyers();
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Lawyers retrieved successfully", lawyers));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Get verified lawyers only
     * GET /api/lawyers/verified
     */
    @GetMapping("/verified")
    public ResponseEntity<BaseResponse<List<LawyerProfileResponse>>> getVerifiedLawyers() {
        try {
            List<LawyerProfileResponse> lawyers = lawyerService.getVerifiedLawyers();
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Verified lawyers retrieved successfully", lawyers));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Get lawyer by ID
     * GET /api/lawyers/{lawyerId}
     */
    @GetMapping("/{lawyerId}")
    public ResponseEntity<BaseResponse<LawyerProfileResponse>> getLawyerById(
            @PathVariable Long lawyerId) {
        try {
            LawyerProfileResponse lawyer = lawyerService.getLawyerById(lawyerId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Lawyer retrieved successfully", lawyer));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new BaseResponse<>("ERROR", 404, e.getMessage(), null));
        }
    }

    /**
     * Search lawyers with filters
     * GET /api/lawyers/search?city=...&state=...&specialization=...&isVerified=...
     */
    @GetMapping("/search")
    public ResponseEntity<BaseResponse<List<LawyerProfileResponse>>> searchLawyers(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String specialization,
            @RequestParam(required = false) Boolean isVerified) {
        try {
            List<LawyerProfileResponse> lawyers = lawyerService.searchLawyers(
                    city, state, specialization, isVerified);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Lawyers search completed successfully", lawyers));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Get lawyers by city
     * GET /api/lawyers/city/{city}
     */
    @GetMapping("/city/{city}")
    public ResponseEntity<BaseResponse<List<LawyerProfileResponse>>> getLawyersByCity(
            @PathVariable String city) {
        try {
            List<LawyerProfileResponse> lawyers = lawyerService.getLawyersByCity(city);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Lawyers retrieved successfully for city: " + city, lawyers));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Get lawyers by specialization
     * GET /api/lawyers/specialization/{specialization}
     */
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<BaseResponse<List<LawyerProfileResponse>>> getLawyersBySpecialization(
            @PathVariable String specialization) {
        try {
            List<LawyerProfileResponse> lawyers = lawyerService.getLawyersBySpecialization(specialization);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Lawyers retrieved successfully for specialization: " + specialization, lawyers));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Create a new lawyer
     * POST /api/lawyers
     */
    @PostMapping
    public ResponseEntity<BaseResponse<LawyerProfileResponse>> createLawyer(
            @RequestBody CreateLawyerRequest request) {
        try {
            LawyerProfileResponse lawyer = lawyerService.createLawyer(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(
                    "SUCCESS", 201, "Lawyer created successfully", lawyer));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Add dummy lawyers for testing
     * POST /api/lawyers/dummy-data
     */
    @PostMapping("/dummy-data")
    public ResponseEntity<BaseResponse<List<LawyerProfileResponse>>> addDummyLawyers() {
        try {
            List<LawyerProfileResponse> lawyers = lawyerService.addDummyLawyers();
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Dummy lawyers added successfully. Total added: " + lawyers.size(), lawyers));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }
}

