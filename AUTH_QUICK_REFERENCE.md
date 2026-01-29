# 🚀 Quick Reference - Authentication APIs

## 📍 Base URL
```
http://localhost:2001/api/v1/auth
```

---

## 🔑 LOGIN (All Users)

```bash
POST /api/v1/auth/login

{
  "email": "user@example.com",
  "password": "YourPassword@123"
}
```

---

## 📝 SIGNUP ENDPOINTS

### 1️⃣ **Client Signup** (Simplest)
```bash
POST /api/v1/auth/signup/client

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com",
  "password": "Pass@123",
  "phoneNumber": "+919999999999",
  "city": "Mumbai"
}
```

### 2️⃣ **Lawyer Signup** (Requires Verification)
```bash
POST /api/v1/auth/signup/lawyer

{
  "firstName": "Sarah",
  "lastName": "Patel",
  "email": "sarah@lawfirm.com",
  "password": "Lawyer@123",
  "phoneNumber": "+919876543210",
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "barNumber": "MH/12345/2020",
  "specialization": "Corporate Law"
}
```

### 3️⃣ **Student Signup**
```bash
POST /api/v1/auth/signup/student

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

### 4️⃣ **Generic Signup** (Any Role)
```bash
POST /api/v1/auth/signup

{
  "firstName": "Name",
  "lastName": "Last",
  "email": "email@example.com",
  "password": "Password@123",
  "phoneNumber": "+919999999999",
  "role": "CLIENT" // or LAWYER, STUDENT, EMPLOYEE
}
```

---

## ✅ Quick Test Commands

### Test 1: Register Client & Login
```bash
# Register
curl -X POST http://localhost:2001/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"Test","lastName":"User","email":"test@example.com","password":"Test@123","phoneNumber":"+919999999999"}'

# Login
curl -X POST http://localhost:2001/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"email":"test@example.com","password":"Test@123"}'
```

### Test 2: Register Lawyer & Login
```bash
# Register
curl -X POST http://localhost:2001/api/v1/auth/signup/lawyer \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"Lawyer","lastName":"Test","email":"lawyer@test.com","password":"Lawyer@123","phoneNumber":"+919888888888","city":"Mumbai","state":"Maharashtra","country":"India","barNumber":"MH/99999/2024","specialization":"Test Law"}'

# Login
curl -X POST http://localhost:2001/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"email":"lawyer@test.com","password":"Lawyer@123"}'
```

---

## 📊 Response Format

### Success (Login):
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Login successful",
  "response": {
    "authMetaData": {
      "jwtToken": "eyJ..."
    },
    "rolesList": ["CLIENT"],
    "userName": "John Doe"
  }
}
```

### Success (Signup):
```json
{
  "status": "SUCCESS",
  "statusCode": 201,
  "message": "Account created successfully",
  "response": {
    "userId": 1,
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "role": "CLIENT"
  }
}
```

### Error:
```json
{
  "status": "ERROR",
  "statusCode": 400,
  "message": "Email already registered",
  "response": null
}
```

---

## 🔐 Password Rules

✅ Minimum 8 characters  
✅ One uppercase (A-Z)  
✅ One lowercase (a-z)  
✅ One digit (0-9)  
✅ One special character (@#$%^&+=)  

**Valid:** `Password@123`, `MySecure#Pass1`  
**Invalid:** `password`, `Password123`

---

## 🎯 User Roles

| Role | Signup Endpoint | Required Fields |
|------|----------------|-----------------|
| **CLIENT** | `/signup/client` | Basic info only |
| **LAWYER** | `/signup/lawyer` | + barNumber, specialization |
| **STUDENT** | `/signup/student` | + university, course |
| **EMPLOYEE** | `/signup` | Use generic with role="EMPLOYEE" |
| **ADMIN** | `/signup` | Use generic with role="ADMIN" |

---

## 🔍 Verify in Database

```sql
-- Check registered users
SELECT email, role, is_verified FROM lawyou_users;

-- Count by role
SELECT role, COUNT(*) FROM lawyou_users GROUP BY role;
```

---

## 🎉 Complete Test Script

```bash
#!/bin/bash
BASE_URL="http://localhost:2001/api/v1/auth"

echo "1. Register Client..."
curl -X POST $BASE_URL/signup/client -H 'Content-Type: application/json' \
  -d '{"firstName":"Client","lastName":"One","email":"client1@test.com","password":"Client@123","phoneNumber":"+919111111111"}'

echo -e "\n\n2. Login Client..."
curl -X POST $BASE_URL/login -H 'Content-Type: application/json' \
  -d '{"email":"client1@test.com","password":"Client@123"}'

echo -e "\n\n3. Register Lawyer..."
curl -X POST $BASE_URL/signup/lawyer -H 'Content-Type: application/json' \
  -d '{"firstName":"Lawyer","lastName":"One","email":"lawyer1@test.com","password":"Lawyer@123","phoneNumber":"+919222222222","city":"Mumbai","state":"Maharashtra","country":"India","barNumber":"MH/11111/2024","specialization":"Corporate Law"}'

echo -e "\n\n4. Login Lawyer..."
curl -X POST $BASE_URL/login -H 'Content-Type: application/json' \
  -d '{"email":"lawyer1@test.com","password":"Lawyer@123"}'

echo -e "\n\n5. Register Student..."
curl -X POST $BASE_URL/signup/student -H 'Content-Type: application/json' \
  -d '{"firstName":"Student","lastName":"One","email":"student1@test.com","password":"Student@123","phoneNumber":"+919333333333","university":"Delhi University","course":"LLB"}'

echo -e "\n\nDone! ✅"
```

Save as `test-auth.sh` and run: `chmod +x test-auth.sh && ./test-auth.sh`

---

**All APIs Ready! Start Testing!** 🚀
