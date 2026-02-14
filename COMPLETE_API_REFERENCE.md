# 🚀 Complete API Reference - LawYou Platform

## 📍 Base URL
```
http://localhost:2001
```

---

## 🔐 AUTHENTICATION APIs

### **1. Login**
```bash
POST /api/v1/auth/login
```
**Request:**
```json
{
  "email": "user@example.com",
  "password": "Password@123"
}
```

### **2. Client Signup**
```bash
POST /api/v1/auth/signup/client
```
**Request (5 fields):**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com",
  "password": "Client@123",
  "phoneNumber": "+919999999999"
}
```

### **3. Lawyer Signup**
```bash
POST /api/v1/auth/signup/lawyer
```
**Request (7 fields):**
```json
{
  "firstName": "Sarah",
  "lastName": "Patel",
  "email": "sarah@lawfirm.com",
  "password": "Lawyer@123",
  "phoneNumber": "+919876543210",
  "barNumber": "MH/12345/2020",
  "specialization": "Corporate Law"
}
```

### **4. Student Signup**
```bash
POST /api/v1/auth/signup/student
```

### **5. Generic Signup**
```bash
POST /api/v1/auth/signup
```

---

## 👤 PROFILE APIs

### **6. Get My Profile**
```bash
GET /api/v1/profile
Authorization: Bearer <JWT_TOKEN>
```

### **7. Complete Profile**
```bash
PUT /api/v1/profile/complete
Authorization: Bearer <JWT_TOKEN>
```
**Request:**
```json
{
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India"
}
```

### **8. Update Profile**
```bash
PATCH /api/v1/profile
Authorization: Bearer <JWT_TOKEN>
```

### **9. Get Profile by ID**
```bash
GET /api/v1/profile/{userId}
```

---

## ⚖️ LAWYER APIs

### **10. Get All Lawyers**
```bash
GET /api/lawyers
```

### **11. Get Verified Lawyers**
```bash
GET /api/lawyers/verified
```

### **12. Get Lawyer by ID**
```bash
GET /api/lawyers/{id}
```

### **13. Search Lawyers**
```bash
GET /api/lawyers/search?keyword=corporate
```

### **14. Lawyers by City**
```bash
GET /api/lawyers/city/{city}
```

### **15. Lawyers by Specialization**
```bash
GET /api/lawyers/specialization/{specialization}
```

---

## 📅 BOOKING APIs

### **16. Create Booking**
```bash
POST /api/bookings
```
**Request:**
```json
{
  "lawyerId": 5,
  "amount": 5000.00,
  "scheduledDate": "2026-02-01T10:00:00",
  "meetingLocation": "Office"
}
```

### **17. Get Booking by ID**
```bash
GET /api/bookings/{bookingId}
```

### **18. Client's Bookings**
```bash
GET /api/bookings/client/{clientId}
```

### **19. Lawyer's Bookings**
```bash
GET /api/bookings/lawyer/{lawyerId}
```

### **20. Accept Booking**
```bash
PUT /api/bookings/{bookingId}/accept
```

### **21. Complete Booking**
```bash
PUT /api/bookings/{bookingId}/complete
```

### **22. Cancel Booking**
```bash
PUT /api/bookings/{bookingId}/cancel
```

### **23. Release Contacts**
```bash
PUT /api/bookings/{bookingId}/release-contacts
```

---

## 💬 CONSULTATION APIs

### **24. Create Consultation**
```bash
POST /api/consultations
```
**Request:**
```json
{
  "lawyerId": 5,
  "consultationType": "VIDEO_CALL",
  "amount": 2000.00,
  "scheduledDate": "2026-02-01T14:00:00",
  "durationMinutes": 60,
  "clientNotes": "Need advice on contract"
}
```

### **25. Get Consultation by ID**
```bash
GET /api/consultations/{consultationId}
```

### **26. Client's Consultations**
```bash
GET /api/consultations/client/{clientId}
```

### **27. Lawyer's Consultations**
```bash
GET /api/consultations/lawyer/{lawyerId}
```

### **28. Accept Consultation**
```bash
PUT /api/consultations/{consultationId}/accept
```

### **29. Complete Consultation**
```bash
PUT /api/consultations/{consultationId}/complete
```
**Request:**
```json
{
  "lawyerNotes": "Consultation completed successfully"
}
```

### **30. Cancel Consultation**
```bash
PUT /api/consultations/{consultationId}/cancel
```

### **31. Release Contacts**
```bash
PUT /api/consultations/{consultationId}/release-contacts
```

### **32. Update Meeting Link**
```bash
PUT /api/consultations/{consultationId}/meeting-link
```
**Request:**
```json
{
  "meetingLink": "https://meet.google.com/abc-defg-hij"
}
```

---

## 💳 PAYMENT APIs

### **33. Process Payment**
```bash
POST /api/payments
```
**Request:**
```json
{
  "bookingId": 1,
  "paymentMethod": "UPI",
  "paymentGateway": "RAZORPAY"
}
```

### **34. Get Payment by Booking**
```bash
GET /api/payments/booking/{bookingId}
```

### **35. Get Payment by Transaction ID**
```bash
GET /api/payments/transaction/{transactionId}
```

### **36. Update Payment Status**
```bash
PUT /api/payments/{paymentId}/status
```
**Request:**
```json
{
  "status": "COMPLETED"
}
```

---

## 📝 THREADS APIs

### **37. Save Thread**
```bash
POST /api/v1/threads/save
```

### **38. Get All Threads**
```bash
GET /api/v1/threads/get-all
```

---

## 👔 EMPLOYEE APIs

### **39. Add Employee**
```bash
POST /api/employee/add
```

---

## 🧪 Quick Test Script

```bash
#!/bin/bash
BASE_URL="http://localhost:2001"

