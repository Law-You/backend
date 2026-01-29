# LawYou API Testing Guide

This guide provides instructions for testing all APIs in the LawYou Backend application.

## Base URL
```
http://localhost:2001
```

## New Lawyer APIs

### 1. Add Dummy Lawyers (Quick Setup)
This endpoint creates 10 pre-configured test lawyers in the database.

**Endpoint:** `POST /api/lawyers/dummy-data`

**cURL:**
```bash
curl -X POST http://localhost:2001/api/lawyers/dummy-data \
  -H 'Content-Type: application/json'
```

**Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Dummy lawyers added successfully. Total added: 10",
  "response": [
    {
      "id": 1,
      "email": "sarah.patel@lawyou.com",
      "firstName": "Sarah",
      "lastName": "Patel",
      "phoneNumber": "+919876543210",
      "city": "Mumbai",
      "state": "Maharashtra",
      "country": "India",
      "barNumber": "MH/12345/2015",
      "specialization": "Corporate Law, Mergers & Acquisitions",
      "isVerified": true,
      "rating": 4.8,
      "totalCases": 150,
      "isActive": true,
      "fullName": "Sarah Patel",
      "location": "Mumbai, Maharashtra, India"
    }
    // ... 9 more lawyers
  ]
}
```

**Dummy Lawyers Include:**
1. Sarah Patel - Corporate Law (Mumbai) - Verified ⭐ 4.8
2. Rajesh Kumar - Criminal Law (Delhi) - Verified ⭐ 4.6
3. Priya Sharma - IP & Tech Law (Bangalore) - Verified ⭐ 4.9
4. Anil Verma - Family Law (Mumbai) - Verified ⭐ 4.5
5. Meera Reddy - Real Estate (Hyderabad) - Verified ⭐ 4.7
6. Vikram Singh - Employment Law (Pune) - Verified ⭐ 4.4
7. Kavita Menon - Tax Law (Chennai) - Verified ⭐ 4.8
8. Amit Joshi - Consumer Protection (Bangalore) - Not Verified ⭐ 4.2
9. Neha Kapoor - Immigration Law (Delhi) - Verified ⭐ 4.6
10. Suresh Nair - Banking Law (Mumbai) - Verified ⭐ 4.7

---

### 2. Create Single Lawyer
Add a custom lawyer to the database.

**Endpoint:** `POST /api/lawyers`

**Request Body:**
```json
{
  "email": "john.doe@lawyou.com",
  "password": "SecurePass@123",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "+919123456789",
  "city": "Kolkata",
  "state": "West Bengal",
  "country": "India",
  "address": "Park Street",
  "zipCode": "700016",
  "barNumber": "WB/11111/2020",
  "specialization": "Environmental Law",
  "isVerified": true,
  "rating": 4.5,
  "totalCases": 75
}
```

**cURL:**
```bash
curl -X POST http://localhost:2001/api/lawyers \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "john.doe@lawyou.com",
    "password": "SecurePass@123",
    "firstName": "John",
    "lastName": "Doe",
    "phoneNumber": "+919123456789",
    "city": "Kolkata",
    "state": "West Bengal",
    "country": "India",
    "address": "Park Street",
    "zipCode": "700016",
    "barNumber": "WB/11111/2020",
    "specialization": "Environmental Law",
    "isVerified": true,
    "rating": 4.5,
    "totalCases": 75
  }'
```

---

## Testing Complete Workflow

### Step 1: Setup Test Data
```bash
# Add dummy lawyers
curl -X POST http://localhost:2001/api/lawyers/dummy-data
```

### Step 2: Get All Lawyers
```bash
curl -X GET http://localhost:2001/api/lawyers
```

### Step 3: Search for Lawyers
```bash
# Search by city
curl -X GET "http://localhost:2001/api/lawyers/search?city=Mumbai"

# Search by specialization
curl -X GET "http://localhost:2001/api/lawyers/search?specialization=Criminal"

# Search verified lawyers in Delhi
curl -X GET "http://localhost:2001/api/lawyers/search?city=Delhi&isVerified=true"

# Multiple filters
curl -X GET "http://localhost:2001/api/lawyers/search?state=Maharashtra&isVerified=true"
```

### Step 4: Get Specific Lawyer
```bash
# Replace {lawyerId} with actual ID from previous responses
curl -X GET http://localhost:2001/api/lawyers/1
```

### Step 5: Create a Booking
```bash
curl -X POST http://localhost:2001/api/bookings \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 1,
    "amount": 5000.0,
    "scheduledDate": "2026-01-25T14:00:00",
    "meetingLocation": "Mumbai Court",
    "notes": "Need consultation for property dispute"
  }'
