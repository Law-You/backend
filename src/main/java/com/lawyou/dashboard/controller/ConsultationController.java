package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.CreateConsultationRequest;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.model.dto.Response.ConsultationResponse;
import com.lawyou.dashboard.service.ConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultations")
@CrossOrigin(origins = "*")
public class ConsultationController {

    @Autowired
    private ConsultationService consultationService;

    /**
     * Book a consultation with a lawyer
     * POST /api/consultations
     */
    @PostMapping
    public ResponseEntity<BaseResponse<ConsultationResponse>> createConsultation(
            @RequestHeader("X-User-Id") Long clientId,
            @RequestBody CreateConsultationRequest request) {
        try {
            ConsultationResponse consultation = consultationService.createConsultation(clientId, request);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Consultation booked successfully", consultation));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Get consultation by ID
     * GET /api/consultations/{consultationId}
     */
    @GetMapping("/{consultationId}")
    public ResponseEntity<BaseResponse<ConsultationResponse>> getConsultationById(
            @PathVariable Long consultationId) {
        try {
            ConsultationResponse consultation = consultationService.getConsultationById(consultationId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Consultation retrieved successfully", consultation));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new BaseResponse<>("ERROR", 404, e.getMessage(), null));
        }
    }

    /**
     * Get consultations by client
     * GET /api/consultations/client/{clientId}
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<BaseResponse<List<ConsultationResponse>>> getConsultationsByClient(
            @PathVariable Long clientId) {
        try {
            List<ConsultationResponse> consultations = consultationService.getConsultationsByClient(clientId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Consultations retrieved successfully", consultations));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Get consultations by lawyer
     * GET /api/consultations/lawyer/{lawyerId}
     */
    @GetMapping("/lawyer/{lawyerId}")
    public ResponseEntity<BaseResponse<List<ConsultationResponse>>> getConsultationsByLawyer(
            @PathVariable Long lawyerId) {
        try {
            List<ConsultationResponse> consultations = consultationService.getConsultationsByLawyer(lawyerId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Consultations retrieved successfully", consultations));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Accept consultation
     * PUT /api/consultations/{consultationId}/accept
     */
    @PutMapping("/{consultationId}/accept")
    public ResponseEntity<BaseResponse<ConsultationResponse>> acceptConsultation(
            @PathVariable Long consultationId) {
        try {
            ConsultationResponse consultation = consultationService.acceptConsultation(consultationId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Consultation accepted successfully", consultation));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Complete consultation
     * PUT /api/consultations/{consultationId}/complete
     */
    @PutMapping("/{consultationId}/complete")
    public ResponseEntity<BaseResponse<ConsultationResponse>> completeConsultation(
            @PathVariable Long consultationId,
            @RequestParam(required = false) String lawyerNotes) {
        try {
            ConsultationResponse consultation = consultationService.completeConsultation(consultationId, lawyerNotes);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Consultation completed successfully", consultation));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Cancel consultation
     * PUT /api/consultations/{consultationId}/cancel
     */
    @PutMapping("/{consultationId}/cancel")
    public ResponseEntity<BaseResponse<ConsultationResponse>> cancelConsultation(
            @PathVariable Long consultationId) {
        try {
            ConsultationResponse consultation = consultationService.cancelConsultation(consultationId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Consultation cancelled successfully", consultation));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Release contacts
     * PUT /api/consultations/{consultationId}/release-contacts
     */
    @PutMapping("/{consultationId}/release-contacts")
    public ResponseEntity<BaseResponse<ConsultationResponse>> releaseContacts(
            @PathVariable Long consultationId,
            @RequestHeader("X-User-Role") String userRole) {
        try {
            ConsultationResponse consultation = consultationService.releaseContacts(consultationId, userRole);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Contacts released successfully", consultation));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    /**
     * Update meeting link
     * PUT /api/consultations/{consultationId}/meeting-link
     */
    @PutMapping("/{consultationId}/meeting-link")
    public ResponseEntity<BaseResponse<ConsultationResponse>> updateMeetingLink(
            @PathVariable Long consultationId,
            @RequestParam String meetingLink) {
        try {
            ConsultationResponse consultation = consultationService.updateMeetingLink(consultationId, meetingLink);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Meeting link updated successfully", consultation));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }
}

