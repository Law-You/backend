package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.entity.Booking;
import com.lawyou.dashboard.model.entity.Payment;
import com.lawyou.dashboard.model.enums.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
    Optional<Payment> findByBooking(Booking booking);
    
    List<Payment> findByStatus(PaymentStatus status);
    
    Optional<Payment> findByTransactionId(String transactionId);
}

