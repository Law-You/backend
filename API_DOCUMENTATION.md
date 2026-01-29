# LawYou Lawyer Booking API Documentation

## Overview
LawYou is a lawyer visibility and booking platform - similar to a food ordering service, but for legal services. Users can browse available lawyers, view their profiles, and book them directly to purchase their contact information. The platform facilitates secure payments and contact release between clients and lawyers.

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
2. **bookings** - Stores booking information when client books a lawyer (purchases contact)
3. **consultations** - Stores direct consultation bookings with lawyers
4. **payments** - Stores payment transactions

## API Endpoints

### 1. Lawyer Discovery & Search

#### Get All Available Lawyers
**GET** `/api/lawyers`

Returns all active lawyers in the platform.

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
      "isActive": true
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

### 2. Booking Management (Purchase Lawyer Contact)

#### Create a Booking
**POST** `/api/bookings`

Book a lawyer to purchase their contact information. This is the primary way clients connect with lawyers.

**Headers:**
- `X-User-Id`: Client ID

**Request Body:**
```json
{
  "lawyerId": 2,
  "amount": 50.0,
  "scheduledDate": "2025-02-01T14:00:00",
  "meetingLocation": "123 Main St, New York, NY",
  "notes": "Interested in family law consultation"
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
    "clientId": 1,
    "clientName": "John Doe",
    "lawyerId": 2,
    "lawyerName": "Jane Smith",
    "lawyerEmail": null,
    "lawyerPhone": null,
    "lawyerSpecialization": "Family Law, Property Law",
    "amount": 50.0,
    "serviceFee": 5.0,
    "lawyerAmount": 45.0,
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

Returns all bookings made by a specific client.

#### Get Bookings by Lawyer
**GET** `/api/bookings/lawyer/{lawyerId}`

Returns all bookings received by a specific lawyer.

#### Accept Booking
**PUT** `/api/bookings/{bookingId}/accept`

Lawyer accepts the booking request.

#### Complete Booking
**PUT** `/api/bookings/{bookingId}/complete`

Mark booking as completed.

#### Cancel Booking
**PUT** `/api/bookings/{bookingId}/cancel`

Cancel a booking.

#### Release Contacts
**PUT** `/api/bookings/{bookingId}/release-contacts`

Release contact information between client and lawyer. This happens after payment is completed.

**Headers:**
- `X-User-Role`: CLIENT or LAWYER

**Note:** After payment is completed, contact information (email, phone) becomes available in the booking response.

---

### 3. Direct Consultation Booking

#### Book a Consultation
**POST** `/api/consultations`

Book a direct consultation with a lawyer (video call, phone call, in-person, or chat).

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
    "lawyerId": 2,
    "lawyerName": "Jane Smith",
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

### 4. Payment Management

#### Process Payment
**POST** `/api/payments`

Process payment for a booking or consultation.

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
    "amount": 50.0,
    "serviceFee": 5.0,
    "lawyerAmount": 45.0,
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

### BookingStatus
- `PENDING` - Booking created, awaiting payment
- `ACCEPTED` - Payment completed, booking accepted
- `REJECTED` - Booking rejected
- `COMPLETED` - Service completed
- `CANCELLED` - Booking cancelled

### PaymentStatus
- `PENDING` - Payment initiated, awaiting processing
- `PROCESSING` - Payment being processed by gateway
- `COMPLETED` - Payment successfully completed
- `FAILED` - Payment failed
- `REFUNDED` - Payment refunded

### UserRole
- `CLIENT` - Users who need legal services
- `LAWYER` - Users who provide legal services
- `STUDENT` - Users learning from the platform
- `ADMIN` - Platform administrators

---

## Business Logic

### How It Works (Like Food Ordering Service)

1. **Browse Lawyers** → Clients browse available lawyers (like browsing restaurants)
2. **View Lawyer Profile** → Client views lawyer details, specialization, ratings (like viewing restaurant menu)
3. **Book Lawyer** → Client books lawyer and pays fee (like placing an order)
4. **Payment Processing** → Client makes payment through LawYou
5. **Contact Release** → After payment, lawyer contact information is released to client (like getting delivery address)
6. **Service Completion** → Booking is marked as completed

### Commission Calculation
- LawYou charges a **10% commission** on each booking
- Example: If booking amount is $50:
  - Service Fee (10%): $5
  - Lawyer Amount: $45

### Contact Release
- Contact information (email, phone) is only released after payment is completed
- This ensures secure transactions and prevents abuse
- Both client and lawyer contact info can be released based on payment status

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

### Workflow 1: Book a Lawyer (Purchase Contact)

1. **Client searches for lawyers:**
```bash
GET /api/lawyers/search?city=New York&specialization=family&isVerified=true
```

2. **Client views lawyer details:**
```bash
GET /api/lawyers/2
```

3. **Client books lawyer:**
```bash
POST /api/bookings
Headers: X-User-Id: 1
Body: {
  "lawyerId": 2,
  "amount": 50.0,
  "scheduledDate": "2025-02-01T14:00:00",
  "meetingLocation": "123 Main St, New York, NY",
  "notes": "Need family law consultation"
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

6. **Client now has lawyer contact info:**
```bash
GET /api/bookings/1
# Response now includes lawyerEmail and lawyerPhone
```

---

### Workflow 2: Direct Consultation Booking

1. **Client searches for lawyers:**
```bash
GET /api/lawyers/search?city=New York&specialization=property&isVerified=true
```

2. **Client books consultation:**
```bash
POST /api/consultations
Headers: X-User-Id: 1
Body: {
  "lawyerId": 2,
  "consultationType": "VIDEO_CALL",
  "amount": 200.0,
  "scheduledDate": "2025-02-01T14:00:00",
  "durationMinutes": 60,
  "clientNotes": "Need urgent consultation about property dispute"
}
```

3. **Lawyer accepts consultation:**
```bash
PUT /api/consultations/1/accept
```

4. **Lawyer adds meeting link:**
```bash
PUT /api/consultations/1/meeting-link?meetingLink=https://zoom.us/j/123456789
```

5. **After consultation, lawyer marks complete:**
```bash
PUT /api/consultations/1/complete?lawyerNotes=Discussed property dispute and next steps
```

---

## Notes

- All timestamps are in ISO 8601 format
- The API uses MySQL database (configured in application.properties)
- Commission percentage is set to 10% (configurable in BookingService and ConsultationService)
- Payment processing is currently simulated (integrate with actual payment gateway for production)
- Location-based filtering is available for lawyers
- Two booking methods available:
  - **Direct Booking**: Browse lawyers, book directly, purchase contact information
  - **Consultation Booking**: Book a consultation (video/phone/in-person/chat) with a lawyer
- Contact information is only released after successful payment
- This is a lawyer visibility service - similar to how food ordering apps show restaurants
