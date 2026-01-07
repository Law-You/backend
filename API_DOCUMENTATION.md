# LawYou Booking API Documentation

## Overview
This API provides endpoints for the LawYou platform, allowing clients to post legal cases, lawyers to submit bids, and clients to book lawyers with secure payment processing.

## Base URL
```
http://localhost:8080/api
```

## Authentication
Currently, the API uses header-based authentication:
- `X-User-Id`: User ID (Long)
- `X-User-Role`: User role (CLIENT, LAWYER, STUDENT, ADMIN)

## Database Structure

### Tables Created
1. **lawyou_users** - Stores user information (clients, lawyers, students)
2. **legal_cases** - Stores case postings by clients
3. **bids** - Stores bids submitted by lawyers on cases
4. **bookings** - Stores booking information when client selects a lawyer (bid-based)
5. **consultations** - Stores direct consultation bookings with lawyers
6. **payments** - Stores payment transactions

## API Endpoints

### 1. Case Management

#### Create a Case
**POST** `/api/cases`

**Headers:**
- `X-User-Id`: Client ID

**Request Body:**
```json
{
  "title": "Property Dispute Case",
  "description": "Need help with property boundary dispute",
  "caseType": "PROPERTY",
  "city": "New York",
  "state": "NY",
  "country": "USA",
  "minBudget": 1000.0,
  "maxBudget": 5000.0,
  "isAnonymous": false
}
```

**Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Case created successfully",
  "response": {
    "id": 1,
    "clientId": 1,
    "clientName": "John Doe",
    "title": "Property Dispute Case",
    "description": "Need help with property boundary dispute",
    "caseType": "PROPERTY",
    "city": "New York",
    "state": "NY",
    "country": "USA",
    "minBudget": 1000.0,
    "maxBudget": 5000.0,
    "isOpen": true,
    "isAnonymous": false,
    "bidCount": 0,
    "createdAt": "2025-01-15T10:30:00"
  }
}
```

#### Get All Open Cases
**GET** `/api/cases`

**Query Parameters:**
- `caseType` (optional): Filter by case type (CIVIL, CRIMINAL, FAMILY, CORPORATE, etc.)
- `city` (optional): Filter by city

**Example:**
```
GET /api/cases?caseType=PROPERTY&city=New York
```

#### Get Case by ID
**GET** `/api/cases/{caseId}`

#### Get Cases by Client
**GET** `/api/cases/client/{clientId}`

---

### 2. Bid Management

#### Create a Bid
**POST** `/api/bids`

**Headers:**
- `X-User-Id`: Lawyer ID

**Request Body:**
```json
{
  "caseId": 1,
  "amount": 3000.0,
  "proposal": "I have 10 years of experience in property law...",
  "estimatedDuration": "2-3 months"
}
```

**Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Bid created successfully",
  "response": {
    "id": 1,
    "caseId": 1,
    "caseTitle": "Property Dispute Case",
    "lawyerId": 2,
    "lawyerName": "Jane Smith",
    "lawyerEmail": "jane@lawyer.com",
    "amount": 3000.0,
    "proposal": "I have 10 years of experience...",
    "estimatedDuration": "2-3 months",
    "status": "PENDING",
    "createdAt": "2025-01-15T11:00:00"
  }
}
```

#### Get Bids by Case
**GET** `/api/bids/case/{caseId}`

#### Get Bids by Lawyer
**GET** `/api/bids/lawyer/{lawyerId}`

#### Get Bid by ID
**GET** `/api/bids/{bidId}`

#### Withdraw Bid
**PUT** `/api/bids/{bidId}/withdraw`

**Headers:**
- `X-User-Id`: Lawyer ID

---

### 3. Booking Management

#### Create a Booking
**POST** `/api/bookings`

**Headers:**
- `X-User-Id`: Client ID

**Request Body:**
```json
{
  "caseId": 1,
  "bidId": 1,
  "scheduledDate": "2025-02-01T14:00:00",
  "meetingLocation": "123 Main St, New York, NY"
}
```

**Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Booking created successfully",
  "response": {
    "id": 1,
    "caseId": 1,
    "caseTitle": "Property Dispute Case",
    "clientId": 1,
    "clientName": "John Doe",
    "lawyerId": 2,
    "lawyerName": "Jane Smith",
    "amount": 3000.0,
    "serviceFee": 300.0,
    "lawyerAmount": 2700.0,
    "status": "PENDING",
    "scheduledDate": "2025-02-01T14:00:00",
    "meetingLocation": "123 Main St, New York, NY",
    "clientContactReleased": false,
    "lawyerContactReleased": false,
    "createdAt": "2025-01-15T12:00:00",
    "paymentInfo": null
  }
}
```

#### Get Booking by ID
**GET** `/api/bookings/{bookingId}`

#### Get Bookings by Client
**GET** `/api/bookings/client/{clientId}`

#### Get Bookings by Lawyer
**GET** `/api/bookings/lawyer/{lawyerId}`

#### Accept Booking
**PUT** `/api/bookings/{bookingId}/accept`

#### Complete Booking
**PUT** `/api/bookings/{bookingId}/complete`

#### Cancel Booking
**PUT** `/api/bookings/{bookingId}/cancel`

#### Release Contacts
**PUT** `/api/bookings/{bookingId}/release-contacts`

**Headers:**
- `X-User-Role`: CLIENT or LAWYER

---

### 4. Lawyer Discovery

#### Get All Available Lawyers
**GET** `/api/lawyers`

Returns all active lawyers in the market.

**Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Lawyers retrieved successfully",
  "response": [
    {
      "id": 2,
      "email": "jane@lawyer.com",
      "firstName": "Jane",
      "lastName": "Smith",
      "phoneNumber": "+1234567890",
      "city": "New York",
      "state": "NY",
      "country": "USA",
      "address": "123 Law Street",
      "barNumber": "BAR123456",
      "specialization": "Family Law, Property Law",
      "isVerified": true,
      "rating": 4.5,
      "totalCases": 25,
      "isActive": true,
      "fullName": "Jane Smith",
      "location": "New York, NY, USA"
    }
  ]
}
```

#### Get Verified Lawyers
**GET** `/api/lawyers/verified`

Returns only verified lawyers.

#### Get Lawyer by ID
**GET** `/api/lawyers/{lawyerId}`

Returns detailed information about a specific lawyer.

#### Search Lawyers
**GET** `/api/lawyers/search?city=...&state=...&specialization=...&isVerified=...`

**Query Parameters:**
- `city` (optional): Filter by city
- `state` (optional): Filter by state
- `specialization` (optional): Filter by specialization (partial match)
- `isVerified` (optional): Filter by verification status (true/false)

**Example:**
```
GET /api/lawyers/search?city=New York&specialization=family&isVerified=true
```

#### Get Lawyers by City
**GET** `/api/lawyers/city/{city}`

Returns all lawyers in a specific city.

#### Get Lawyers by Specialization
**GET** `/api/lawyers/specialization/{specialization}`

Returns all lawyers with a specific specialization.

---

### 5. Direct Consultation Booking

#### Book a Consultation
**POST** `/api/consultations`

Book a direct consultation with a lawyer without posting a case or waiting for bids.

**Headers:**
- `X-User-Id`: Client ID

**Request Body:**
```json
{
  "lawyerId": 2,
  "consultationType": "VIDEO_CALL",
  "amount": 200.0,
  "scheduledDate": "2025-02-01T14:00:00",
  "durationMinutes": 60,
  "meetingLocation": null,
  "clientNotes": "Need consultation about property dispute"
}
```

**Consultation Types:**
- `VIDEO_CALL` - Video consultation
- `PHONE_CALL` - Phone consultation
- `IN_PERSON` - In-person meeting
- `CHAT` - Text-based chat consultation

**Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Consultation booked successfully",
  "response": {
    "id": 1,
    "clientId": 1,
    "clientName": "John Doe",
    "clientEmail": null,
    "clientPhone": null,
    "lawyerId": 2,
    "lawyerName": "Jane Smith",
    "lawyerEmail": null,
    "lawyerPhone": null,
    "lawyerSpecialization": "Family Law, Property Law",
    "consultationType": "VIDEO_CALL",
    "amount": 200.0,
    "serviceFee": 20.0,
    "lawyerAmount": 180.0,
    "status": "PENDING",
    "scheduledDate": "2025-02-01T14:00:00",
    "durationMinutes": 60,
    "meetingLocation": null,
    "meetingLink": null,
    "clientNotes": "Need consultation about property dispute",
    "lawyerNotes": null,
    "clientContactReleased": false,
    "lawyerContactReleased": false,
    "createdAt": "2025-01-15T10:00:00",
    "completedAt": null,
    "paymentInfo": null
  }
}
```

#### Get Consultation by ID
**GET** `/api/consultations/{consultationId}`

#### Get Consultations by Client
**GET** `/api/consultations/client/{clientId}`

#### Get Consultations by Lawyer
**GET** `/api/consultations/lawyer/{lawyerId}`

#### Accept Consultation
**PUT** `/api/consultations/{consultationId}/accept`

Lawyer accepts the consultation request.

#### Complete Consultation
**PUT** `/api/consultations/{consultationId}/complete?lawyerNotes=...`

Mark consultation as completed with optional lawyer notes.

**Query Parameters:**
- `lawyerNotes` (optional): Notes from lawyer about the consultation

#### Cancel Consultation
**PUT** `/api/consultations/{consultationId}/cancel`

Cancel a consultation booking.

#### Release Contacts
**PUT** `/api/consultations/{consultationId}/release-contacts`

Release contact information between client and lawyer.

**Headers:**
- `X-User-Role`: CLIENT or LAWYER

#### Update Meeting Link
**PUT** `/api/consultations/{consultationId}/meeting-link?meetingLink=...`

Add or update video/phone meeting link for the consultation.

**Query Parameters:**
- `meetingLink`: The meeting URL (e.g., Zoom link, Google Meet link)

---

### 6. Payment Management

#### Process Payment
**POST** `/api/payments`

**Request Body:**
```json
{
  "bookingId": 1,
  "paymentMethod": "CREDIT_CARD",
  "paymentGateway": "STRIPE"
}
```

**Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Payment processed successfully",
  "response": {
    "id": 1,
    "booking": {...},
    "amount": 3000.0,
    "serviceFee": 300.0,
    "lawyerAmount": 2700.0,
    "commissionPercentage": 10.0,
    "status": "COMPLETED",
    "paymentMethod": "CREDIT_CARD",
    "transactionId": "TXN-ABC12345",
    "paymentGateway": "STRIPE",
    "paidAt": "2025-01-15T12:30:00",
    "createdAt": "2025-01-15T12:30:00"
  }
}
```

#### Get Payment by Booking
**GET** `/api/payments/booking/{bookingId}`

#### Get Payment by Transaction ID
**GET** `/api/payments/transaction/{transactionId}`

#### Update Payment Status
**PUT** `/api/payments/{paymentId}/status?status=COMPLETED`

---

## Enums

### CaseType
- `CIVIL`
- `CRIMINAL`
- `FAMILY`
- `CORPORATE`
- `PROPERTY`
- `LABOR`
- `TAX`
- `INTELLECTUAL_PROPERTY`
- `OTHER`

### BookingStatus
- `PENDING`
- `ACCEPTED`
- `REJECTED`
- `COMPLETED`
- `CANCELLED`

### PaymentStatus
- `PENDING`
- `PROCESSING`
- `COMPLETED`
- `FAILED`
- `REFUNDED`

### BidStatus
- `PENDING`
- `ACCEPTED`
- `REJECTED`
- `WITHDRAWN`

### UserRole
- `CLIENT`
- `LAWYER`
- `STUDENT`
- `ADMIN`

---

## Business Logic

### Two Ways to Hire a Lawyer

#### Option 1: Case-Based Booking (Competitive Bidding)
1. **Client posts a case** → Case is created and marked as open
2. **Lawyers view cases** → Lawyers can see open cases matching their location/specialization
3. **Lawyers submit bids** → Lawyers submit bids with amount and proposal
4. **Client compares bids** → Client views all bids for their case
5. **Client creates booking** → Client selects a bid and creates a booking
6. **Payment processing** → Client makes payment through LawYou
7. **Contact release** → After payment, contacts are released to both parties
8. **Case completion** → Booking is marked as completed

