package com.lawyou.dashboard.model.entity;

import com.lawyou.dashboard.model.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "consultations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private User client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lawyer_id", nullable = false)
    private User lawyer;

    @Column(nullable = false)
    private String consultationType; // VIDEO_CALL, PHONE_CALL, IN_PERSON, CHAT

    @Column(nullable = false)
    private Double amount;

    @Column(name = "service_fee")
    private Double serviceFee;

    @Column(name = "lawyer_amount")
    private Double lawyerAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    @Column(name = "scheduled_date")
    private LocalDateTime scheduledDate;

    @Column(name = "duration_minutes")
    private Integer durationMinutes; // Duration of consultation in minutes

    @Column(name = "meeting_location")
    private String meetingLocation;

    @Column(name = "meeting_link")
    private String meetingLink; // For video/phone calls

    @Column(columnDefinition = "TEXT")
    private String clientNotes; // Notes from client about what they need help with

    @Column(columnDefinition = "TEXT")
    private String lawyerNotes; // Notes from lawyer after consultation

    @Column(name = "client_contact_released")
    private Boolean clientContactReleased = false;

    @Column(name = "lawyer_contact_released")
    private Boolean lawyerContactReleased = false;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

