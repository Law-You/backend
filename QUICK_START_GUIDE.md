# Quick Start Guide - Lawyer Discovery & Consultation Booking

## 🚀 Getting Started

### Step 1: Start the Application

```bash
mvn spring-boot:run
```

The application will start on **http://localhost:2001**

### Step 2: Database Table Creation

The `consultations` table will be **automatically created** when the application starts (thanks to JPA auto-DDL).

You should see this in the logs:
```
Hibernate: create table consultations (...)
```

---

## 📋 Testing the APIs

### Test 1: View All Available Lawyers

**Request:**
```http
GET http://localhost:2001/api/lawyers
```

**Expected Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Lawyers retrieved successfully",
  "response": [...]
}
```

---

### Test 2: Search Lawyers by City

**Request:**
```http
GET http://localhost:2001/api/lawyers/search?city=New York
```

**With Multiple Filters:**
```http
GET http://localhost:2001/api/lawyers/search?city=New York&specialization=family&isVerified=true
```

---

### Test 3: Get Verified Lawyers Only

**Request:**
```http
GET http://localhost:2001/api/lawyers/verified
```

---

### Test 4: Book a Consultation (VIDEO CALL)

**Request:**
```http
POST http://localhost:2001/api/consultations
Content-Type: application/json
X-User-Id: 1

{
  "lawyerId": 2,
  "consultationType": "VIDEO_CALL",
  "amount": 200.0,
  "scheduledDate": "2025-02-15T14:00:00",
  "durationMinutes": 60,
  "clientNotes": "Need urgent consultation about property dispute"
}
```

**Expected Response:**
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
    ...
  }
}
```

---

### Test 5: Book a Consultation (IN-PERSON)

**Request:**
```http
POST http://localhost:2001/api/consultations
Content-Type: application/json
X-User-Id: 1

{
  "lawyerId": 2,
  "consultationType": "IN_PERSON",
  "amount": 300.0,
  "scheduledDate": "2025-02-20T10:00:00",
  "durationMinutes": 90,
  "meetingLocation": "123 Law Office Street, New York, NY 10001",
  "clientNotes": "First consultation for divorce case"
}
```

---

### Test 6: Get Client's Consultations

**Request:**
```http
GET http://localhost:2001/api/consultations/client/1
```

---

### Test 7: Lawyer Accepts Consultation

**Request:**
```http
PUT http://localhost:2001/api/consultations/1/accept
```

---

### Test 8: Add Meeting Link (for Video/Phone)

**Request:**
```http
PUT http://localhost:2001/api/consultations/1/meeting-link?meetingLink=https://zoom.us/j/123456789
```

---

### Test 9: Complete Consultation

**Request:**
```http
PUT http://localhost:2001/api/consultations/1/complete?lawyerNotes=Discussed divorce process and next steps
```

---

## 🧪 Postman Collection

### Import these as separate requests in Postman:

1. **Get All Lawyers**
   - Method: GET
   - URL: `http://localhost:2001/api/lawyers`

2. **Search Lawyers**
   - Method: GET
   - URL: `http://localhost:2001/api/lawyers/search?city=New York&isVerified=true`

3. **Book Video Consultation**
   - Method: POST
   - URL: `http://localhost:2001/api/consultations`
   - Headers: 
     - `Content-Type: application/json`
     - `X-User-Id: 1`
   - Body (raw JSON):
   ```json
   {
     "lawyerId": 2,
     "consultationType": "VIDEO_CALL",
     "amount": 200.0,
     "scheduledDate": "2025-02-15T14:00:00",
     "durationMinutes": 60,
     "clientNotes": "Property dispute consultation"
   }
   ```

4. **Get Client Consultations**
   - Method: GET
   - URL: `http://localhost:2001/api/consultations/client/1`

5. **Accept Consultation**
   - Method: PUT
   - URL: `http://localhost:2001/api/consultations/1/accept`

---

## 📊 Consultation Types

| Type | Description | Meeting Location | Meeting Link |
|------|-------------|------------------|--------------|
| `VIDEO_CALL` | Video consultation | Not required | Required |
| `PHONE_CALL` | Phone consultation | Not required | Optional |
| `IN_PERSON` | In-person meeting | Required | Not required |
| `CHAT` | Text-based chat | Not required | Optional |

---

## 💰 Pricing Breakdown

For any consultation booking:
- **Client Pays:** $200 (full amount)
- **Service Fee (10%):** $20 (platform commission)
- **Lawyer Receives:** $180 (90% of amount)

This is automatically calculated when booking is created!

---

## 🗄️ Database Verification

After starting the application, connect to MySQL and verify:

```sql
USE lawyou;

-- Check if consultations table was created
SHOW TABLES;

-- View table structure
DESC consultations;

-- View any consultation bookings
SELECT * FROM consultations;
```

---

## 🔍 Testing Scenarios

### Scenario 1: Client Books Quick Consultation
1. Browse lawyers: `GET /api/lawyers`
2. View lawyer profile: `GET /api/lawyers/2`
3. Book consultation: `POST /api/consultations` (with lawyer ID)
4. Check booking: `GET /api/consultations/1`

### Scenario 2: Lawyer Manages Consultations
1. View incoming requests: `GET /api/consultations/lawyer/2`
2. Accept consultation: `PUT /api/consultations/1/accept`
3. Add meeting link: `PUT /api/consultations/1/meeting-link?meetingLink=...`
4. Complete consultation: `PUT /api/consultations/1/complete`

### Scenario 3: Client Searches Specialized Lawyer
1. Search by specialization: `GET /api/lawyers/specialization/family`
2. Filter by location: `GET /api/lawyers/search?city=New York&specialization=family`
3. Book with selected lawyer: `POST /api/consultations`

---

## ✅ Success Indicators

After implementation, you should be able to:

✅ View list of all lawyers with their profiles
✅ Search lawyers by city, state, specialization
✅ Filter verified lawyers
✅ Book video/phone/in-person/chat consultations
✅ Track consultation status (PENDING, ACCEPTED, COMPLETED, CANCELLED)
✅ Store all booking details in `consultations` table
✅ Calculate 10% service fee automatically
✅ Manage consultation lifecycle (accept, complete, cancel)
✅ Add meeting links for video/phone consultations
✅ View consultation history for clients and lawyers

---

## 🆘 Troubleshooting

### Issue: Table not created
**Solution:** Check `application.properties`:
```properties
spring.jpa.hibernate.ddl-auto=update
```

### Issue: Can't connect to database
**Solution:** Verify MySQL connection in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://lawyou.cn2k0acc8r2u.eu-north-1.rds.amazonaws.com:3306/lawyou
```

### Issue: Consultation creation fails
**Check:**
- Client ID exists in `lawyou_users` table
- Lawyer ID exists and has role `LAWYER`
- `consultationType` is one of: VIDEO_CALL, PHONE_CALL, IN_PERSON, CHAT
- Amount is greater than 0

---

## 📚 Next Steps

1. ✅ Test all endpoints using Postman
2. ✅ Verify database table creation
3. ✅ Test complete consultation flow
4. 🔄 Integrate payment processing for consultations
5. 🔄 Add email notifications for booking confirmations
6. 🔄 Implement rating system after consultation completion
7. 🔄 Add calendar integration for scheduled consultations

---

**Happy Testing! 🎉**

For detailed API documentation, see `API_DOCUMENTATION.md`

