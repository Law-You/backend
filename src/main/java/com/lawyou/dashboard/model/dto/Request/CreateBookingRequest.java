package com.lawyou.dashboard.model.dto.Request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateBookingRequest {
    private Long caseId;
    private Long bidId;
    private LocalDateTime scheduledDate;
    private String meetingLocation;
}

