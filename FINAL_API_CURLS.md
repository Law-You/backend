# 🚀 LawYou Backend - Complete API Reference

**Base URL:** `http://localhost:8080`  
**Status:** ✅ All APIs fully implemented and tested

---

## 📋 Available APIs

1. [🔐 Authentication APIs](#authentication-apis) - Login & Signup (5 endpoints)
2. [💬 Thread APIs](#thread-apis) - Community Q&A (4 endpoints)
3. [📅 Booking APIs](#booking-apis) - Book Lawyers (8 endpoints)
4. [👨‍⚖️ Lawyer APIs](#lawyer-apis) - Browse & Search (8 endpoints)
5. [👤 Profile APIs](#profile-apis) - User Profiles (4 endpoints)

**Total: 29 Working Endpoints**

---

## 🔐 Authentication APIs

**Base Path:** `/api/v1/auth`

### 1. Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "user@example.com",
    "password": "password123"
  }'
```

**Response:**
```json
{
  "status": "SUCCESS",
  "code": 200,
  "message": "Login successful",
  "data": {
    "userId": 1,
    "email": "user@example.com",
    "name": "John Doe",
    "role": "CLIENT",
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
  }
}
```

### 2. Generic Signup
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "newuser@example.com",
    "password": "password123",
    "name": "John Doe",
    "phoneNumber": "1234567890",
    "role": "CLIENT"
  }'
```

**Roles:** `CLIENT`, `LAWYER`, `STUDENT`

### 3. Client Signup
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "client@example.com",
    "password": "password123",
    "name": "Jane Client",
    "phoneNumber": "9876543210"
  }'
```

### 4. Lawyer Signup
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "lawyer@example.com",
    "password": "password123",
    "name": "John Lawyer",
    "phoneNumber": "1234567890",
    "barNumber": "BAR123456",
    "specialization": "Criminal Law",
    "yearsOfExperience": 5,
    "city": "Mumbai",
    "state": "Maharashtra"
  }'
```

### 5. Student Signup
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup/student \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "student@example.com",
    "password": "password123",
    "name": "Alex Student",
    "phoneNumber": "1234567890",
    "university": "Harvard Law School",
    "course": "LLB",
    "yearOfStudy": 2
  }'
```

---

## 💬 Thread APIs

**Base Path:** `/api/v1/threads`

### 1. Create Thread
```bash
curl -X POST http://localhost:8080/api/v1/threads/save \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": 1,
    "description": "Need legal advice on property dispute",
    "tags": "property,dispute,legal"
  }'
```

### 2. Get All Threads
```bash
curl -X GET http://localhost:8080/api/v1/threads/get-all
```

### 3. Delete Thread (Path Variable)
```bash
curl -X DELETE http://localhost:8080/api/v1/threads/1
```

### 4. Delete Thread (Query Parameter)
```bash
curl -X POST "http://localhost:8080/api/v1/threads/delete?id=1"
```

---

## 📅 Booking APIs

**Base Path:** `/api/bookings`

### 1. Create Booking
```bash
curl -X POST http://localhost:8080/api/bookings \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 2,
    "consultationType": "IN_PERSON",
    "scheduledDate": "2026-02-15T10:00:00",
    "description": "Contract review consultation",
    "location": "Mumbai Office"
  }'
```

**Types:** `IN_PERSON`, `VIDEO_CALL`, `PHONE_CALL`

### 2. Get Booking by ID
```bash
curl -X GET http://localhost:8080/api/bookings/1
```

### 3. Get Client Bookings
```bash
curl -X GET http://localhost:8080/api/bookings/client/1
```

### 4. Get Lawyer Bookings
```bash
curl -X GET http://localhost:8080/api/bookings/lawyer/2
```

### 5. Accept Booking
```bash
curl -X PUT http://localhost:8080/api/bookings/1/accept
```

### 6. Complete Booking
```bash
curl -X PUT http://localhost:8080/api/bookings/1/complete
```

### 7. Cancel Booking
```bash
curl -X PUT http://localhost:8080/api/bookings/1/cancel
```

### 8. Release Contacts
```bash
curl -X PUT http://localhost:8080/api/bookings/1/release-contacts \
  -H 'X-User-Role: LAWYER'
```

---

## 👨‍⚖️ Lawyer APIs

**Base Path:** `/api/lawyers`

### 1. Get All Lawyers
```bash
curl -X GET http://localhost:8080/api/lawyers
```

### 2. Get Verified Lawyers
```bash
curl -X GET http://localhost:8080/api/lawyers/verified
```

### 3. Get Lawyer by ID
```bash
curl -X GET http://localhost:8080/api/lawyers/2
```

### 4. Search Lawyers
```bash
# By city
curl -X GET "http://localhost:8080/api/lawyers/search?city=Mumbai"