# 1. Register Client
echo "1. Client Signup..."
curl -X POST $BASE_URL/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "User",
    "email": "test@example.com",
    "password": "Test@123",
    "phoneNumber": "+919999999999"
  }'

# 2. Login
echo -e "\n\n2. Login..."
LOGIN=$(curl -s -X POST $BASE_URL/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test@example.com",
    "password": "Test@123"
  }')

echo "$LOGIN"

# Extract token and userId
TOKEN=$(echo $LOGIN | jq -r '.response.authMetaData.jwtToken')
USER_ID=$(echo $LOGIN | jq -r '.response.userId')

# 3. Get Profile
echo -e "\n\n3. Get Profile..."
curl -X GET $BASE_URL/api/v1/profile \
  -H "Authorization: Bearer $TOKEN"

# 4. Get All Lawyers
echo -e "\n\n4. Get Lawyers..."
curl -X GET $BASE_URL/api/lawyers

# 5. Create Booking
echo -e "\n\n5. Create Booking..."
curl -X POST $BASE_URL/api/bookings \
  -H 'Content-Type: application/json' \
  -H "X-User-Id: $USER_ID" \
  -d '{
    "lawyerId": 1,
    "amount": 5000.00,
    "scheduledDate": "2026-02-01T10:00:00",
    "meetingLocation": "Office"
  }'

echo -e "\n\nDone! ✅"
```

---

## 📋 Status Enums

### **Booking Status:**
- `PENDING` - Waiting for lawyer acceptance
- `ACCEPTED` - Lawyer accepted
- `COMPLETED` - Service completed
- `CANCELLED` - Cancelled by either party

### **Payment Status:**
- `PROCESSING` - Payment in progress
- `COMPLETED` - Payment successful
- `FAILED` - Payment failed
- `REFUNDED` - Payment refunded

### **User Roles:**
- `CLIENT` - End users
- `LAWYER` - Legal professionals
- `STUDENT` - Law students
- `EMPLOYEE` - Internal staff
- `ADMIN` - System administrators

### **Consultation Types:**
- `VIDEO_CALL` - Video consultation
- `PHONE_CALL` - Phone consultation
- `IN_PERSON` - In-person meeting
- `CHAT` - Text chat consultation

---

**All 39 APIs documented and ready to use!** 🚀
