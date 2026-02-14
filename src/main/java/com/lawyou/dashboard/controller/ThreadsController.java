package com.lawyou.dashboard.controller;

import com.lawyou.dashboard.model.dao.ThreadDetailsDao;
import com.lawyou.dashboard.service.ThreadDetailsService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/threads")
@CrossOrigin(origins = "*")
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

    @DeleteMapping("/{id}")
    public Boolean deleteThread(@PathVariable Long id) {
        log.info("Delete request for thread id: {}", id);
        return threadDetailsService.deleteThreadById(id);
    }
    
    @PostMapping("/delete")
    public Boolean deleteThreadWithQuery(@RequestParam Long id) {
        log.info("Delete request with query param for thread id: {}", id);
        return threadDetailsService.deleteThreadById(id);
    }
}
