package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.entity.Booking;
import com.lawyou.dashboard.model.entity.LegalCase;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByClient(User client);
    
    List<Booking> findByLawyer(User lawyer);
    
    List<Booking> findByLegalCase(LegalCase legalCase);
    
    Optional<Booking> findByLegalCaseAndStatus(LegalCase legalCase, BookingStatus status);
    
    List<Booking> findByClientAndStatus(User client, BookingStatus status);
    
    List<Booking> findByLawyerAndStatus(User lawyer, BookingStatus status);
}

