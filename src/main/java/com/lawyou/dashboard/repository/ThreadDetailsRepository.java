package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.dao.ThreadDetailsDao;
import java.util.*;

public interface ThreadDetailsRepository {
    ThreadDetailsDao save(ThreadDetailsDao threadDetailsDao);
    List<ThreadDetailsDao> findAllByOrderByCreatedAtDesc();
    ThreadDetailsDao findById(Long id);
    void deleteById(Long id);
}
