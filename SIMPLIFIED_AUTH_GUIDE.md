# 🚀 FIXED: Simplified Authentication & Profile APIs

## ⚠️ Problem Fixed

**Issue:** Database had NOT NULL constraints on optional fields like `city`, `state`, `country`  
**Solution:** 
1. Simplified signup to only essential fields
2. Created "Complete Profile" API for additional details
3. Provided SQL script to fix database schema

---

## 🔧 STEP 1: Fix Database (IMPORTANT!)

Run this SQL script in your MySQL database:

```sql
-- Connect to your database first
USE your_database_name;

-- Make location fields nullable
ALTER TABLE lawyou_users 
MODIFY COLUMN city VARCHAR(255) NULL,
MODIFY COLUMN state VARCHAR(255) NULL,
MODIFY COLUMN country VARCHAR(255) NULL,
MODIFY COLUMN address VARCHAR(255) NULL,
MODIFY COLUMN zip_code VARCHAR(255) NULL;
```

**OR use the provided script:**
```bash
mysql -u root -p < fix-database-schema.sql
```

---

## 📍 Base URL
```
http://localhost:2001
```

---

## 🔐 AUTHENTICATION APIS

### 1. **Login** (All Users)
```bash
POST /api/v1/auth/login
```

**Request (Minimal):**
```json
{
  "email": "user@example.com",
  "password": "Password@123"
}
```

**Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Login successful",
  "response": {
    "authMetaData": {
      "jwtToken": "eyJhbGc..."
    },
    "rolesList": ["CLIENT"],
    "userName": "John Doe"
  }
}
```

---

### 2. **Client Signup** (Simplest - 5 fields only!)
```bash
POST /api/v1/auth/signup/client
```

**Request (Only Essential Fields):**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com",
  "password": "Client@123",
  "phoneNumber": "+919999999999"
}
```

**cURL:**
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@test.com",
    "password": "Client@123",
    "phoneNumber": "+919999999999"
  }'
```

---

### 3. **Lawyer Signup** (7 fields - bar number required)
```bash
POST /api/v1/auth/signup/lawyer
```

**Request:**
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

**cURL:**
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Sarah",
    "lastName": "Patel",
    "email": "sarah@test.com",
    "password": "Lawyer@123",
    "phoneNumber": "+919876543210",
    "barNumber": "MH/12345/2020",
    "specialization": "Corporate Law"
  }'
```

---

### 4. **Student Signup** (7 fields - university required)
```bash
POST /api/v1/auth/signup/student
```

**Request:**
```json
{
  "firstName": "Rahul",
  "lastName": "Kumar",
  "email": "rahul@student.edu",
  "password": "Student@123",
  "phoneNumber": "+919123456789",
  "university": "Delhi University",
  "course": "LLB - 3rd Year"
}
```

**cURL:**
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/student \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Rahul",
    "lastName": "Kumar",
    "email": "rahul@test.com",
    "password": "Student@123",
    "phoneNumber": "+919123456789",
    "university": "Delhi University",
    "course": "LLB"
  }'
```

---

## 👤 PROFILE APIS (Complete Your Profile)

### 5. **Get My Profile** (Requires JWT Token)
```bash
GET /api/v1/profile
Authorization: Bearer <JWT_TOKEN>
```

**Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Profile retrieved successfully",
  "response": {
    "userId": 1,
    "email": "john@test.com",
    "firstName": "John",
    "lastName": "Doe",
    "phoneNumber": "+919999999999",
    "role": "CLIENT",
    "city": null,
    "state": null,
    "country": null,
    "isActive": true,
    "isProfileComplete": false
  }
}
```

**cURL:**
```bash
curl -X GET http://localhost:2001/api/v1/profile \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN'
```

---

### 6. **Complete Profile** (Add Location & Additional Details)
```bash
PUT /api/v1/profile/complete
Authorization: Bearer <JWT_TOKEN>
```

**Request (All fields optional - provide what you want to update):**
```json
{
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "address": "123 Street Name",
  "zipCode": "400001"
}
```

**For Lawyers (additional fields):**
```json
{
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "address": "Nariman Point",
  "zipCode": "400021",
  "additionalSpecializations": "Tax Law, IPR"
}
```

**For Employees:**
```json
{
  "city": "Delhi",
  "state": "Delhi",
  "country": "India",
  "department": "Customer Support",
  "designation": "Senior Executive"
}
```

**cURL:**
```bash
curl -X PUT http://localhost:2001/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India"
  }'
```

---

### 7. **Update Profile** (Partial Update)
```bash
PATCH /api/v1/profile
Authorization: Bearer <JWT_TOKEN>
```

**Request (Update any field):**
```json
{
  "city": "Bangalore"
}
```

---

### 8. **Get Profile by ID** (Public - view other profiles)
```bash
GET /api/v1/profile/{userId}
```

**Example:**
```bash
curl -X GET http://localhost:2001/api/v1/profile/1
```

---

