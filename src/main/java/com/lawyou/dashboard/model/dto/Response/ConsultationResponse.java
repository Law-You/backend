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
public class ConsultationResponse {
    private Long id;
    private Long clientId;
    private String clientName;
    private String clientEmail;
    private String clientPhone;
    private Long lawyerId;
    private String lawyerName;
    private String lawyerEmail;
    private String lawyerPhone;
    private String lawyerSpecialization;
    private String consultationType;
    private Double amount;
    private Double serviceFee;
    private Double lawyerAmount;
    private BookingStatus status;
    private LocalDateTime scheduledDate;
    private Integer durationMinutes;
    private String meetingLocation;
    private String meetingLink;
    private String clientNotes;
    private String lawyerNotes;
    private Boolean clientContactReleased;
    private Boolean lawyerContactReleased;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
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

