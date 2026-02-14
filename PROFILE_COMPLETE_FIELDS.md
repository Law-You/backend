# 📋 Profile Completion API - All Supported Fields

**Endpoint:** `POST /api/v1/profile/complete`  
**Auth:** JWT Token Required

---

## ✅ All Supported Fields

### 🌍 Common Fields (All Roles)

```json
{
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "address": "123 Main Street, Andheri",
  "zipCode": "400001",
  "bio": "Brief description about yourself",
  "profilePicture": "https://example.com/profile.jpg",
  "linkedinUrl": "https://linkedin.com/in/username"
}
```

---

### 👨‍⚖️ Lawyer-Specific Fields

```json
{
  "barNumber": "BAR123456",
  "specialization": "Criminal Law",
  "yearsOfExperience": 8,
  "additionalSpecializations": "Tax Law, Property Law"
}
```

**Note:** `additionalSpecializations` appends to existing specialization.

---

### 👨‍🎓 Student-Specific Fields

```json
{
  "university": "Harvard Law School",
  "course": "LLB",
  "yearOfStudy": "3rd Year",
  "expectedGraduation": "2027-05-15"
}
```

---

## 🎯 Complete Examples by Role

### 1. CLIENT Profile Completion

```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "address": "Flat 501, Building A, Andheri West",
    "zipCode": "400058",
    "bio": "Looking for legal consultation for property matters"
  }'
```

**Response:**
```json
{
  "status": "SUCCESS",
  "code": 200,
  "message": "Profile updated successfully",
  "data": {
    "userId": 1,
    "email": "client@example.com",
    "firstName": "Jane",
    "lastName": "Client",
    "phoneNumber": "9876543210",
    "role": "CLIENT",
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "address": "Flat 501, Building A, Andheri West",
    "zipCode": "400058",
    "bio": "Looking for legal consultation for property matters",
    "barNumber": null,
    "specialization": null,
    "yearsOfExperience": null,
    "isVerified": null,
    "rating": null,
    "totalCases": null,
    "university": null,
    "course": null,
    "yearOfStudy": null,
    "expectedGraduation": null,
    "profilePicture": null,
    "linkedinUrl": null,
    "isActive": true,
    "isProfileComplete": true
  }
}
```

---

### 2. LAWYER Profile Completion

```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Delhi",
    "state": "Delhi",
    "country": "India",
    "address": "Chamber 204, Patiala House Courts",
    "zipCode": "110001",
    "barNumber": "BAR123456",
    "specialization": "Criminal Law",
    "yearsOfExperience": 10,
    "bio": "Experienced criminal defense lawyer with 10+ years in practice. Specialized in white-collar crimes and criminal litigation.",
    "linkedinUrl": "https://linkedin.com/in/johnlawyer",
    "profilePicture": "https://example.com/john-lawyer.jpg"
  }'
```

---

### 3. STUDENT Profile Completion

```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Bangalore",
    "state": "Karnataka",
    "country": "India",
    "address": "University Campus, Hostel Block B",
    "zipCode": "560001",
    "university": "National Law School of India University",
    "course": "BA LLB (Hons.)",
    "yearOfStudy": "4th Year",
    "expectedGraduation": "2027-06-30",
    "bio": "Final year law student interested in corporate law and intellectual property",
    "linkedinUrl": "https://linkedin.com/in/alexstudent"
  }'
```

---

## 📊 Field Reference Table

| Field | Type | CLIENT | LAWYER | STUDENT | Description |
|-------|------|--------|--------|---------|-------------|
| `city` | String | ✅ | ✅ | ✅ | City name |
| `state` | String | ✅ | ✅ | ✅ | State name |
| `country` | String | ✅ | ✅ | ✅ | Country name |
| `address` | String | ✅ | ✅ | ✅ | Full address |
| `zipCode` | String | ✅ | ✅ | ✅ | Postal code |
| `bio` | String | ✅ | ✅ | ✅ | Biography/About |
| `profilePicture` | String | ✅ | ✅ | ✅ | Image URL |
| `linkedinUrl` | String | ✅ | ✅ | ✅ | LinkedIn profile |
| `barNumber` | String | ❌ | ✅ | ❌ | Bar registration |
| `specialization` | String | ❌ | ✅ | ❌ | Legal specialty |
| `yearsOfExperience` | Integer | ❌ | ✅ | ❌ | Years of practice |
| `additionalSpecializations` | String | ❌ | ✅ | ❌ | More specialties |
| `university` | String | ❌ | ❌ | ✅ | University name |
| `course` | String | ❌ | ❌ | ✅ | Course name |
| `yearOfStudy` | String | ❌ | ❌ | ✅ | Current year |
| `expectedGraduation` | String | ❌ | ❌ | ✅ | Graduation date |

---

## ✅ Profile Completion Status

The API automatically checks if profile is complete:

**CLIENT:**
- ✅ Required: `city`, `state`, `country`

**LAWYER:**
- ✅ Required: `city`, `state`, `country`, `barNumber`, `specialization`

**STUDENT:**
- ✅ Required: `city`, `state`, `country`, `university`, `course`

**Response includes:** `"isProfileComplete": true/false`

---

## 🔄 Update vs Complete

Both `POST /api/v1/profile/complete` and `PATCH /api/v1/profile` do the same thing:
- Update only the fields you send
- Leave other fields unchanged
- Return complete updated profile

---

## 💡 Best Practices

### 1. Minimal Signup
```bash
POST /api/v1/auth/signup
{
  "name": "John Lawyer",
  "email": "john@example.com",
  "password": "pass123",
  "phoneNumber": "1234567890",
  "role": "LAWYER"
}
```

### 2. Complete Profile Later
```bash
POST /api/v1/profile/complete
{
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "barNumber": "BAR123456",
  "specialization": "Criminal Law",
  "yearsOfExperience": 5,
  "bio": "Experienced lawyer"
}
```

### 3. Add More Details Anytime
```bash
POST /api/v1/profile/complete
{
  "address": "123 Main Street",
  "zipCode": "400001",
  "linkedinUrl": "https://linkedin.com/in/johnlawyer",
  "profilePicture": "https://example.com/photo.jpg"
}
```

---

## 🚨 Important Notes

1. **All fields are optional** - send only what you want to update
2. **Fields are merged** - existing fields won't be overwritten unless you send new values
3. **Role-specific fields** are automatically handled based on user's role
4. **Can be called multiple times** to update different fields
5. **No employee fields** - removed (employeeId, department, designation)

---

## 📝 Quick Test

```bash
# 1. Signup
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{"name": "Test User", "email": "test@example.com", "password": "pass123", "phoneNumber": "1234567890", "role": "LAWYER"}'

# 2. Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"email": "test@example.com", "password": "pass123"}'

# 3. Complete profile
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_TOKEN_FROM_LOGIN' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "barNumber": "BAR123",
    "specialization": "Criminal Law",
    "yearsOfExperience": 5
  }'
```

---

**All fields from your example are now supported!** ✅
