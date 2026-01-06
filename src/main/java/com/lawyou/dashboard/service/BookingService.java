package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.CreateBookingRequest;
import com.lawyou.dashboard.model.dto.Response.BookingResponse;
import com.lawyou.dashboard.model.entity.*;
import com.lawyou.dashboard.model.enums.BidStatus;
import com.lawyou.dashboard.model.enums.BookingStatus;
import com.lawyou.dashboard.model.enums.PaymentStatus;
import com.lawyou.dashboard.repository.BookingRepository;
import com.lawyou.dashboard.repository.LegalCaseRepository;
import com.lawyou.dashboard.repository.BidRepository;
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
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private LegalCaseRepository legalCaseRepository;

    @Autowired
    private BidRepository bidRepository;

    @Autowired
    private LawyouUserRepository userRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    private static final Double COMMISSION_PERCENTAGE = 10.0; // 10% commission

    @Transactional
    public BookingResponse createBooking(Long clientId, CreateBookingRequest request) {
        // Validate case exists and belongs to client
        LegalCase legalCase = legalCaseRepository.findById(request.getCaseId())
                .orElseThrow(() -> new RuntimeException("Case not found"));

        if (!legalCase.getClient().getId().equals(clientId)) {
            throw new RuntimeException("Case does not belong to this client");
        }

        if (!legalCase.getIsOpen()) {
            throw new RuntimeException("Case is already closed");
        }

        // Validate bid exists and belongs to the case
        Bid bid = bidRepository.findById(request.getBidId())
                .orElseThrow(() -> new RuntimeException("Bid not found"));

        if (!bid.getLegalCase().getId().equals(legalCase.getId())) {
            throw new RuntimeException("Bid does not belong to this case");
        }

        if (bid.getStatus() != BidStatus.PENDING) {
            throw new RuntimeException("Bid is not available for booking");
        }

        // Check if case already has an accepted booking
        Optional<Booking> existingBooking = bookingRepository.findByLegalCaseAndStatus(
                legalCase, BookingStatus.ACCEPTED);
        if (existingBooking.isPresent()) {
            throw new RuntimeException("Case already has an accepted booking");
        }

        // Get lawyer from bid
        User lawyer = bid.getLawyer();

        // Calculate amounts
        Double amount = bid.getAmount();
        Double serviceFee = (amount * COMMISSION_PERCENTAGE) / 100;
        Double lawyerAmount = amount - serviceFee;

        // Create booking
        Booking booking = new Booking();
        booking.setLegalCase(legalCase);
        booking.setClient(legalCase.getClient());
        booking.setLawyer(lawyer);
        booking.setBid(bid);
        booking.setAmount(amount);
        booking.setServiceFee(serviceFee);
        booking.setLawyerAmount(lawyerAmount);
        booking.setStatus(BookingStatus.PENDING);
        booking.setScheduledDate(request.getScheduledDate());
        booking.setMeetingLocation(request.getMeetingLocation());

        booking = bookingRepository.save(booking);

        // Update bid status
        bid.setStatus(BidStatus.ACCEPTED);
        bidRepository.save(bid);

        // Close the case
        legalCase.setIsOpen(false);
        legalCase.setClosedAt(LocalDateTime.now());
        legalCaseRepository.save(legalCase);

        return convertToResponse(booking);
    }

    @Transactional
    public BookingResponse acceptBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(BookingStatus.ACCEPTED);
        booking = bookingRepository.save(booking);

        return convertToResponse(booking);
    }

    @Transactional
    public BookingResponse completeBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(BookingStatus.COMPLETED);
        booking.setCompletedAt(LocalDateTime.now());
        booking = bookingRepository.save(booking);

        return convertToResponse(booking);
    }

    @Transactional
    public BookingResponse cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(BookingStatus.CANCELLED);
        booking = bookingRepository.save(booking);

        // Reopen the case
        LegalCase legalCase = booking.getLegalCase();
        legalCase.setIsOpen(true);
        legalCase.setClosedAt(null);
        legalCaseRepository.save(legalCase);

        return convertToResponse(booking);
    }

    @Transactional
    public BookingResponse releaseContacts(Long bookingId, String userRole) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (userRole.equals("CLIENT")) {
            booking.setClientContactReleased(true);
        } else if (userRole.equals("LAWYER")) {
            booking.setLawyerContactReleased(true);
        }

        booking = bookingRepository.save(booking);
        return convertToResponse(booking);
    }

    public List<BookingResponse> getBookingsByClient(Long clientId) {
        User client = userRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        List<Booking> bookings = bookingRepository.findByClient(client);
        return bookings.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<BookingResponse> getBookingsByLawyer(Long lawyerId) {
        User lawyer = userRepository.findById(lawyerId)
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));

        List<Booking> bookings = bookingRepository.findByLawyer(lawyer);
        return bookings.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public BookingResponse getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        return convertToResponse(booking);
    }

    private BookingResponse convertToResponse(Booking booking) {
        BookingResponse.BookingResponseBuilder builder = BookingResponse.builder()
                .id(booking.getId())
                .caseId(booking.getLegalCase().getId())
                .caseTitle(booking.getLegalCase().getTitle())
                .clientId(booking.getClient().getId())
                .clientName(booking.getClient().getFirstName() + " " + booking.getClient().getLastName())
                .lawyerId(booking.getLawyer().getId())
                .lawyerName(booking.getLawyer().getFirstName() + " " + booking.getLawyer().getLastName())
                .amount(booking.getAmount())
                .serviceFee(booking.getServiceFee())
                .lawyerAmount(booking.getLawyerAmount())
                .status(booking.getStatus())
                .scheduledDate(booking.getScheduledDate())
                .meetingLocation(booking.getMeetingLocation())
                .clientContactReleased(booking.getClientContactReleased())
                .lawyerContactReleased(booking.getLawyerContactReleased())
                .createdAt(booking.getCreatedAt());

        // Add payment info if exists
        Optional<Payment> payment = paymentRepository.findByBooking(booking);
        if (payment.isPresent()) {
            Payment p = payment.get();
            BookingResponse.PaymentInfo paymentInfo = BookingResponse.PaymentInfo.builder()
                    .paymentId(p.getId())
                    .status(p.getStatus())
                    .transactionId(p.getTransactionId())
                    .paidAt(p.getPaidAt())
                    .build();
            builder.paymentInfo(paymentInfo);
        }

        return builder.build();
    }
}

