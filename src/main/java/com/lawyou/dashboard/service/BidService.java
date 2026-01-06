package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.CreateBidRequest;
import com.lawyou.dashboard.model.dto.Response.BidResponse;
import com.lawyou.dashboard.model.entity.Bid;
import com.lawyou.dashboard.model.entity.LegalCase;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.BidStatus;
import com.lawyou.dashboard.repository.BidRepository;
import com.lawyou.dashboard.repository.LegalCaseRepository;
import com.lawyou.dashboard.repository.LawyouUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BidService {

    @Autowired
    private BidRepository bidRepository;

    @Autowired
    private LegalCaseRepository legalCaseRepository;

    @Autowired
    private LawyouUserRepository userRepository;

    @Transactional
    public BidResponse createBid(Long lawyerId, CreateBidRequest request) {
        User lawyer = userRepository.findById(lawyerId)
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));

        LegalCase legalCase = legalCaseRepository.findById(request.getCaseId())
                .orElseThrow(() -> new RuntimeException("Case not found"));

        if (!legalCase.getIsOpen()) {
            throw new RuntimeException("Case is closed");
        }

        // Check if lawyer already submitted a bid for this case
        if (bidRepository.findByLegalCaseAndLawyer(legalCase, lawyer).isPresent()) {
            throw new RuntimeException("You have already submitted a bid for this case");
        }

        Bid bid = new Bid();
        bid.setLegalCase(legalCase);
        bid.setLawyer(lawyer);
        bid.setAmount(request.getAmount());
        bid.setProposal(request.getProposal());
        bid.setEstimatedDuration(request.getEstimatedDuration());
        bid.setStatus(BidStatus.PENDING);

        bid = bidRepository.save(bid);
        return convertToResponse(bid);
    }

    public List<BidResponse> getBidsByCase(Long caseId) {
        LegalCase legalCase = legalCaseRepository.findById(caseId)
                .orElseThrow(() -> new RuntimeException("Case not found"));

        List<Bid> bids = bidRepository.findByLegalCase(legalCase);
        return bids.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<BidResponse> getBidsByLawyer(Long lawyerId) {
        User lawyer = userRepository.findById(lawyerId)
                .orElseThrow(() -> new RuntimeException("Lawyer not found"));

        List<Bid> bids = bidRepository.findByLawyer(lawyer);
        return bids.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public BidResponse getBidById(Long bidId) {
        Bid bid = bidRepository.findById(bidId)
                .orElseThrow(() -> new RuntimeException("Bid not found"));

        return convertToResponse(bid);
    }

    @Transactional
    public void withdrawBid(Long bidId, Long lawyerId) {
        Bid bid = bidRepository.findById(bidId)
                .orElseThrow(() -> new RuntimeException("Bid not found"));

        if (!bid.getLawyer().getId().equals(lawyerId)) {
            throw new RuntimeException("You can only withdraw your own bids");
        }

        if (bid.getStatus() != BidStatus.PENDING) {
            throw new RuntimeException("Only pending bids can be withdrawn");
        }

        bid.setStatus(BidStatus.WITHDRAWN);
        bidRepository.save(bid);
    }

    private BidResponse convertToResponse(Bid bid) {
        return BidResponse.builder()
                .id(bid.getId())
                .caseId(bid.getLegalCase().getId())
                .caseTitle(bid.getLegalCase().getTitle())
                .lawyerId(bid.getLawyer().getId())
                .lawyerName(bid.getLawyer().getFirstName() + " " + bid.getLawyer().getLastName())
                .lawyerEmail(bid.getLawyer().getEmail())
                .amount(bid.getAmount())
                .proposal(bid.getProposal())
                .estimatedDuration(bid.getEstimatedDuration())
                .status(bid.getStatus())
                .createdAt(bid.getCreatedAt())
                .build();
    }
}

