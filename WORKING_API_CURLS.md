# 🚀 Working APIs - CURL Commands Reference

**Base URL:** `http://localhost:8080`

**Status:** ✅ All APIs below are fully implemented and working

---

## 📋 Table of Contents

1. [Authentication APIs](#authentication-apis) - Login & Signup
2. [Thread APIs](#thread-apis) - Community Questions
3. [Booking APIs](#booking-apis) - Book Lawyers
4. [Consultation APIs](#consultation-apis) - Schedule Consultations
5. [Lawyer APIs](#lawyer-apis) - Browse & Search Lawyers
6. [Profile APIs](#profile-apis) - User Profiles

---

## 🔐 Authentication APIs

**Base Path:** `/api/v1/auth`

### 1. Login (All User Types)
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

### 2. Generic Signup (Any Role)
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

### 3. Client Signup (Simplified)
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

### 4. Lawyer Signup (With Professional Details)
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
    "state": "Maharashtra",
    "consultationFee": 2000
  }'
```

### 5. Student Signup (With Academic Details)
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

**Purpose:** Community forum for legal questions and discussions

### 1. Create Thread (Ask Question)
```bash
curl -X POST http://localhost:8080/api/v1/threads/save \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": 1,
    "description": "Need legal advice on property dispute with neighbor",
    "tags": "property,dispute,civil-law"
  }'
```

**Response:** `true` (success) or `false` (failure)

### 2. Get All Active Threads
```bash
curl -X GET http://localhost:8080/api/v1/threads/get-all
```

**Response:**
```json
[
  {
    "id": 1,
    "userId": 1,
    "description": "Need legal advice on property dispute",
    "tags": "property,dispute,civil-law",
    "createdAt": "2026-01-29T10:30:00",
    "isActive": true
  }
]
```

### 3. Delete Thread (Soft Delete - Path Variable)
```bash
curl -X DELETE http://localhost:8080/api/v1/threads/1
```

### 4. Delete Thread (Soft Delete - Query Parameter)
```bash
curl -X POST "http://localhost:8080/api/v1/threads/delete?id=1"
```

**Note:** Deleted threads won't appear in "Get All" results (soft delete via `isActive=false`)

---

## 📅 Booking APIs

**Base Path:** `/api/bookings`

**Purpose:** Book and manage lawyer appointments

### 1. Create Booking
```bash
curl -X POST http://localhost:8080/api/bookings \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 2,
    "consultationType": "IN_PERSON",
    "scheduledDate": "2026-02-15T10:00:00",
    "description": "Need consultation for contract review",
    "location": "Mumbai Office"
  }'
```

**Consultation Types:** `IN_PERSON`, `VIDEO_CALL`, `PHONE_CALL`

**Response:**
```json
{
  "status": "SUCCESS",
  "code": 200,
  "message": "Booking created successfully",
  "data": {
    "bookingId": 1,
    "clientId": 1,
    "lawyerId": 2,
    "status": "PENDING",
    "scheduledDate": "2026-02-15T10:00:00",
    "consultationType": "IN_PERSON"
  }
}
```

### 2. Get Booking by ID
```bash
curl -X GET http://localhost:8080/api/bookings/1
```

### 3. Get Client's Bookings
```bash
curl -X GET http://localhost:8080/api/bookings/client/1
```

### 4. Get Lawyer's Bookings
```bash
curl -X GET http://localhost:8080/api/bookings/lawyer/2
```

### 5. Accept Booking (Lawyer)
```bash
curl -X PUT http://localhost:8080/api/bookings/1/accept
```

**Status Changes:** `PENDING` → `ACCEPTED`

### 6. Complete Booking
```bash
curl -X PUT http://localhost:8080/api/bookings/1/complete
```

**Status Changes:** `ACCEPTED` → `COMPLETED`

### 7. Cancel Booking
```bash
curl -X PUT http://localhost:8080/api/bookings/1/cancel
```

**Status Changes:** Any → `CANCELLED`

### 8. Release Contact Information
```bash
curl -X PUT http://localhost:8080/api/bookings/1/release-contacts \
  -H 'X-User-Role: LAWYER'
```

**Roles:** `LAWYER` or `CLIENT`

---

## 📞 Consultation APIs

**Base Path:** `/api/consultations`

**Purpose:** Schedule and manage video/phone consultations

### 1. Create Consultation
```bash
curl -X POST http://localhost:8080/api/consultations \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 2,
    "consultationType": "VIDEO_CALL",
    "scheduledDate": "2026-02-20T14:00:00",
    "description": "Legal advice on business incorporation",
    "duration": 60
  }'
```

**Duration:** Minutes (30, 60, 90, etc.)

### 2. Get Consultation by ID
```bash
curl -X GET http://localhost:8080/api/consultations/1
```

### 3. Get Client's Consultations
```bash
curl -X GET http://localhost:8080/api/consultations/client/1
```

### 4. Get Lawyer's Consultations
```bash
curl -X GET http://localhost:8080/api/consultations/lawyer/2
```

### 5. Accept Consultation (Lawyer)
```bash
curl -X PUT http://localhost:8080/api/consultations/1/accept
```

### 6. Complete Consultation
```bash
curl -X PUT "http://localhost:8080/api/consultations/1/complete?lawyerNotes=Client advised on incorporation process"
```

**Query Params:**
- `lawyerNotes` (optional): Notes from the consultation

### 7. Cancel Consultation
```bash
curl -X PUT http://localhost:8080/api/consultations/1/cancel
```

### 8. Release Contact Information
```bash
curl -X PUT http://localhost:8080/api/consultations/1/release-contacts \
  -H 'X-User-Role: CLIENT'
```

### 9. Update Meeting Link (Video Call)
```bash
curl -X PUT "http://localhost:8080/api/consultations/1/meeting-link?meetingLink=https://meet.google.com/abc-defg-hij"
```

**Use Case:** Lawyer adds video call link after accepting consultation

---

## 👨‍⚖️ Lawyer APIs

**Base Path:** `/api/lawyers`

**Purpose:** Browse, search, and discover lawyers

### 1. Get All Lawyers
```bash
curl -X GET http://localhost:8080/api/lawyers
```

### 2. Get Verified Lawyers Only
```bash
curl -X GET http://localhost:8080/api/lawyers/verified
```

**Use Case:** Show only bar-verified lawyers

### 3. Get Lawyer by ID
```bash
curl -X GET http://localhost:8080/api/lawyers/2
```

### 4. Search Lawyers (Advanced Filters)
```bash
# By city
curl -X GET "http://localhost:8080/api/lawyers/search?city=Mumbai"

# By specialization
curl -X GET "http://localhost:8080/api/lawyers/search?specialization=Criminal%20Law"

# Verified lawyers in a city
curl -X GET "http://localhost:8080/api/lawyers/search?city=Delhi&isVerified=true"

# Multiple filters
curl -X GET "http://localhost:8080/api/lawyers/search?city=Bangalore&state=Karnataka&specialization=Corporate%20Law&isVerified=true"
```

**Query Parameters:**
- `city`: Filter by city
- `state`: Filter by state
- `specialization`: Filter by legal specialization
- `isVerified`: Filter by verification status (true/false)

### 5. Get Lawyers by City
```bash
curl -X GET http://localhost:8080/api/lawyers/city/Mumbai
```

### 6. Get Lawyers by Specialization
```bash
curl -X GET http://localhost:8080/api/lawyers/specialization/Criminal%20Law
```

**Common Specializations:**
- Criminal Law
- Corporate Law
- Family Law
- Property Law
- Civil Law
- Tax Law

### 7. Create Lawyer Profile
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
    "consultationFee": 2500,
    "isVerified": false
  }'
```

### 8. Add Dummy Lawyers (Testing Only)
```bash
curl -X POST http://localhost:8080/api/lawyers/dummy-data
```

**Use Case:** Populate database with test lawyer data

---

## 👤 Profile APIs

**Base Path:** `/api/v1/profile`

**Purpose:** View and update user profiles

**Note:** Most endpoints require JWT authentication

### 1. Get Current User Profile (Authenticated)
```bash
curl -X GET http://localhost:8080/api/v1/profile \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN'
```

**Get JWT Token:** Use login API first, extract `token` from response

### 2. Get Profile by User ID (Public)
```bash
curl -X GET http://localhost:8080/api/v1/profile/1
```

**Use Case:** View lawyer or student profiles publicly

### 3. Complete Profile (Add Details)
```bash
curl -X PUT http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "phoneNumber": "1234567890",
    "city": "Mumbai",
    "state": "Maharashtra",
    "bio": "Experienced lawyer specializing in corporate law with 10+ years",
    "address": "123 Legal Street, Mumbai"
  }'
```

### 4. Update Profile (Partial Update)
```bash
curl -X PATCH http://localhost:8080/api/v1/profile \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "bio": "Updated bio with new achievements",
    "city": "Delhi"
  }'
```

**Note:** PATCH updates only provided fields, leaving others unchanged

---

## 🎯 Complete User Journey Examples

### Client Journey: Find & Book a Lawyer

```bash
# 1. Signup as client
curl -X POST http://localhost:8080/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "client@test.com",
    "password": "test123",
    "name": "Test Client",
    "phoneNumber": "9876543210"
  }'

# 2. Login and get JWT token
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "client@test.com",
    "password": "test123"
  }'
# Save the JWT token from response

# 3. Browse verified lawyers in your city
curl -X GET "http://localhost:8080/api/lawyers/search?city=Mumbai&isVerified=true"

# 4. View specific lawyer profile
curl -X GET http://localhost:8080/api/lawyers/2

# 5. Create a booking
curl -X POST http://localhost:8080/api/bookings \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 2,
    "consultationType": "VIDEO_CALL",
    "scheduledDate": "2026-02-25T15:00:00",
    "description": "Legal consultation needed for contract review"
  }'

# 6. Check my bookings
curl -X GET http://localhost:8080/api/bookings/client/1

# 7. Create a thread (ask community question)
curl -X POST http://localhost:8080/api/v1/threads/save \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": 1,
    "description": "What are the legal requirements for property transfer?",
    "tags": "property,transfer,documentation"
  }'

# 8. View all community threads
curl -X GET http://localhost:8080/api/v1/threads/get-all
```

### Lawyer Journey: Manage Bookings

```bash
# 1. Signup as lawyer
curl -X POST http://localhost:8080/api/v1/auth/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "lawyer@test.com",
    "password": "lawyer123",
    "name": "John Lawyer",
    "phoneNumber": "1234567890",
    "barNumber": "BAR2026001",
    "specialization": "Corporate Law",
    "yearsOfExperience": 8,
    "city": "Mumbai",
    "state": "Maharashtra",
    "consultationFee": 2500
  }'

# 2. Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "lawyer@test.com",
    "password": "lawyer123"
  }'

# 3. View my bookings
curl -X GET http://localhost:8080/api/bookings/lawyer/2

# 4. Accept a booking
curl -X PUT http://localhost:8080/api/bookings/1/accept

# 5. Add meeting link for video consultation
curl -X PUT "http://localhost:8080/api/consultations/1/meeting-link?meetingLink=https://meet.google.com/xyz-abcd-123"

# 6. Complete consultation with notes
curl -X PUT "http://localhost:8080/api/consultations/1/complete?lawyerNotes=Advised client on legal requirements and next steps"

# 7. View community threads to provide answers
curl -X GET http://localhost:8080/api/v1/threads/get-all
```

---

## 📊 API Status Reference

| API Category | Endpoints | Implementation Status |
|--------------|-----------|----------------------|
| Authentication | 5 | ✅ Fully Working |
| Threads | 4 | ✅ Fully Working |
| Bookings | 8 | ✅ Fully Working |
| Consultations | 9 | ✅ Fully Working |
| Lawyers | 8 | ✅ Fully Working |
| Profiles | 4 | ✅ Fully Working |
| **Total** | **38** | **100% Working** |

---

## 🔑 Headers Reference

| Header | Required For | Example |
|--------|--------------|---------|
| `Content-Type` | All POST/PUT/PATCH requests | `application/json` |
| `Authorization` | Protected profile endpoints | `Bearer eyJhbGc...` |
| `X-User-Id` | Booking/Consultation creation | `1` |
| `X-User-Role` | Contact release operations | `LAWYER` or `CLIENT` |

---

## 📝 Common Response Format

### Success Response
```json
{
  "status": "SUCCESS",
  "code": 200,
  "message": "Operation successful",
  "data": { /* response data */ }
}
```

### Error Response
```json
{
  "status": "ERROR",
  "code": 400,
  "message": "Error description here",
  "data": null
}
```

---

## 🚨 Important Notes

1. **Port:** Application runs on **port 8080**
2. **CORS:** Enabled for all origins
3. **Date Format:** ISO 8601 - `YYYY-MM-DDTHH:mm:ss` (e.g., `2026-02-01T10:00:00`)
4. **Soft Deletes:** Threads use soft delete (isActive flag)
5. **Authentication:** Login returns JWT token for protected endpoints
6. **Booking Statuses:** `PENDING` → `ACCEPTED` → `COMPLETED` or `CANCELLED`

---

## 🎯 Quick Reference by Role

### For Clients (Users seeking legal help)
- Signup: `/api/v1/auth/signup/client`
- Find Lawyers: `/api/lawyers/search`
- Book Lawyer: `/api/bookings`
- Ask Questions: `/api/v1/threads/save`
- My Bookings: `/api/bookings/client/{clientId}`

### For Lawyers (Legal professionals)
- Signup: `/api/v1/auth/signup/lawyer`
- My Bookings: `/api/bookings/lawyer/{lawyerId}`
- Accept Booking: `/api/bookings/{id}/accept`
- Complete Session: `/api/consultations/{id}/complete`
- View Questions: `/api/v1/threads/get-all`

### For Students (Law students)
- Signup: `/api/v1/auth/signup/student`
- Browse Lawyers: `/api/lawyers`
- Community Forum: `/api/v1/threads/get-all`
- Ask Questions: `/api/v1/threads/save`

---

**Generated:** 2026-01-29  
**Total Working APIs:** 38 endpoints  
**Application:** LawYou Backend Dashboard
