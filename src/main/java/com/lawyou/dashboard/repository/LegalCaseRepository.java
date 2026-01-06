package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.entity.LegalCase;
import com.lawyou.dashboard.model.entity.User;
import com.lawyou.dashboard.model.enums.CaseType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LegalCaseRepository extends JpaRepository<LegalCase, Long> {
    
    List<LegalCase> findByClient(User client);
    
    List<LegalCase> findByIsOpenTrue();
    
    List<LegalCase> findByCaseTypeAndIsOpenTrue(CaseType caseType);
    
    List<LegalCase> findByCityAndIsOpenTrue(String city);
    
    List<LegalCase> findByCaseTypeAndCityAndIsOpenTrue(CaseType caseType, String city);
    
    List<LegalCase> findByClientAndIsOpenTrue(User client);
}