## 🎯 Complete User Flow

### **Flow 1: Client Registration → Profile Completion**

```bash
# Step 1: Signup (5 fields only!)
curl -X POST http://localhost:2001/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@test.com",
    "password": "Client@123",
    "phoneNumber": "+919999999999"
  }'

# Step 2: Login (get JWT token)
curl -X POST http://localhost:2001/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "john@test.com",
    "password": "Client@123"
  }'

# Step 3: Complete Profile (use JWT from step 2)
curl -X PUT http://localhost:2001/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India"
  }'
```

---

### **Flow 2: Lawyer Registration → Profile Completion**

```bash
# Step 1: Signup (7 fields)
curl -X POST http://localhost:2001/api/v1/auth/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Sarah",
    "lastName": "Patel",
    "email": "sarah@test.com",
    "password": "Lawyer@123",
    "phoneNumber": "+919876543210",
    "barNumber": "MH/12345/2020",
    "specialization": "Corporate Law"
  }'

# Step 2: Login
curl -X POST http://localhost:2001/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "sarah@test.com",
    "password": "Lawyer@123"
  }'

# Step 3: Complete Profile
curl -X PUT http://localhost:2001/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "address": "Nariman Point",
    "zipCode": "400021",
    "additionalSpecializations": "Tax Law"
  }'
```

---

## 📊 API Summary

| Endpoint | Method | Auth Required | Purpose |
|----------|--------|---------------|---------|
| `/api/v1/auth/login` | POST | No | Login (all users) |
| `/api/v1/auth/signup/client` | POST | No | Client signup (5 fields) |
| `/api/v1/auth/signup/lawyer` | POST | No | Lawyer signup (7 fields) |
| `/api/v1/auth/signup/student` | POST | No | Student signup (7 fields) |
| `/api/v1/profile` | GET | **Yes** | Get my profile |
| `/api/v1/profile/complete` | PUT | **Yes** | Complete profile |
| `/api/v1/profile` | PATCH | **Yes** | Update profile |
| `/api/v1/profile/{userId}` | GET | No | Get public profile |

---

## ✅ Required Fields Summary

### **Client Signup (5 fields)**
- firstName ✅
- lastName ✅
- email ✅
- password ✅
- phoneNumber ✅

### **Lawyer Signup (7 fields)**
- firstName ✅
- lastName ✅
- email ✅
- password ✅
- phoneNumber ✅
- barNumber ✅
- specialization ✅

### **Student Signup (7 fields)**
- firstName ✅
- lastName ✅
- email ✅
- password ✅
- phoneNumber ✅
- university ✅
- course ✅

### **Profile Completion (All Optional)**
- city, state, country
- address, zipCode
- Additional role-specific fields

---

## 🔐 Password Rules

✅ Minimum 8 characters  
✅ One uppercase (A-Z)  
✅ One lowercase (a-z)  
✅ One digit (0-9)  
✅ One special character (@#$%^&+=)

**Valid:** `Password@123`, `Secure#Pass1`

---

## 🧪 Test Script

```bash
#!/bin/bash
BASE_URL="http://localhost:2001"

# Test 1: Client Signup (Simplified!)
echo "1. Client Signup..."
curl -X POST $BASE_URL/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "Client",
    "email": "test.client@lawyou.com",
    "password": "Client@123",
    "phoneNumber": "+919111111111"
  }'

echo -e "\n\n2. Login..."
LOGIN_RESPONSE=$(curl -s -X POST $BASE_URL/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test.client@lawyou.com",
    "password": "Client@123"
  }')

echo "$LOGIN_RESPONSE"

# Extract JWT token (requires jq)
TOKEN=$(echo $LOGIN_RESPONSE | jq -r '.response.authMetaData.jwtToken')

echo -e "\n\n3. Get Profile..."
curl -X GET $BASE_URL/api/v1/profile \
  -H "Authorization: Bearer $TOKEN"

echo -e "\n\n4. Complete Profile..."
curl -X PUT $BASE_URL/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India"
  }'

echo -e "\n\nDone! ✅"
```

---

## 🚀 Quick Start

### **1. Fix Database**
```bash
mysql -u root -p < fix-database-schema.sql
```

### **2. Start Application**
```bash
cd "/Users/AbinandhanS/Law you Backend/dashboard"
mvn spring-boot:run
```

### **3. Test Signup**
```bash
curl -X POST http://localhost:2001/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Test",
    "lastName": "User",
    "email": "test@example.com",
    "password": "Test@123",
    "phoneNumber": "+919999999999"
  }'
```

---

## 🎉 What's New?

✅ **Simplified Signup** - Only 5-7 essential fields  
✅ **Profile Completion** - Add details later via separate API  
✅ **Fixed Database** - SQL script to make fields nullable  
✅ **Better UX** - Quick signup, complete profile later  
✅ **Profile Status** - `isProfileComplete` flag shows if profile needs completion  

---

**Problem Solved! Test the simplified signup now!** 🚀
