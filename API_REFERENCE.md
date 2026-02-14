# 🚀 LawYou Backend - API Reference

**Base URL:** `http://localhost:8080`  
**Status:** ✅ All APIs fully implemented

---

## 📋 API Categories

1. [🔐 Authentication](#authentication) - 2 endpoints
2. [💬 Threads](#threads) - 4 endpoints
3. [📅 Bookings](#bookings) - 8 endpoints
4. [👨‍⚖️ Lawyers](#lawyers) - 8 endpoints
5. [👤 Profiles](#profiles) - 4 endpoints

**Total: 26 Endpoints**

---

## 🔐 Authentication

### 1. Login
```bash
POST /api/v1/auth/login
```

**Request:**
```json
{
  "email": "user@example.com",
  "password": "password123"
}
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

**Curl:**
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "user@example.com",
    "password": "password123"
  }'
```

---

### 2. Signup (All Roles)
```bash
POST /api/v1/auth/signup
```

**One API for all user types!** Just change the `role` field.

#### Required Fields (All Roles):
- `firstName` - First name
- `lastName` - Last name
- `email` - Valid email address
- `password` - Minimum 8 characters
- `phoneNumber` - Contact number
- `role` - User type: `CLIENT`, `LAWYER`, or `STUDENT`

#### Optional Fields (All Roles):
- `city` - City name
- `state` - State name
- `country` - Country name
- `address` - Full address
- `zipCode` - Postal code

#### Role-Specific Fields:

**For LAWYER:**
- `barNumber` - Bar registration number
- `specialization` - Legal specialization
- `yearsOfExperience` - Years of practice (Integer)

**For STUDENT:**
- `university` - University name
- `course` - Course name

---

#### Example 1: Client Signup
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Jane",
    "lastName": "Client",
    "email": "client@example.com",
    "password": "ClientPass123!",
    "phoneNumber": "9876543210",
    "role": "CLIENT",
    "city": "Mumbai",
    "state": "Maharashtra"
  }'
```

#### Example 2: Lawyer Signup
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "John",
    "lastName": "Lawyer",
    "email": "lawyer@example.com",
    "password": "LawyerPass123!",
    "phoneNumber": "1234567890",
    "role": "LAWYER",
    "barNumber": "BAR123456",
    "specialization": "Criminal Law",
    "yearsOfExperience": 8,
    "city": "Mumbai",
    "state": "Maharashtra"
  }'
```

#### Example 3: Student Signup
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Alex",
    "lastName": "Student",
    "email": "student@example.com",
    "password": "StudentPass123!",
    "phoneNumber": "5555555555",
    "role": "STUDENT",
    "university": "Harvard Law School",
    "course": "LLB",
    "city": "Cambridge",
    "state": "Massachusetts"
  }'
```

---

## 💬 Threads

Community forum for legal questions.

### 1. Create Thread
```bash
POST /api/v1/threads/save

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
GET /api/v1/threads/get-all

curl -X GET http://localhost:8080/api/v1/threads/get-all
```

### 3. Delete Thread (Method 1)
```bash
DELETE /api/v1/threads/{id}

curl -X DELETE http://localhost:8080/api/v1/threads/1
```

### 4. Delete Thread (Method 2)
```bash
POST /api/v1/threads/delete?id={id}

curl -X POST "http://localhost:8080/api/v1/threads/delete?id=1"
```

---

## 📅 Bookings

Book and manage lawyer appointments.

### 1. Create Booking
```bash
POST /api/bookings
Header: X-User-Id: {clientId}

curl -X POST http://localhost:8080/api/bookings \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 2,
    "consultationType": "VIDEO_CALL",
    "scheduledDate": "2026-02-15T10:00:00",
    "description": "Contract review",
    "location": "Online"
  }'
```

**Consultation Types:** `IN_PERSON`, `VIDEO_CALL`, `PHONE_CALL`

### 2. Get Booking by ID
```bash
GET /api/bookings/{id}

curl -X GET http://localhost:8080/api/bookings/1
```

### 3. Get Client's Bookings
```bash
GET /api/bookings/client/{clientId}

curl -X GET http://localhost:8080/api/bookings/client/1
```

### 4. Get Lawyer's Bookings
```bash
GET /api/bookings/lawyer/{lawyerId}

curl -X GET http://localhost:8080/api/bookings/lawyer/2
```

### 5. Accept Booking
```bash
PUT /api/bookings/{id}/accept

curl -X PUT http://localhost:8080/api/bookings/1/accept
```

### 6. Complete Booking
```bash
PUT /api/bookings/{id}/complete

curl -X PUT http://localhost:8080/api/bookings/1/complete
```

### 7. Cancel Booking
```bash
PUT /api/bookings/{id}/cancel

curl -X PUT http://localhost:8080/api/bookings/1/cancel
```

### 8. Release Contacts
```bash
PUT /api/bookings/{id}/release-contacts
Header: X-User-Role: LAWYER|CLIENT

curl -X PUT http://localhost:8080/api/bookings/1/release-contacts \
  -H 'X-User-Role: LAWYER'
```

**Booking Status Flow:**  
`PENDING` → `ACCEPTED` → `COMPLETED` (or `CANCELLED`)

---

## 👨‍⚖️ Lawyers

Browse, search, and discover lawyers.

### 1. Get All Lawyers
```bash
GET /api/lawyers

curl -X GET http://localhost:8080/api/lawyers
```

### 2. Get Verified Lawyers Only
```bash
GET /api/lawyers/verified

curl -X GET http://localhost:8080/api/lawyers/verified
```

### 3. Get Lawyer by ID
```bash
GET /api/lawyers/{id}

curl -X GET http://localhost:8080/api/lawyers/2
```

### 4. Search Lawyers (Advanced)
```bash
GET /api/lawyers/search?city={city}&state={state}&specialization={spec}&isVerified={bool}

# By city
curl -X GET "http://localhost:8080/api/lawyers/search?city=Mumbai"

# By specialization
curl -X GET "http://localhost:8080/api/lawyers/search?specialization=Criminal%20Law"

# Multiple filters
curl -X GET "http://localhost:8080/api/lawyers/search?city=Mumbai&isVerified=true"
```

### 5. Get Lawyers by City
```bash
GET /api/lawyers/city/{city}

curl -X GET http://localhost:8080/api/lawyers/city/Mumbai
```

### 6. Get Lawyers by Specialization
```bash
GET /api/lawyers/specialization/{specialization}

curl -X GET "http://localhost:8080/api/lawyers/specialization/Criminal%20Law"
```

### 7. Create Lawyer Profile
```bash
POST /api/lawyers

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

### 8. Add Dummy Lawyers (Testing)
```bash
POST /api/lawyers/dummy-data

curl -X POST http://localhost:8080/api/lawyers/dummy-data
```

---

## 👤 Profiles

View and update user profiles.

### 1. Get Current Profile
```bash
GET /api/v1/profile
Header: Authorization: Bearer {token}

curl -X GET http://localhost:8080/api/v1/profile \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN'
```

### 2. Get Profile by User ID (Public)
```bash
GET /api/v1/profile/{userId}

curl -X GET http://localhost:8080/api/v1/profile/1
```

### 3. Complete Profile
```bash
POST /api/v1/profile/complete
Header: Authorization: Bearer {token}

curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "phoneNumber": "1234567890",
    "city": "Mumbai",
    "state": "Maharashtra",
    "bio": "Experienced lawyer"
  }'
```

### 4. Update Profile (Partial)
```bash
PATCH /api/v1/profile
Header: Authorization: Bearer {token}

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

### Client: Sign up → Find Lawyer → Book

```bash
# 1. Signup as CLIENT
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "Client",
    "email": "testclient@example.com",
    "password": "TestPass123!",
    "phoneNumber": "9876543210",
    "role": "CLIENT"
  }'

# 2. Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "testclient@example.com",
    "password": "TestPass123!"
  }'
