package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.entity.Booking;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByClient(User client);
    
    List<Booking> findByLawyer(User lawyer);
    
    List<Booking> findByClientAndStatus(User client, BookingStatus status);
    
    List<Booking> findByLawyerAndStatus(User lawyer, BookingStatus status);
}