```

### Step 6: Create a Consultation
```bash
curl -X POST http://localhost:2001/api/consultations \
  -H 'Content-Type: application/json' \
  -H 'X-User-Id: 1' \
  -d '{
    "lawyerId": 1,
    "consultationType": "VIDEO_CALL",
    "amount": 1500.0,
    "scheduledDate": "2026-01-23T16:00:00",
    "durationMinutes": 30,
    "clientNotes": "Need advice on contract review"
  }'
```

---

## All Lawyer Endpoints

### GET Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/lawyers` | Get all lawyers |
| GET | `/api/lawyers/verified` | Get verified lawyers only |
| GET | `/api/lawyers/{lawyerId}` | Get lawyer by ID |
| GET | `/api/lawyers/search` | Search lawyers with filters |
| GET | `/api/lawyers/city/{city}` | Get lawyers by city |
| GET | `/api/lawyers/specialization/{specialization}` | Get lawyers by specialization |

### POST Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/lawyers` | Create a new lawyer |
| POST | `/api/lawyers/dummy-data` | Add 10 dummy lawyers for testing |

---

## Search Query Parameters

Use these query parameters with `/api/lawyers/search`:

- `city` - Filter by city (e.g., Mumbai, Delhi, Bangalore)
- `state` - Filter by state (e.g., Maharashtra, Karnataka)
- `specialization` - Filter by specialization (e.g., Criminal, Corporate)
- `isVerified` - Filter by verification status (true/false)

**Examples:**
```bash
# Verified lawyers in Mumbai
GET /api/lawyers/search?city=Mumbai&isVerified=true

# Corporate lawyers in Maharashtra
GET /api/lawyers/search?state=Maharashtra&specialization=Corporate

# All criminal lawyers
GET /api/lawyers/search?specialization=Criminal
```

---

## Testing with Postman

### Import Collection
1. Create a new collection named "LawYou APIs"
2. Add the base URL: `http://localhost:2001`
3. Import the requests from this guide

### Quick Start
1. **Setup:** Run `POST /api/lawyers/dummy-data`
2. **Browse:** Run `GET /api/lawyers`
3. **Search:** Run `GET /api/lawyers/search?city=Mumbai`
4. **Details:** Run `GET /api/lawyers/{id}` with an ID from step 2

---

## Database Details

**Lawyer Data Storage:**
- **Table:** `lawyou_users`
- **Role:** `LAWYER` (enum)
- **Password Encoding:** BCrypt

**Fields:**
- `id` - Primary key (auto-generated)
- `email` - Unique, used for login
- `password` - BCrypt encoded
- `first_name`, `last_name` - Name fields
- `phone_number` - Contact number
- `role` - Fixed as 'LAWYER'
- `city`, `state`, `country` - Location
- `address`, `zip_code` - Address details
- `bar_number` - Bar council registration
- `specialization` - Legal specialization
- `is_verified` - Verification status
- `rating` - Lawyer rating (0-5)
- `total_cases` - Number of cases handled
- `is_active` - Active status
- `created_at`, `updated_at` - Timestamps

---

## Common Response Codes

| Code | Status | Description |
|------|--------|-------------|
| 200 | SUCCESS | Request successful |
| 201 | CREATED | Resource created successfully |
| 400 | ERROR | Bad request (validation failed) |
| 404 | ERROR | Resource not found |

---

## Troubleshooting

### Email Already Exists
If you get "Email already exists" error when adding dummy data, the lawyers are already in the database. You can:
1. Skip and use existing data
2. Delete the records manually and retry
3. Create new lawyers with different emails

### Authentication Required
If you get authentication errors, ensure the endpoints are configured in `SecurityConfig.java` to permit access:
```java
.requestMatchers("/api/lawyers/**").permitAll()
```

### Database Connection Issues
Check `application.properties` for correct database credentials:
```properties
spring.datasource.url=jdbc:mysql://...
spring.datasource.username=admin
spring.datasource.password=...
```

---

## Next Steps

After setting up test data:
1. Test booking flow with dummy lawyers
2. Test consultation scheduling
3. Test payment processing
4. Test search and filters
5. Build frontend integration

---

## Support

For issues or questions, check:
- Application logs in `dashboard/app.log`
- Console output for SQL queries (when `spring.jpa.show-sql=true`)
- Swagger UI: `http://localhost:2001/swagger-ui/index.html`
