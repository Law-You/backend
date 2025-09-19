package com.lawyou.dashboard.repository.Impl;

import com.lawyou.dashboard.exception.ResponseException;
import com.lawyou.dashboard.model.dao.EmployeeMasterDao;
import com.lawyou.dashboard.repository.EmployeeMasterRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Repository
public class EmployeeMasterRepositoryImpl implements EmployeeMasterRepository {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    @Transactional
    @Override
    public EmployeeMasterDao save(EmployeeMasterDao entity) {
        entityManager.persist(entity);
        return entity;
    }

    @Override
    public boolean existsByEmail(String email) {
        try {
            CriteriaBuilder cb = entityManager.getCriteriaBuilder();
            CriteriaQuery<Long> query = cb.createQuery(Long.class);
            Root<EmployeeMasterDao> root = query.from(EmployeeMasterDao.class);

            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(cb.lower(root.get("email")), email.trim().toLowerCase()));

            query.select(cb.count(root)).where(predicates.toArray(new Predicate[0]));

            return entityManager.createQuery(query).getSingleResult() > 0;
            
        } catch (Exception e) {
            log.error("Error checking if email exists: " + email, e);
            throw new ResponseException("Error checking if email exists");
        }
    }
    
    @Override
    public boolean existsByMobileNumber(String mobileNumber) {
        try {

            String normalizedMobile = mobileNumber.replaceAll("\\D+", "").trim();
            
            CriteriaBuilder cb = entityManager.getCriteriaBuilder();
            CriteriaQuery<Long> query = cb.createQuery(Long.class);
            Root<EmployeeMasterDao> root = query.from(EmployeeMasterDao.class);

            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(
                cb.function(
                    "replace", 
                    String.class, 
                    root.get("mobileNumber"), 
                    cb.literal("[^0-9]"), 
                    cb.literal("")
                ),
                normalizedMobile
            ));

            query.select(cb.count(root)).where(predicates.toArray(new Predicate[0]));

            return entityManager.createQuery(query).getSingleResult() > 0;
            
        } catch (Exception e) {
            log.error("Error checking if mobile number exists: " + mobileNumber, e);
            throw new ResponseException("Error checking if mobile number exists");
        }
    }
}