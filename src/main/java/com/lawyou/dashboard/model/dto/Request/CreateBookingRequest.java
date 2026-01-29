package com.lawyou.dashboard.model.dto.Request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateBookingRequest {
    private Long lawyerId;
    private Double amount;
    private LocalDateTime scheduledDate;
    private String meetingLocation;
    private String notes;
}

