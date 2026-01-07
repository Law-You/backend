package com.lawyou.dashboard.model.dto.Request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateConsultationRequest {
    private Long lawyerId;
    private String consultationType; // VIDEO_CALL, PHONE_CALL, IN_PERSON, CHAT
    private Double amount;
    private LocalDateTime scheduledDate;
    private Integer durationMinutes;
    private String meetingLocation; // For in-person meetings
    private String clientNotes; // What the client needs help with
}

