package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dto.Request.CreateBidRequest;
import com.lawyou.dashboard.model.dto.Response.BaseResponse;
import com.lawyou.dashboard.model.dto.Response.BidResponse;
import com.lawyou.dashboard.service.BidService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bids")
@CrossOrigin(origins = "*")
public class BidController {

    @Autowired
    private BidService bidService;

    @PostMapping
    public ResponseEntity<BaseResponse<BidResponse>> createBid(
            @RequestHeader("X-User-Id") Long lawyerId,
            @RequestBody CreateBidRequest request) {
        try {
            BidResponse bid = bidService.createBid(lawyerId, request);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Bid created successfully", bid));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @GetMapping("/case/{caseId}")
    public ResponseEntity<BaseResponse<List<BidResponse>>> getBidsByCase(
            @PathVariable Long caseId) {
        try {
            List<BidResponse> bids = bidService.getBidsByCase(caseId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Bids retrieved successfully", bids));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @GetMapping("/lawyer/{lawyerId}")
    public ResponseEntity<BaseResponse<List<BidResponse>>> getBidsByLawyer(
            @PathVariable Long lawyerId) {
        try {
            List<BidResponse> bids = bidService.getBidsByLawyer(lawyerId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Bids retrieved successfully", bids));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }

    @GetMapping("/{bidId}")
    public ResponseEntity<BaseResponse<BidResponse>> getBidById(
            @PathVariable Long bidId) {
        try {
            BidResponse bid = bidService.getBidById(bidId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Bid retrieved successfully", bid));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new BaseResponse<>("ERROR", 404, e.getMessage(), null));
        }
    }

    @PutMapping("/{bidId}/withdraw")
    public ResponseEntity<BaseResponse<String>> withdrawBid(
            @PathVariable Long bidId,
            @RequestHeader("X-User-Id") Long lawyerId) {
        try {
            bidService.withdrawBid(bidId, lawyerId);
            return ResponseEntity.ok(new BaseResponse<>(
                    "SUCCESS", 200, "Bid withdrawn successfully", "Bid has been withdrawn"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>("ERROR", 400, e.getMessage(), null));
        }
    }
}

