package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dao.ThreadDetailsDao;

import java.util.*;

public interface ThreadDetailsService {
    Boolean saveThreadDetails(ThreadDetailsDao threadDetails);
    List<ThreadDetailsDao> getAllThreadDetails();
    Boolean deleteThreadById(Long id);
}
