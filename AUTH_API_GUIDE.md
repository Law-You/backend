# 🔐 LawYou Authentication API - Complete Guide

## 📋 Table of Contents
1. [Login API](#login-api)
2. [Signup APIs](#signup-apis)
3. [API Examples](#api-examples)
4. [Testing Guide](#testing-guide)

---

## 🎯 Base URL
```
http://localhost:2001/api/v1/auth
```

---

## 🔑 Login API

### **Endpoint:** `POST /api/v1/auth/login`

**Works for ALL user types:** CLIENT, LAWYER, STUDENT, EMPLOYEE, ADMIN

### Request:
```json
{
  "email": "user@example.com",
  "password": "YourPassword@123"
}
```

### Response (Success - 200):
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Login successful",
  "response": {
    "authMetaData": {
      "jwtToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
    },
    "rolesList": ["LAWYER"],
    "permissionList": null,
    "userName": "John Doe"
  }
}
```

### Response (Error - 401):
```json
{
  "status": "ERROR",
  "statusCode": 401,
  "message": "Invalid email or password",
  "response": null
}
```

### cURL Example:
```bash
curl -X POST http://localhost:2001/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "sarah.patel@lawyou.com",
    "password": "Lawyer@123"
  }'
```

---

## 📝 Signup APIs

### **1. Generic Signup (All Roles)**

**Endpoint:** `POST /api/v1/auth/signup`

**Supports:** CLIENT, LAWYER, STUDENT, EMPLOYEE, ADMIN

### Request:
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "password": "SecurePass@123",
  "phoneNumber": "+919123456789",
  "role": "CLIENT",
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India"
}
```

### Response (Success - 201):
```json
{
  "status": "SUCCESS",
  "statusCode": 201,
  "message": "Account created successfully",
  "response": {
    "userId": 1,
    "email": "john.doe@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "role": "CLIENT",
    "message": "Account created successfully",
    "isVerified": null
  }
}
```

---

### **2. Client Signup (Simplified)**

**Endpoint:** `POST /api/v1/auth/signup/client`

**Purpose:** Simplified registration for end users/clients

### Request:
```json
{
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane.smith@example.com",
  "password": "ClientPass@123",
  "phoneNumber": "+919988776655",
  "city": "Delhi",
  "state": "Delhi",
  "country": "India"
}
```

### Response (Success - 201):
```json
{
  "status": "SUCCESS",
  "statusCode": 201,
  "message": "Client account created successfully",
  "response": {
    "userId": 2,
    "email": "jane.smith@example.com",
    "firstName": "Jane",
    "lastName": "Smith",
    "role": "CLIENT",
    "message": "Client account created successfully"
  }
}
```

### cURL Example:
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane.smith@example.com",
    "password": "ClientPass@123",
    "phoneNumber": "+919988776655",
    "city": "Delhi",
    "state": "Delhi",
    "country": "India"
  }'
```

---

### **3. Lawyer Signup**

**Endpoint:** `POST /api/v1/auth/signup/lawyer`

**Purpose:** Registration for legal professionals (requires verification)

### Request:
```json
{
  "firstName": "Amit",
  "lastName": "Verma",
  "email": "amit.verma@lawfirm.com",
  "password": "LawyerSecure@123",
  "phoneNumber": "+919876543210",
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "address": "Nariman Point, Fort",
  "zipCode": "400021",
  "barNumber": "MH/67890/2020",
  "specialization": "Criminal Law, Civil Rights"
}
```

### Response (Success - 201):
```json
{
  "status": "SUCCESS",
  "statusCode": 201,
  "message": "Lawyer account created. Awaiting verification.",
  "response": {
    "userId": 3,
    "email": "amit.verma@lawfirm.com",
    "firstName": "Amit",
    "lastName": "Verma",
    "role": "LAWYER",
    "message": "Lawyer account created successfully. Awaiting verification.",
    "isVerified": false
  }
}
```

### Required Fields:
- ✅ firstName, lastName, email, password, phoneNumber
- ✅ city, state, country (mandatory for lawyers)
- ✅ barNumber (Bar Council registration)
- ✅ specialization (e.g., "Criminal Law", "Corporate Law")

### cURL Example:
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Amit",
    "lastName": "Verma",
    "email": "amit.verma@lawfirm.com",
    "password": "LawyerSecure@123",
    "phoneNumber": "+919876543210",
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "address": "Nariman Point",
    "zipCode": "400021",
    "barNumber": "MH/67890/2020",
    "specialization": "Criminal Law"
  }'
```

---

### **4. Student Signup**

**Endpoint:** `POST /api/v1/auth/signup/student`

**Purpose:** Registration for law students

### Request:
```json
{
  "firstName": "Rahul",
  "lastName": "Kumar",
  "email": "rahul.kumar@student.edu",
  "password": "StudentPass@123",
  "phoneNumber": "+919123456780",
  "city": "Bangalore",
  "state": "Karnataka",
  "country": "India",
  "university": "National Law School",
  "course": "LLB - 3rd Year"
}
```

### Response (Success - 201):
```json
{
  "status": "SUCCESS",
  "statusCode": 201,
  "message": "Student account created successfully",
  "response": {
    "userId": 4,
    "email": "rahul.kumar@student.edu",
    "firstName": "Rahul",
    "lastName": "Kumar",
    "role": "STUDENT",
    "message": "Student account created successfully"
  }
}
```

### Required Fields:
- ✅ firstName, lastName, email, password, phoneNumber
- ✅ university
- ✅ course

### cURL Example:
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/student \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Rahul",
    "lastName": "Kumar",
    "email": "rahul.kumar@student.edu",
    "password": "StudentPass@123",
    "phoneNumber": "+919123456780",
    "city": "Bangalore",
    "state": "Karnataka",
    "country": "India",
    "university": "National Law School",
    "course": "LLB - 3rd Year"
  }'
