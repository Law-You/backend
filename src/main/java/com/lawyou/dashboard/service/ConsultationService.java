package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.CreateConsultationRequest;
import com.lawyou.dashboard.model.dto.Response.ConsultationResponse;
import com.lawyou.dashboard.model.entity.Consultation;
import com.lawyou.dashboard.model.entity.Payment;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.BookingStatus;
import com.lawyou.dashboard.model.enums.UserRole;
import com.lawyou.dashboard.repository.ConsultationRepository;
import com.lawyou.dashboard.repository.LawyouUserRepository;
import com.lawyou.dashboard.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ConsultationService {

    @Autowired
    private ConsultationRepository consultationRepository;

    @Autowired
    private LawyouUserRepository userRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    private static final Double COMMISSION_PERCENTAGE = 10.0; // 10% commission

    @Transactional
    public ConsultationResponse createConsultation(Long clientId, CreateConsultationRequest request) {
        // Validate client exists
        User client = userRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        if (client.getRole() != UserRole.CLIENT) {
            throw new RuntimeException("Only clients can book consultations");
        }

        // Validate lawyer exists
        User lawyer = userRepository.findById(request.getLawyerId())
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));

        if (lawyer.getRole() != UserRole.LAWYER) {
            throw new RuntimeException("Selected user is not a lawyer");
        }

        if (!lawyer.getIsActive()) {
            throw new RuntimeException("Lawyer is not active");
        }

        // Validate consultation type
        if (!isValidConsultationType(request.getConsultationType())) {
            throw new RuntimeException("Invalid consultation type. Must be VIDEO_CALL, PHONE_CALL, IN_PERSON, or CHAT");
        }

        // Calculate amounts
        Double amount = request.getAmount();
        Double serviceFee = (amount * COMMISSION_PERCENTAGE) / 100;
        Double lawyerAmount = amount - serviceFee;

        // Create consultation
        Consultation consultation = new Consultation();
        consultation.setClient(client);
        consultation.setLawyer(lawyer);
        consultation.setConsultationType(request.getConsultationType());
        consultation.setAmount(amount);
        consultation.setServiceFee(serviceFee);
        consultation.setLawyerAmount(lawyerAmount);
        consultation.setStatus(BookingStatus.PENDING);
        consultation.setScheduledDate(request.getScheduledDate());
        consultation.setDurationMinutes(request.getDurationMinutes());
        consultation.setMeetingLocation(request.getMeetingLocation());
        consultation.setClientNotes(request.getClientNotes());

        consultation = consultationRepository.save(consultation);

        return convertToResponse(consultation);
    }

    @Transactional
    public ConsultationResponse acceptConsultation(Long consultationId) {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));

        consultation.setStatus(BookingStatus.ACCEPTED);
        consultation = consultationRepository.save(consultation);

        return convertToResponse(consultation);
    }

    @Transactional
    public ConsultationResponse completeConsultation(Long consultationId, String lawyerNotes) {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));

        consultation.setStatus(BookingStatus.COMPLETED);
        consultation.setCompletedAt(LocalDateTime.now());
        if (lawyerNotes != null && !lawyerNotes.isEmpty()) {
            consultation.setLawyerNotes(lawyerNotes);
        }
        consultation = consultationRepository.save(consultation);

        return convertToResponse(consultation);
    }

    @Transactional
    public ConsultationResponse cancelConsultation(Long consultationId) {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));

        consultation.setStatus(BookingStatus.CANCELLED);
        consultation = consultationRepository.save(consultation);

        return convertToResponse(consultation);
    }

    @Transactional
    public ConsultationResponse releaseContacts(Long consultationId, String userRole) {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));

        if (userRole.equals("CLIENT")) {
            consultation.setClientContactReleased(true);
        } else if (userRole.equals("LAWYER")) {
            consultation.setLawyerContactReleased(true);
        }

        consultation = consultationRepository.save(consultation);
        return convertToResponse(consultation);
    }

    @Transactional
    public ConsultationResponse updateMeetingLink(Long consultationId, String meetingLink) {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));

        consultation.setMeetingLink(meetingLink);
        consultation = consultationRepository.save(consultation);

        return convertToResponse(consultation);
    }

    public List<ConsultationResponse> getConsultationsByClient(Long clientId) {
        User client = userRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        List<Consultation> consultations = consultationRepository.findByClient(client);
        return consultations.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<ConsultationResponse> getConsultationsByLawyer(Long lawyerId) {
        User lawyer = userRepository.findById(lawyerId)
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));

        List<Consultation> consultations = consultationRepository.findByLawyer(lawyer);
        return consultations.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public ConsultationResponse getConsultationById(Long consultationId) {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new RuntimeException("Consultation not found"));

        return convertToResponse(consultation);
    }

    private boolean isValidConsultationType(String type) {
        return type != null && (type.equals("VIDEO_CALL") || type.equals("PHONE_CALL") 
                || type.equals("IN_PERSON") || type.equals("CHAT"));
    }

    private ConsultationResponse convertToResponse(Consultation consultation) {
        ConsultationResponse.ConsultationResponseBuilder builder = ConsultationResponse.builder()
                .id(consultation.getId())
                .clientId(consultation.getClient().getId())
                .clientName(consultation.getClient().getFirstName() + " " + consultation.getClient().getLastName())
                .lawyerId(consultation.getLawyer().getId())
                .lawyerName(consultation.getLawyer().getFirstName() + " " + consultation.getLawyer().getLastName())
                .lawyerSpecialization(consultation.getLawyer().getSpecialization())
                .consultationType(consultation.getConsultationType())
                .amount(consultation.getAmount())
                .serviceFee(consultation.getServiceFee())
                .lawyerAmount(consultation.getLawyerAmount())
                .status(consultation.getStatus())
                .scheduledDate(consultation.getScheduledDate())
                .durationMinutes(consultation.getDurationMinutes())
                .meetingLocation(consultation.getMeetingLocation())
                .meetingLink(consultation.getMeetingLink())
                .clientNotes(consultation.getClientNotes())
                .lawyerNotes(consultation.getLawyerNotes())
                .clientContactReleased(consultation.getClientContactReleased())
                .lawyerContactReleased(consultation.getLawyerContactReleased())
                .createdAt(consultation.getCreatedAt())
                .completedAt(consultation.getCompletedAt());

        // Add contact details if released
        if (consultation.getClientContactReleased()) {
            builder.clientEmail(consultation.getClient().getEmail())
                   .clientPhone(consultation.getClient().getPhoneNumber());
        }

        if (consultation.getLawyerContactReleased()) {
            builder.lawyerEmail(consultation.getLawyer().getEmail())
                   .lawyerPhone(consultation.getLawyer().getPhoneNumber());
        }

        // Note: Payment integration would be similar to booking, but for now we don't link it
        // You can extend this if you want to track payments for consultations separately

        return builder.build();
    }
}

