package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dao.ThreadDetailsDao;
import com.lawyou.dashboard.service.ThreadDetailsService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/threads")
@Slf4j
public class ThreadsController {
    private final ThreadDetailsService threadDetailsService;

    public ThreadsController(ThreadDetailsService threadDetailsService) {
        this.threadDetailsService = threadDetailsService;
    }

    @PostMapping("/save")
    public Boolean saveThreadDetails(HttpServletRequest request, @RequestBody ThreadDetailsDao threadDetails) {
        log.info("Here in saveThreadDetails controller");
        return threadDetailsService.saveThreadDetails(threadDetails);
    }

    @GetMapping("/get-all")
    public List<ThreadDetailsDao> getAllThreadDetails() {
        return threadDetailsService.getAllThreadDetails();
    }
}