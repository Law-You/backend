package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.entity.Consultation;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    
    List<Consultation> findByClient(User client);
    
    List<Consultation> findByLawyer(User lawyer);
    
    List<Consultation> findByStatus(BookingStatus status);
    
    Optional<Consultation> findByClientAndLawyerAndStatus(User client, User lawyer, BookingStatus status);
    
    List<Consultation> findByClientIdOrderByCreatedAtDesc(Long clientId);
    
    List<Consultation> findByLawyerIdOrderByCreatedAtDesc(Long lawyerId);
}