# Save JWT token from response

# 3. Search verified lawyers in your city
curl -X GET "http://localhost:8080/api/lawyers/search?city=Mumbai&isVerified=true"

# 4. Book a lawyer
curl -X POST http://localhost:8080/api/bookings \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 2,
    "consultationType": "VIDEO_CALL",
    "scheduledDate": "2026-03-01T14:00:00",
    "description": "Need legal advice"
  }'

# 5. Check your bookings
curl -X GET http://localhost:8080/api/bookings/client/1
```

### Lawyer: Sign up → View Bookings → Accept

```bash
# 1. Signup as LAWYER
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "John",
    "lastName": "Attorney",
    "email": "john.attorney@example.com",
    "password": "LawyerPass123!",
    "phoneNumber": "1234567890",
    "role": "LAWYER",
    "barNumber": "BAR2026123",
    "specialization": "Corporate Law"
  }'

# 2. Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "john.attorney@example.com",
    "password": "LawyerPass123!"
  }'

# 3. View my bookings
curl -X GET http://localhost:8080/api/bookings/lawyer/2

# 4. Accept a booking
curl -X PUT http://localhost:8080/api/bookings/1/accept

# 5. Complete booking after consultation
curl -X PUT http://localhost:8080/api/bookings/1/complete
```

---

## 📊 API Summary

| Category | Endpoints | Status |
|----------|-----------|--------|
| Auth | 2 | ✅ Simplified |
| Threads | 4 | ✅ Working |
| Bookings | 8 | ✅ Working |
| Lawyers | 8 | ✅ Working |
| Profiles | 4 | ✅ Working |
| **Total** | **26** | **✅ 100%** |

---

## 📝 Response Format

**Success:**
```json
{
  "status": "SUCCESS",
  "code": 200,
  "message": "Operation successful",
  "data": { /* response data */ }
}
```

**Error:**
```json
{
  "status": "ERROR",
  "code": 400,
  "message": "Error description",
  "data": null
}
```

---

## 🔑 Common Headers

| Header | Used For | Example |
|--------|----------|---------|
| `Content-Type` | All POST/PUT/PATCH | `application/json` |
| `Authorization` | Protected endpoints | `Bearer {token}` |
| `X-User-Id` | Booking creation | `1` |
| `X-User-Role` | Release contacts | `LAWYER` or `CLIENT` |

---

## 🚨 Key Notes

- **Port:** Application runs on `8080`
- **CORS:** Enabled for all origins
- **Date Format:** ISO 8601 - `YYYY-MM-DDTHH:mm:ss`
- **Roles:** `CLIENT`, `LAWYER`, `STUDENT`
- **One Signup API:** Just change the `role` field!

---

**Last Updated:** 2026-01-29  
**Total APIs:** 26 endpoints  
**Application:** LawYou Backend
