package com.lawyou.dashboard.repository.Impl;

import com.lawyou.dashboard.model.dao.ThreadDetailsDao;
import com.lawyou.dashboard.repository.ThreadDetailsRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Repository
@Slf4j
public class ThreadDetailsRepositoryImpl implements ThreadDetailsRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public ThreadDetailsDao save(ThreadDetailsDao threadDetailsDao) {
        if (threadDetailsDao.getCreatedAt() == null) {
            threadDetailsDao.setCreatedAt(new Date());
        }
        entityManager.persist(threadDetailsDao);
        log.info("Thread details saved successfully: {}", threadDetailsDao);
        return threadDetailsDao;
    }

    @Override
    public List<ThreadDetailsDao> findAllByOrderByCreatedAtDesc() {
        var cb = entityManager.getCriteriaBuilder();
        var cq = cb.createQuery(ThreadDetailsDao.class);
        var root = cq.from(ThreadDetailsDao.class);
        
        // Only return active threads
        cq.where(cb.equal(root.get("isActive"), true));
        cq.orderBy(cb.desc(root.get("createdAt")));
        
        return entityManager.createQuery(cq).getResultList();
    }

    @Override
    public ThreadDetailsDao findById(Long id) {
        return entityManager.find(ThreadDetailsDao.class, id);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        ThreadDetailsDao thread = findById(id);
        if (thread != null) {
            thread.setIsActive(false);
            entityManager.merge(thread);
            log.info("Thread marked as inactive: {}", id);
        } else {
            log.warn("Thread not found for deletion: {}", id);
        }
    }
}
