package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.CreateBookingRequest;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.model.dto.Response.BookingResponse;
import com.lawyou.dashboard.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<BaseResponse<BookingResponse>> createBooking(
            @RequestHeader("X-User-Id") Long clientId,
            @RequestBody CreateBookingRequest request) {
        try {
            BookingResponse booking = bookingService.createBooking(clientId, request);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Booking created successfully", booking));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BaseResponse<BookingResponse>> getBookingById(
            @PathVariable Long bookingId) {
        try {
            BookingResponse booking = bookingService.getBookingById(bookingId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Booking retrieved successfully", booking));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new BaseResponse<>("ERROR", 404, e.getMessage(), null));
        }
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<BaseResponse<List<BookingResponse>>> getBookingsByClient(
            @PathVariable Long clientId) {
        try {
            List<BookingResponse> bookings = bookingService.getBookingsByClient(clientId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Bookings retrieved successfully", bookings));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @GetMapping("/lawyer/{lawyerId}")
    public ResponseEntity<BaseResponse<List<BookingResponse>>> getBookingsByLawyer(
            @PathVariable Long lawyerId) {
        try {
            List<BookingResponse> bookings = bookingService.getBookingsByLawyer(lawyerId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Bookings retrieved successfully", bookings));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @PutMapping("/{bookingId}/accept")
    public ResponseEntity<BaseResponse<BookingResponse>> acceptBooking(
            @PathVariable Long bookingId) {
        try {
            BookingResponse booking = bookingService.acceptBooking(bookingId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Booking accepted successfully", booking));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @PutMapping("/{bookingId}/complete")
    public ResponseEntity<BaseResponse<BookingResponse>> completeBooking(
            @PathVariable Long bookingId) {
        try {
            BookingResponse booking = bookingService.completeBooking(bookingId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Booking completed successfully", booking));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<BaseResponse<BookingResponse>> cancelBooking(
            @PathVariable Long bookingId) {
        try {
            BookingResponse booking = bookingService.cancelBooking(bookingId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Booking cancelled successfully", booking));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @PutMapping("/{bookingId}/release-contacts")
    public ResponseEntity<BaseResponse<BookingResponse>> releaseContacts(
            @PathVariable Long bookingId,
            @RequestHeader("X-User-Role") String userRole) {
        try {
            BookingResponse booking = bookingService.releaseContacts(bookingId, userRole);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Contacts released successfully", booking));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }
}

