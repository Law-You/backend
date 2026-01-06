package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.CreateCaseRequest;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.model.dto.Response.CaseResponse;
import com.lawyou.dashboard.model.enums.CaseType;
import com.lawyou.dashboard.service.CaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cases")
@CrossOrigin(origins = "*")
public class CaseController {

    @Autowired
    private CaseService caseService;

    @PostMapping
    public ResponseEntity<BaseResponse<CaseResponse>> createCase(
            @RequestHeader("X-User-Id") Long clientId,
            @RequestBody CreateCaseRequest request) {
        try {
            CaseResponse legalCase = caseService.createCase(clientId, request);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Case created successfully", legalCase));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<CaseResponse>>> getAllOpenCases(
            @RequestParam(required = false) CaseType caseType,
            @RequestParam(required = false) String city) {
        try {
            List<CaseResponse> cases;
            if (caseType != null && city != null) {
                cases = caseService.getCasesByTypeAndLocation(caseType, city);
            } else if (caseType != null) {
                cases = caseService.getCasesByType(caseType);
            } else if (city != null) {
                cases = caseService.getCasesByLocation(city);
            } else {
                cases = caseService.getAllOpenCases();
            }
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Cases retrieved successfully", cases));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @GetMapping("/{caseId}")
    public ResponseEntity<BaseResponse<CaseResponse>> getCaseById(
            @PathVariable Long caseId) {
        try {
            CaseResponse legalCase = caseService.getCaseById(caseId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Case retrieved successfully", legalCase));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new BaseResponse<>("ERROR", 404, e.getMessage(), null));
        }
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<BaseResponse<List<CaseResponse>>> getCasesByClient(
            @PathVariable Long clientId) {
        try {
            List<CaseResponse> cases = caseService.getCasesByClient(clientId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Cases retrieved successfully", cases));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }
}