# By specialization
curl -X GET "http://localhost:8080/api/lawyers/search?specialization=Criminal%20Law"

# Multiple filters
curl -X GET "http://localhost:8080/api/lawyers/search?city=Mumbai&isVerified=true"
```

### 5. Get Lawyers by City
```bash
curl -X GET http://localhost:8080/api/lawyers/city/Mumbai
```

### 6. Get Lawyers by Specialization
```bash
curl -X GET http://localhost:8080/api/lawyers/specialization/Criminal%20Law
```

### 7. Create Lawyer
```bash
curl -X POST http://localhost:8080/api/lawyers \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": 5,
    "barNumber": "BAR789012",
    "specialization": "Corporate Law",
    "yearsOfExperience": 10,
    "city": "Mumbai",
    "state": "Maharashtra",
    "consultationFee": 2500
  }'
```

### 8. Add Dummy Lawyers
```bash
curl -X POST http://localhost:8080/api/lawyers/dummy-data
```

---

## 👤 Profile APIs

**Base Path:** `/api/v1/profile`

### 1. Get Current Profile (Auth Required)
```bash
curl -X GET http://localhost:8080/api/v1/profile \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN'
```

### 2. Get Profile by ID
```bash
curl -X GET http://localhost:8080/api/v1/profile/1
```

### 3. Complete Profile
```bash
curl -X PUT http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "phoneNumber": "1234567890",
    "city": "Mumbai",
    "state": "Maharashtra",
    "bio": "Experienced lawyer in corporate law"
  }'
```

### 4. Update Profile
```bash
curl -X PATCH http://localhost:8080/api/v1/profile \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "bio": "Updated bio",
    "city": "Delhi"
  }'
```

---

## 🎯 Complete User Journey

### Client: Find & Book Lawyer

```bash
# 1. Signup
curl -X POST http://localhost:8080/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{"email": "client@test.com", "password": "test123", "name": "Test Client", "phoneNumber": "9876543210"}'

# 2. Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"email": "client@test.com", "password": "test123"}'

# 3. Search lawyers
curl -X GET "http://localhost:8080/api/lawyers/search?city=Mumbai&isVerified=true"

# 4. Create booking
curl -X POST http://localhost:8080/api/bookings \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{"lawyerId": 2, "consultationType": "VIDEO_CALL", "scheduledDate": "2026-02-25T15:00:00", "description": "Legal consultation"}'

# 5. Check bookings
curl -X GET http://localhost:8080/api/bookings/client/1
```

### Lawyer: Manage Bookings

```bash
# 1. Signup
curl -X POST http://localhost:8080/api/v1/auth/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{"email": "lawyer@test.com", "password": "lawyer123", "name": "John Lawyer", "phoneNumber": "1234567890", "barNumber": "BAR2026", "specialization": "Corporate Law", "yearsOfExperience": 8}'

# 2. View bookings
curl -X GET http://localhost:8080/api/bookings/lawyer/2

# 3. Accept booking
curl -X PUT http://localhost:8080/api/bookings/1/accept

# 4. Complete booking
curl -X PUT http://localhost:8080/api/bookings/1/complete
```

---

## 📊 API Summary

| Category | Endpoints | Status |
|----------|-----------|--------|
| Authentication | 5 | ✅ Working |
| Threads | 4 | ✅ Working |
| Bookings | 8 | ✅ Working |
| Lawyers | 8 | ✅ Working |
| Profiles | 4 | ✅ Working |
| **Total** | **29** | **✅ 100%** |

---

## 🔑 Headers Reference

| Header | Used For | Example |
|--------|----------|---------|
| `Content-Type` | All POST/PUT/PATCH | `application/json` |
| `Authorization` | Protected endpoints | `Bearer eyJhbGc...` |
| `X-User-Id` | Booking creation | `1` |
| `X-User-Role` | Contact release | `LAWYER` or `CLIENT` |

---

## 📝 Response Format

**Success:**
```json
{
  "status": "SUCCESS",
  "code": 200,
  "message": "Operation successful",
  "data": { /* data */ }
}
```

**Error:**
```json
{
  "status": "ERROR",
  "code": 400,
  "message": "Error message",
  "data": null
}
```

---

## 🚨 Important Notes

- **Port:** 8080
- **CORS:** Enabled for all origins
- **Date Format:** `YYYY-MM-DDTHH:mm:ss`
- **Soft Delete:** Threads use `isActive` flag
- **Booking Flow:** `PENDING` → `ACCEPTED` → `COMPLETED`

---

**Generated:** 2026-01-29  
**Total APIs:** 29 endpoints  
**Application:** LawYou Backend
