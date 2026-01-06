package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.PaymentRequest;
import com.lawyou.dashboard.model.entity.Booking;
import com.lawyou.dashboard.model.entity.Payment;
import com.lawyou.dashboard.model.enums.PaymentStatus;
import com.lawyou.dashboard.repository.BookingRepository;
import com.lawyou.dashboard.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Transactional
    public Payment processPayment(PaymentRequest request) {
        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Check if payment already exists
        if (paymentRepository.findByBooking(booking).isPresent()) {
            throw new RuntimeException("Payment already exists for this booking");
        }

        // Create payment
        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(booking.getAmount());
        payment.setServiceFee(booking.getServiceFee());
        payment.setLawyerAmount(booking.getLawyerAmount());
        payment.setCommissionPercentage(10.0);
        payment.setStatus(PaymentStatus.PROCESSING);
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentGateway(request.getPaymentGateway());
        payment.setTransactionId(generateTransactionId());

        payment = paymentRepository.save(payment);

        // Simulate payment processing (in real implementation, integrate with payment gateway)
        // For now, we'll mark it as completed
        payment.setStatus(PaymentStatus.COMPLETED);
        payment.setPaidAt(LocalDateTime.now());
        payment = paymentRepository.save(payment);

        // Update booking status to accepted after payment
        booking.setStatus(com.lawyou.dashboard.model.enums.BookingStatus.ACCEPTED);
        bookingRepository.save(booking);

        return payment;
    }

    public Payment getPaymentByBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        return paymentRepository.findByBooking(booking)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public Payment getPaymentByTransactionId(String transactionId) {
        return paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    @Transactional
    public Payment updatePaymentStatus(Long paymentId, PaymentStatus status) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus(status);
        if (status == PaymentStatus.COMPLETED) {
            payment.setPaidAt(LocalDateTime.now());
        }

        return paymentRepository.save(payment);
    }

    private String generateTransactionId() {
        return "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}