```

---

## 🎯 Complete API Summary

| Endpoint | Method | Purpose | Role Created |
|----------|--------|---------|--------------|
| `/api/v1/auth/login` | POST | Login (all roles) | - |
| `/api/v1/auth/signup` | POST | Generic signup | Any role |
| `/api/v1/auth/signup/client` | POST | Client registration | CLIENT |
| `/api/v1/auth/signup/lawyer` | POST | Lawyer registration | LAWYER |
| `/api/v1/auth/signup/student` | POST | Student registration | STUDENT |

---

## 📋 Field Requirements by Role

### **CLIENT**
Required:
- firstName, lastName, email, password, phoneNumber

Optional:
- city, state, country, address, zipCode

### **LAWYER**
Required:
- firstName, lastName, email, password, phoneNumber
- city, state, country
- barNumber, specialization

Optional:
- address, zipCode

Notes:
- `isVerified` defaults to `false` (admin must verify)
- `rating` defaults to `0.0`
- `totalCases` defaults to `0`

### **STUDENT**
Required:
- firstName, lastName, email, password, phoneNumber
- university, course

Optional:
- city, state, country

### **EMPLOYEE**
Required:
- firstName, lastName, email, password, phoneNumber

Optional:
- department, designation

Notes:
- `employeeId` auto-generated: `"EMP" + timestamp`

---

## 🔐 Password Requirements

Passwords must meet these criteria:
- ✅ Minimum 8 characters
- ✅ At least one uppercase letter (A-Z)
- ✅ At least one lowercase letter (a-z)
- ✅ At least one digit (0-9)
- ✅ At least one special character (@#$%^&+=)
- ✅ No whitespace

**Valid Examples:**
- `Password@123`
- `SecurePass#456`
- `MyP@ssw0rd`

**Invalid Examples:**
- `password` (no uppercase, no digit, no special char)
- `Password123` (no special character)
- `Pass@1` (too short)

---

## 🚦 HTTP Status Codes

| Code | Status | Description |
|------|--------|-------------|
| 200 | SUCCESS | Login successful |
| 201 | CREATED | Account created successfully |
| 400 | ERROR | Bad request (validation failed) |
| 401 | ERROR | Unauthorized (invalid credentials) |

---

## ❌ Common Errors

### **Email Already Exists**
```json
{
  "status": "ERROR",
  "statusCode": 400,
  "message": "Email already registered",
  "response": null
}
```