#### Option 2: Direct Consultation Booking (Immediate)
1. **Client browses lawyers** → Client views available lawyers with filters (city, specialization, rating)
2. **Client selects lawyer** → Client chooses a lawyer from the list
3. **Client books consultation** → Client directly books a consultation with selected lawyer
4. **Payment processing** → Client makes payment for the consultation
5. **Lawyer accepts** → Lawyer accepts or rejects the consultation
6. **Contact release** → After payment, contacts are released to both parties
7. **Meeting setup** → Lawyer provides meeting link (for video/phone calls)
8. **Consultation completion** → Consultation is marked as completed

### Commission Calculation
- LawYou charges a **10% commission** on each booking
- Example: If bid amount is $3000:
  - Service Fee (10%): $300
  - Lawyer Amount: $2700

### Case Closure
- When a booking is created, the case is automatically closed
- If booking is cancelled, the case is reopened

---

## Error Responses

All error responses follow this format:
```json
{
  "status": "ERROR",
  "statusCode": 400,
  "message": "Error message here",
  "response": null
}
```

Common HTTP Status Codes:
- `200` - Success
- `400` - Bad Request
- `404` - Not Found
- `500` - Internal Server Error

---

## Example Workflows

### Workflow 1: Case-Based Booking (Competitive Bidding)

1. **Client creates a case:**
```bash
POST /api/cases
Headers: X-User-Id: 1
Body: {
  "title": "Divorce Case",
  "description": "Need divorce lawyer",
  "caseType": "FAMILY",
  "city": "Los Angeles",
  "state": "CA",
  "country": "USA",
  "minBudget": 2000.0,
  "maxBudget": 8000.0
}
```

2. **Lawyer submits a bid:**
```bash
POST /api/bids
Headers: X-User-Id: 2
Body: {
  "caseId": 1,
  "amount": 5000.0,
  "proposal": "I specialize in family law...",
  "estimatedDuration": "3-4 months"
}
```

3. **Client creates booking:**
```bash
POST /api/bookings
Headers: X-User-Id: 1
Body: {
  "caseId": 1,
  "bidId": 1,
  "scheduledDate": "2025-02-15T10:00:00",
  "meetingLocation": "Law Office, LA"
}
```

4. **Client processes payment:**
```bash
POST /api/payments
Body: {
  "bookingId": 1,
  "paymentMethod": "CREDIT_CARD",
  "paymentGateway": "STRIPE"
}
```

5. **Release contacts:**
```bash
PUT /api/bookings/1/release-contacts
Headers: X-User-Role: CLIENT
```

---

### Workflow 2: Direct Consultation Booking (Quick Hire)

1. **Client searches for lawyers:**
```bash
GET /api/lawyers/search?city=New York&specialization=family&isVerified=true
```

2. **Client views lawyer details:**
```bash
GET /api/lawyers/2
```

3. **Client books consultation:**
```bash
POST /api/consultations
Headers: X-User-Id: 1
Body: {
  "lawyerId": 2,
  "consultationType": "VIDEO_CALL",
  "amount": 200.0,
  "scheduledDate": "2025-02-01T14:00:00",
  "durationMinutes": 60,
  "clientNotes": "Need urgent consultation about divorce"
}
```

4. **Lawyer accepts consultation:**
```bash
PUT /api/consultations/1/accept
```

5. **Lawyer adds meeting link:**
```bash
PUT /api/consultations/1/meeting-link?meetingLink=https://zoom.us/j/123456789
```

6. **After consultation, lawyer marks complete:**
```bash
PUT /api/consultations/1/complete?lawyerNotes=Discussed divorce process and next steps
```

---

## Notes

- All timestamps are in ISO 8601 format
- The API uses MySQL database (configured in application.properties)
- Commission percentage is set to 10% (configurable in BookingService and ConsultationService)
- Payment processing is currently simulated (integrate with actual payment gateway for production)
- Location-based filtering is available for cases and lawyers
- Anonymous case posting is supported for client privacy
- Two booking methods available:
  - **Case-based booking**: Post a case, receive competitive bids, choose best lawyer
  - **Direct consultation**: Browse lawyers, book consultation immediately
- Consultations support multiple formats: VIDEO_CALL, PHONE_CALL, IN_PERSON, CHAT

