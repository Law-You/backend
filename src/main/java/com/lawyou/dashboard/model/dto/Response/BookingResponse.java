package com.lawyou.dashboard.model.dto.Response;

import com.lawyou.dashboard.model.enums.BookingStatus;
import com.lawyou.dashboard.model.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
    private Long id;
    private Long clientId;
    private String clientName;
    private Long lawyerId;
    private String lawyerName;
    private String lawyerEmail;
    private String lawyerPhone;
    private String lawyerSpecialization;
    private Double amount;
    private Double serviceFee;
    private Double lawyerAmount;
    private BookingStatus status;
    private LocalDateTime scheduledDate;
    private String meetingLocation;
    private Boolean clientContactReleased;
    private Boolean lawyerContactReleased;
    private LocalDateTime createdAt;
    private PaymentInfo paymentInfo;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PaymentInfo {
        private Long paymentId;
        private PaymentStatus status;
        private String transactionId;
        private LocalDateTime paidAt;
    }
}

