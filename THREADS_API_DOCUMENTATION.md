# 📝 Threads API Functionality Documentation

## 🎯 Overview
Complete documentation of the Threads API functionality from the main branch.

---

## 📂 Files Structure

### **1. Controller**
**Path:** `/controller/ThreadsController.java`

### **2. Service Layer**
- **Interface:** `/service/ThreadDetailsService.java`
- **Implementation:** `/service/Impl/ThreadDetailsServiceImpl.java`

### **3. Repository Layer**
- **Interface:** `/repository/ThreadDetailsRepository.java`
- **Implementation:** `/repository/Impl/ThreadDetailsRepositoryImpl.java`

### **4. Model/DAO**
- **Entity:** `/model/dao/ThreadDetailsDao.java`

---

## 🔌 API Endpoints

### **1. Save Thread Details**
```
POST /api/v1/threads/save
```

**Request Body:**
```json
{
  "userId": 1,
  "description": "Thread description text",
  "tags": "tag1,tag2,tag3"
}
```

**Response:**
```json
true  // Boolean indicating success
```

### **2. Get All Thread Details**
```
GET /api/v1/threads/get-all
```

**Response:**
```json
[
  {
    "id": 1,
    "userId": 1,
    "description": "Thread description",
    "tags": "tag1,tag2",
    "createdAt": "2026-01-29T10:30:00"
  }
]
```

---

## 📊 Database Schema

### **Table:** `thread_details`

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier |
| `user_id` | BIGINT | NOT NULL | User who created the thread |
| `description` | TEXT | - | Thread content/description |
| `tags` | VARCHAR(255) | - | Comma-separated tags |
| `created_at` | TIMESTAMP | NOT NULL, AUTO | Creation timestamp |

---

## 📝 Complete Code Files

### **ThreadsController.java**
```java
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
```

### **ThreadDetailsService.java**
```java
package com.lawyou.dashboard.service;

import com.lawyou.dashboard.model.dao.ThreadDetailsDao;
import java.util.*;

public interface ThreadDetailsService {
    Boolean saveThreadDetails(ThreadDetailsDao threadDetails);
    List<ThreadDetailsDao> getAllThreadDetails();
}
```

### **ThreadDetailsServiceImpl.java**
```java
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

        log.info("Saving thread details: {}", threadDetails);
        log.info("saved {}", threadDetailsRepository.save(threadDetails).toString());
        return true;
    }

    @Transactional
    public List<ThreadDetailsDao> getAllThreadDetails() {
        return threadDetailsRepository.findAllByOrderByCreatedAtDesc();
    }
}
```

### **ThreadDetailsDao.java**
```java
package com.lawyou.dashboard.model.dao;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "thread_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ThreadDetailsDao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String tags;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false, updatable = false)
    @org.hibernate.annotations.CreationTimestamp
    private Date createdAt;
}
```

### **ThreadDetailsRepository.java**
```java
package com.lawyou.dashboard.repository;

import com.lawyou.dashboard.model.dao.ThreadDetailsDao;
import java.util.*;

public interface ThreadDetailsRepository {
    ThreadDetailsDao save(ThreadDetailsDao threadDetailsDao);
    List<ThreadDetailsDao> findAllByOrderByCreatedAtDesc();
}
```

### **ThreadDetailsRepositoryImpl.java**
```java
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
        cq.orderBy(cb.desc(root.get("createdAt")));
        return entityManager.createQuery(cq).getResultList();
    }
}
```

---

## 🔄 Business Logic

1. **Save Thread:**
   - Validates thread details are not null
   - Saves to database
   - Returns boolean success status
   - Logs the operation

2. **Get All Threads:**
   - Fetches all threads ordered by creation date (descending)
   - Returns as list
   - Most recent threads appear first

---

## 🧪 Testing

### **Create Thread:**
```bash
curl -X POST http://localhost:8080/api/v1/threads/save \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": 1,
    "description": "Test thread",
    "tags": "test,demo"
  }'
```

### **Get All Threads:**
```bash
curl -X GET http://localhost:8080/api/v1/threads/get-all
```

---

## ✅ Features

- ✅ Create new threads
- ✅ Store thread description (TEXT field)
- ✅ Tag threads with comma-separated tags
- ✅ Automatic timestamp on creation
- ✅ Retrieve all threads (newest first)
- ✅ Validation & error handling
- ✅ Transactional operations
- ✅ Logging for debugging

---

## 📌 Notes

- Repository uses custom implementation (not JpaRepository)
- Entity uses `@org.hibernate.annotations.CreationTimestamp` for auto timestamp
- No authentication required (public endpoints)
- Returns threads in descending order of creation
- Uses DAO pattern (not standard Entity pattern)

---

**This documentation captures the complete Threads API functionality to be replicated in other branches.**
