package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.entity.Bid;
import com.lawyou.dashboard.model.entity.LegalCase;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.BidStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BidRepository extends JpaRepository<Bid, Long> {
    
    List<Bid> findByLegalCase(LegalCase legalCase);
    
    List<Bid> findByLegalCaseAndStatus(LegalCase legalCase, BidStatus status);
    
    List<Bid> findByLawyer(User lawyer);
    
    Optional<Bid> findByLegalCaseAndLawyer(LegalCase legalCase, User lawyer);
    
    List<Bid> findByLawyerAndStatus(User lawyer, BidStatus status);
}

