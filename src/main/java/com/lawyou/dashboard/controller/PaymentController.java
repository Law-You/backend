package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.PaymentRequest;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.model.entity.Payment;
import com.lawyou.dashboard.model.enums.PaymentStatus;
import com.lawyou.dashboard.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<BaseResponse<Payment>> processPayment(
            @RequestBody PaymentRequest request) {
        try {
            Payment payment = paymentService.processPayment(request);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Payment processed successfully", payment));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<BaseResponse<Payment>> getPaymentByBooking(
            @PathVariable Long bookingId) {
        try {
            Payment payment = paymentService.getPaymentByBooking(bookingId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Payment retrieved successfully", payment));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new BaseResponse<>("ERROR", 404, e.getMessage(), null));
        }
    }

    @GetMapping("/transaction/{transactionId}")
    public ResponseEntity<BaseResponse<Payment>> getPaymentByTransactionId(
            @PathVariable String transactionId) {
        try {
            Payment payment = paymentService.getPaymentByTransactionId(transactionId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Payment retrieved successfully", payment));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new BaseResponse<>("ERROR", 404, e.getMessage(), null));
        }
    }

    @PutMapping("/{paymentId}/status")
    public ResponseEntity<BaseResponse<Payment>> updatePaymentStatus(
            @PathVariable Long paymentId,
            @RequestParam PaymentStatus status) {
        try {
            Payment payment = paymentService.updatePaymentStatus(paymentId, status);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Payment status updated successfully", payment));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }
}

