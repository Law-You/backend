package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dto.Request.CreateCaseRequest;
import com.lawyou.dashboard.model.dto.Response.CaseResponse;
import com.lawyou.dashboard.model.entity.LegalCase;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.CaseType;
import com.lawyou.dashboard.repository.LegalCaseRepository;
import com.lawyou.dashboard.repository.LawyouUserRepository;
import com.lawyou.dashboard.repository.BidRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CaseService {

    @Autowired
    private LegalCaseRepository legalCaseRepository;

    @Autowired
    private LawyouUserRepository userRepository;

    @Autowired
    private BidRepository bidRepository;

    @Transactional
    public CaseResponse createCase(Long clientId, CreateCaseRequest request) {
        User client = userRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        LegalCase legalCase = new LegalCase();
        legalCase.setClient(client);
        legalCase.setTitle(request.getTitle());
        legalCase.setDescription(request.getDescription());
        legalCase.setCaseType(request.getCaseType());
        legalCase.setCity(request.getCity());
        legalCase.setState(request.getState());
        legalCase.setCountry(request.getCountry());
        legalCase.setMinBudget(request.getMinBudget());
        legalCase.setMaxBudget(request.getMaxBudget());
        legalCase.setIsOpen(true);
        legalCase.setIsAnonymous(request.getIsAnonymous() != null ? request.getIsAnonymous() : false);

        legalCase = legalCaseRepository.save(legalCase);
        return convertToResponse(legalCase);
    }

    public List<CaseResponse> getAllOpenCases() {
        List<LegalCase> cases = legalCaseRepository.findByIsOpenTrue();
        return cases.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<CaseResponse> getCasesByType(CaseType caseType) {
        List<LegalCase> cases = legalCaseRepository.findByCaseTypeAndIsOpenTrue(caseType);
        return cases.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<CaseResponse> getCasesByLocation(String city) {
        List<LegalCase> cases = legalCaseRepository.findByCityAndIsOpenTrue(city);
        return cases.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<CaseResponse> getCasesByTypeAndLocation(CaseType caseType, String city) {
        List<LegalCase> cases = legalCaseRepository.findByCaseTypeAndCityAndIsOpenTrue(caseType, city);
        return cases.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<CaseResponse> getCasesByClient(Long clientId) {
        User client = userRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        List<LegalCase> cases = legalCaseRepository.findByClient(client);
        return cases.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public CaseResponse getCaseById(Long caseId) {
        LegalCase legalCase = legalCaseRepository.findById(caseId)
                .orElseThrow(() -> new RuntimeException("Case not found"));

        return convertToResponse(legalCase);
    }

    private CaseResponse convertToResponse(LegalCase legalCase) {
        // Count bids for this case
        int bidCount = bidRepository.findByLegalCase(legalCase).size();

        String clientName = legalCase.getIsAnonymous() 
                ? "Anonymous" 
                : legalCase.getClient().getFirstName() + " " + legalCase.getClient().getLastName();

        return CaseResponse.builder()
                .id(legalCase.getId())
                .clientId(legalCase.getClient().getId())
                .clientName(clientName)
                .title(legalCase.getTitle())
                .description(legalCase.getDescription())
                .caseType(legalCase.getCaseType())
                .city(legalCase.getCity())
                .state(legalCase.getState())
                .country(legalCase.getCountry())
                .minBudget(legalCase.getMinBudget())
                .maxBudget(legalCase.getMaxBudget())
                .isOpen(legalCase.getIsOpen())
                .isAnonymous(legalCase.getIsAnonymous())
                .bidCount(bidCount)
                .createdAt(legalCase.getCreatedAt())
                .build();
    }
}