### **Invalid Password Format**
```json
{
  "status": "ERROR",
  "statusCode": 400,
  "message": "Password must be at least 8 characters with uppercase, lowercase, number and special character",
  "response": null
}
```

### **Missing Required Fields (Lawyer)**
```json
{
  "status": "ERROR",
  "statusCode": 400,
  "message": "Bar number and specialization are required for lawyers",
  "response": null
}
```

### **Invalid Role**
```json
{
  "status": "ERROR",
  "statusCode": 400,
  "message": "Invalid role. Must be one of: CLIENT, LAWYER, STUDENT, EMPLOYEE, ADMIN",
  "response": null
}
```

### **Invalid Credentials (Login)**
```json
{
  "status": "ERROR",
  "statusCode": 401,
  "message": "Invalid email or password",
  "response": null
}
```

---

## 🧪 Testing Guide

### **Quick Test Flow:**

#### **1. Register a Client**
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "Client",
    "email": "test.client@example.com",
    "password": "TestPass@123",
    "phoneNumber": "+919999999999",
    "city": "Mumbai"
  }'
```

#### **2. Login as Client**
```bash
curl -X POST http://localhost:2001/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test.client@example.com",
    "password": "TestPass@123"
  }'
```

#### **3. Register a Lawyer**
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "Lawyer",
    "email": "test.lawyer@example.com",
    "password": "LawyerTest@123",
    "phoneNumber": "+919888888888",
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "barNumber": "MH/99999/2024",
    "specialization": "Test Law"
  }'
```

#### **4. Login as Lawyer**
```bash
curl -X POST http://localhost:2001/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test.lawyer@example.com",
    "password": "LawyerTest@123"
  }'
```

#### **5. Register a Student**
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/student \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "Student",
    "email": "test.student@example.com",
    "password": "StudentTest@123",
    "phoneNumber": "+919777777777",
    "university": "Test University",
    "course": "LLB - 1st Year"
  }'
```

---

## 📊 Database Verification

After signup, verify in database:

```sql
-- Check all registered users
SELECT id, email, first_name, last_name, role, is_verified, is_active
FROM lawyou_users
ORDER BY created_at DESC;

-- Check by role
SELECT role, COUNT(*) as count
FROM lawyou_users
GROUP BY role;

-- Check lawyers awaiting verification
SELECT id, email, first_name, last_name, bar_number, specialization, is_verified
FROM lawyou_users
WHERE role = 'LAWYER' AND is_verified = false;
```

---

## 🎯 Postman Collection

### **Setup:**
1. Create new collection "LawYou Auth APIs"
2. Add base URL variable: `{{baseUrl}} = http://localhost:2001`

### **Requests:**
1. **Login** - POST `{{baseUrl}}/api/v1/auth/login`
2. **Generic Signup** - POST `{{baseUrl}}/api/v1/auth/signup`
3. **Client Signup** - POST `{{baseUrl}}/api/v1/auth/signup/client`
4. **Lawyer Signup** - POST `{{baseUrl}}/api/v1/auth/signup/lawyer`
5. **Student Signup** - POST `{{baseUrl}}/api/v1/auth/signup/student`

---

## 🔒 Security Features

✅ **Password Encryption:** BCrypt with salt  
✅ **JWT Authentication:** Secure token-based auth  
✅ **Email Validation:** Prevents duplicate registrations  
✅ **Role-Based Access:** Different permissions per role  
✅ **Lawyer Verification:** Manual admin verification required  
✅ **Account Activation:** isActive flag for account management  

---

## 🚀 Next Steps

After successful authentication:
1. Store JWT token in frontend (localStorage/session)
2. Include token in subsequent API requests
3. Use role to show appropriate dashboard
4. Implement logout functionality
5. Add password reset flow

---

## 📝 Notes

- **Lawyer Verification:** Lawyers can login but may have limited access until `isVerified = true`
- **Email Case:** All emails stored in lowercase
- **Auto-Generated IDs:** Employee IDs are auto-generated
- **Default Values:** rating=0.0, totalCases=0, isActive=true
- **JWT Expiration:** Configure in `application.properties`

---

**Ready to use! Test the APIs and integrate with your frontend!** 🎉
