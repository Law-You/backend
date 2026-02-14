package com.lawyou.dashboard.service.Impl;

import com.lawyou.dashboard.exception.ResponseException;
import com.lawyou.dashboard.model.dao.ThreadDetailsDao;
import com.lawyou.dashboard.repository.ThreadDetailsRepository;
import com.lawyou.dashboard.service.ThreadDetailsService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ThreadDetailsServiceImpl implements ThreadDetailsService {

    private final ThreadDetailsRepository threadDetailsRepository;

    public Boolean saveThreadDetails(ThreadDetailsDao threadDetails) {
        log.info("Here in saveThreadDetails");

        if (threadDetails == null) {
            throw new ResponseException("ThreadDetailsDao cannot be null");
        }

        // Ensure isActive is set to true for new threads
        if (threadDetails.getIsActive() == null) {
            threadDetails.setIsActive(true);
        }

        log.info("Saving thread details: {}", threadDetails);
        log.info("saved {}", threadDetailsRepository.save(threadDetails).toString());
        return true;
    }

    @Transactional
    public List<ThreadDetailsDao> getAllThreadDetails() {
        return threadDetailsRepository.findAllByOrderByCreatedAtDesc();
    }

    @Override
    @Transactional
    public Boolean deleteThreadById(Long id) {
        log.info("Deleting thread with id: {}", id);
        
        if (id == null) {
            throw new ResponseException("Thread ID cannot be null");
        }
        
        threadDetailsRepository.deleteById(id);
        return true;
    }
}
