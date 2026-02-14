# 🚀 Complete API Reference - CURL Commands

**Base URL:** `http://localhost:8080`

---

## 📋 Table of Contents

1. [Authentication APIs](#authentication-apis)
2. [Thread APIs](#thread-apis)
3. [Booking APIs](#booking-apis)
4. [Consultation APIs](#consultation-apis)
5. [Lawyer APIs](#lawyer-apis)
6. [Payment APIs](#payment-apis)
7. [Profile APIs](#profile-apis)
8. [User APIs](#user-apis)
9. [Employee APIs](#employee-apis)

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
    "yearsOfExperience": 5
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
    "scheduledDate": "2026-02-01T10:00:00",
    "description": "Need consultation for contract review"
  }'
```

### 2. Get Booking by ID
```bash
curl -X GET http://localhost:8080/api/bookings/1
```

### 3. Get Bookings by Client
```bash
curl -X GET http://localhost:8080/api/bookings/client/1
```

### 4. Get Bookings by Lawyer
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

## 👨‍⚖️ Consultation APIs

**Base Path:** `/api/consultations`

### 1. Create Consultation
```bash
curl -X POST http://localhost:8080/api/consultations \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 2,
    "consultationType": "VIDEO_CALL",
    "scheduledDate": "2026-02-05T14:00:00",
    "description": "Legal advice on business incorporation",
    "duration": 60
  }'
```

### 2. Get Consultation by ID
```bash
curl -X GET http://localhost:8080/api/consultations/1
```

### 3. Get Consultations by Client
```bash
curl -X GET http://localhost:8080/api/consultations/client/1
```

### 4. Get Consultations by Lawyer
```bash
curl -X GET http://localhost:8080/api/consultations/lawyer/2
```

### 5. Accept Consultation
```bash
curl -X PUT http://localhost:8080/api/consultations/1/accept
```

### 6. Complete Consultation
```bash
curl -X PUT "http://localhost:8080/api/consultations/1/complete?lawyerNotes=Session completed successfully"
```

### 7. Cancel Consultation
```bash
curl -X PUT http://localhost:8080/api/consultations/1/cancel
```

### 8. Release Contacts
```bash
curl -X PUT http://localhost:8080/api/consultations/1/release-contacts \
  -H 'X-User-Role: CLIENT'
```

### 9. Update Meeting Link
```bash
curl -X PUT "http://localhost:8080/api/consultations/1/meeting-link?meetingLink=https://meet.google.com/abc-defg-hij"
```

---

## 👨‍💼 Lawyer APIs

**Base Path:** `/api/lawyers`

### 1. Get All Lawyers
```bash
curl -X GET http://localhost:8080/api/lawyers
```

### 2. Get Verified Lawyers Only
```bash
curl -X GET http://localhost:8080/api/lawyers/verified
```

### 3. Get Lawyer by ID
```bash
curl -X GET http://localhost:8080/api/lawyers/2
```

### 4. Search Lawyers with Filters
```bash
# Search by city
curl -X GET "http://localhost:8080/api/lawyers/search?city=Mumbai"

# Search by specialization
curl -X GET "http://localhost:8080/api/lawyers/search?specialization=Criminal Law"

# Search verified lawyers in a city
curl -X GET "http://localhost:8080/api/lawyers/search?city=Delhi&isVerified=true"

# Multiple filters
curl -X GET "http://localhost:8080/api/lawyers/search?city=Bangalore&state=Karnataka&specialization=Corporate Law&isVerified=true"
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
    "consultationFee": 2500,
    "isVerified": false
  }'
```

### 8. Add Dummy Lawyers (Testing)
```bash
curl -X POST http://localhost:8080/api/lawyers/dummy-data
```

---

## 💳 Payment APIs

**Base Path:** `/api/payments`

### 1. Process Payment
```bash
curl -X POST http://localhost:8080/api/payments \
  -H 'Content-Type: application/json' \
  -d '{
    "bookingId": 1,
    "amount": 2500.00,
    "paymentMethod": "CREDIT_CARD",
    "transactionId": "TXN123456789"
  }'
```

### 2. Get Payment by Booking ID
```bash
curl -X GET http://localhost:8080/api/payments/booking/1
```

### 3. Get Payment by Transaction ID
```bash
curl -X GET http://localhost:8080/api/payments/transaction/TXN123456789
```

### 4. Update Payment Status
```bash
curl -X PUT "http://localhost:8080/api/payments/1/status?status=COMPLETED"
```

**Available Payment Statuses:**
- `PENDING`
- `COMPLETED`
- `FAILED`
- `REFUNDED`

---

## 👤 Profile APIs

**Base Path:** `/api/v1/profile`

**Note:** Most profile endpoints require authentication (JWT token in Authorization header)

### 1. Get Current User Profile (Authenticated)
```bash
curl -X GET http://localhost:8080/api/v1/profile \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN'
```

### 2. Get Profile by User ID (Public)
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
    "bio": "Experienced lawyer specializing in corporate law"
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

## 👥 User APIs

**Base Path:** `/api/v1/user`

### 1. Create User
```bash
curl -X POST http://localhost:8080/api/v1/user/add \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "newuser@example.com",
    "password": "password123",
    "name": "New User",
    "role": "CLIENT"
  }'
```

### 2. Change Password
```bash
curl -X POST http://localhost:8080/api/v1/user/change/password \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "user@example.com",
    "oldPassword": "oldPassword123",
    "newPassword": "newPassword456"
  }'
```

---

## 👔 Employee APIs

**Base Path:** `/api/employee`

### 1. Add Employee
```bash
curl -X POST http://localhost:8080/api/employee/add \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "John Employee",
    "email": "employee@example.com",
    "designation": "Manager",
    "department": "Legal"
  }'
```

---

## 📝 Common Response Format

All APIs follow this response structure:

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
  "message": "Error description",
  "data": null
}
```

---

## 🔑 Headers Reference

### Common Headers

| Header | Description | Example |
|--------|-------------|---------|
| `Content-Type` | Request body format | `application/json` |
| `Authorization` | JWT token (for protected routes) | `Bearer eyJhbGc...` |
| `X-User-Id` | User ID (for booking/consultation) | `1` |
| `X-User-Role` | User role (for some operations) | `LAWYER`, `CLIENT` |

---

## 🧪 Testing Flow Example

### Complete User Journey

```bash
# 1. Signup as Client
curl -X POST http://localhost:8080/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "client@test.com",
    "password": "test123",
    "name": "Test Client",
    "phoneNumber": "9876543210"
  }'

# 2. Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "client@test.com",
    "password": "test123"
  }'
# Save the JWT token from response

# 3. Get All Lawyers
curl -X GET http://localhost:8080/api/lawyers

# 4. Create a Booking
curl -X POST http://localhost:8080/api/bookings \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 2,
    "consultationType": "VIDEO_CALL",
    "scheduledDate": "2026-02-10T15:00:00",
    "description": "Legal consultation needed"
  }'

# 5. Get My Bookings
curl -X GET http://localhost:8080/api/bookings/client/1

# 6. Create a Thread
curl -X POST http://localhost:8080/api/v1/threads/save \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": 1,
    "description": "Legal question about property",
    "tags": "property,legal"
  }'

# 7. Get All Threads
curl -X GET http://localhost:8080/api/v1/threads/get-all
```

---

## 🎯 Quick Reference by Use Case

### For Clients
- Signup: `/api/v1/auth/signup/client`
- Login: `/api/v1/auth/login`
- Find Lawyers: `/api/lawyers/search`
- Book Consultation: `/api/bookings`
- My Bookings: `/api/bookings/client/{clientId}`
- Create Thread: `/api/v1/threads/save`

### For Lawyers
- Signup: `/api/v1/auth/signup/lawyer`
- Login: `/api/v1/auth/login`
- My Bookings: `/api/bookings/lawyer/{lawyerId}`
- Accept Booking: `/api/bookings/{bookingId}/accept`
- Complete Booking: `/api/bookings/{bookingId}/complete`

### For Admins
- Add Dummy Lawyers: `/api/lawyers/dummy-data`
- Add Employee: `/api/employee/add`

---

## 🚨 Important Notes

1. **Port:** Application runs on **port 8080** (configured in application.properties)
2. **CORS:** Enabled for all origins (`*`)
3. **Authentication:** Some endpoints require JWT token in Authorization header
4. **Date Format:** Use ISO 8601 format: `YYYY-MM-DDTHH:mm:ss` (e.g., `2026-02-01T10:00:00`)
5. **Boolean Values:** Use `true` or `false` (lowercase)

---

## 📚 Additional Resources

- Threads API Documentation: `THREADS_API_DOCUMENTATION.md`
- Application Properties: `src/main/resources/application.properties`
- Database: AWS RDS MySQL (eu-north-1)

---

**Generated:** 2026-01-29  
**Version:** 1.0  
**Application:** LawYou Backend Dashboard
