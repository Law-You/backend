# 📋 Profile Completion API Guide

## 🎯 Overview

After signup, users can complete their profile with additional role-specific and common details.

**Endpoint:** `POST /api/v1/profile/complete`  
**Auth Required:** ✅ Yes (JWT token from login)

---

## 📝 Common Fields (All Roles)

These fields can be provided by any user:

```json
{
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "address": "123 Main Street",
  "zipCode": "400001",
  "bio": "Brief description about yourself",
  "profilePicture": "https://example.com/profile.jpg",
  "linkedinUrl": "https://linkedin.com/in/username"
}
```

---

## 👨‍⚖️ Role-Specific Fields

### For LAWYERS:
```json
{
  "additionalSpecializations": "Tax Law, Property Law",
  "licenseDocument": "https://example.com/license.pdf"
}
```

**Note:** This adds to existing specialization. If you signed up with "Criminal Law", adding "Tax Law" will result in "Criminal Law, Tax Law".

### For STUDENTS:
```json
{
  "yearOfStudy": "3rd Year",
  "expectedGraduation": "2027-05-15"
}
```

### For EMPLOYEES:
```json
{
  "department": "Legal",
  "designation": "Senior Associate",
  "joiningDate": "2025-01-15"
}
```

### For CLIENTS:
Only common fields (location, bio, etc.)

---

## 🚀 Complete Examples

### 1. Client Profile Completion

```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "address": "Flat 101, Marine Drive",
    "zipCode": "400002",
    "bio": "Looking for legal consultation services"
  }'
```

### 2. Lawyer Profile Completion

```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Delhi",
    "state": "Delhi",
    "country": "India",
    "address": "Law Chambers, Connaught Place",
    "zipCode": "110001",
    "bio": "Experienced criminal lawyer with 10+ years in practice",
    "additionalSpecializations": "Corporate Law, Tax Law",
    "licenseDocument": "https://drive.google.com/license.pdf",
    "linkedinUrl": "https://linkedin.com/in/johnlawyer"
  }'
```

### 3. Student Profile Completion

```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Bangalore",
    "state": "Karnataka",
    "country": "India",
    "bio": "Final year law student interested in corporate law",
    "yearOfStudy": "5th Year",
    "expectedGraduation": "2026-06-30",
    "linkedinUrl": "https://linkedin.com/in/alexstudent"
  }'
```

---

## 🎯 Complete Workflow

### Step 1: Signup
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "John Lawyer",
    "email": "john@example.com",
    "password": "pass123",
    "phoneNumber": "1234567890",
    "role": "LAWYER"
  }'
```

### Step 2: Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "john@example.com",
    "password": "pass123"
  }'
```

**Save the JWT token from response!**

### Step 3: Complete Profile
```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "barNumber": "BAR123456",
    "specialization": "Criminal Law",
    "bio": "Expert criminal lawyer"
  }'
```

### Step 4: View Profile
```bash
curl -X GET http://localhost:8080/api/v1/profile \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN'
```

---

## 📊 Profile Completion Status

The API automatically determines if a profile is complete based on role:

### CLIENT:
- ✅ Required: `city`, `state`, `country`

### LAWYER:
- ✅ Required: `city`, `state`, `country`, `barNumber`, `specialization`

### STUDENT:
- ✅ Required: `city`, `state`, `country`, `university`, `course`

### EMPLOYEE:
- ✅ Required: `city`, `state`, `country`, `department`, `designation`

---

## ✅ Success Response

```json
{
  "status": "SUCCESS",
  "code": 200,
  "message": "Profile updated successfully",
  "data": {
    "userId": 1,
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Lawyer",
    "phoneNumber": "1234567890",
    "role": "LAWYER",
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "barNumber": "BAR123456",
    "specialization": "Criminal Law, Tax Law",
    "isVerified": false,
    "rating": 0.0,
    "totalCases": 0,
    "isActive": true,
    "isProfileComplete": true
  }
}
```

---

## 🔄 Partial Updates

You can also use **PATCH** for partial updates:

```bash
curl -X PATCH http://localhost:8080/api/v1/profile \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "bio": "Updated bio only"
  }'
```

**Both PUT and PATCH work the same way!**

---

## 📌 Additional APIs

### Get Current Profile (Authenticated)
```bash
GET /api/v1/profile
Header: Authorization: Bearer {token}
```

### Get Any User's Profile (Public)
```bash
GET /api/v1/profile/{userId}
No authentication required
```

---

## 🔑 Getting JWT Token

**From Login Response:**
```json
{
  "status": "SUCCESS",
  "code": 200,
  "message": "Login successful",
  "data": {
    "userId": 1,
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJqb2huQGV4YW1wbGUuY29tIiwicm9sZSI6IkxBV1lFUiJ9..."
  }
}
```

**Use the `token` field in Authorization header:**
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

---

## ❌ Common Errors

### Missing JWT Token
```json
{
  "status": "ERROR",
  "code": 401,
  "message": "Unauthorized"
}
```

### Invalid Token
```json
{
  "status": "ERROR",
  "code": 401,
  "message": "Invalid or expired token"
}
```

### User Not Found
```json
{
  "status": "ERROR",
  "code": 400,
  "message": "User not found"
}
```

---

## 🎯 Quick Reference

| Endpoint | Method | Auth | Purpose |
|----------|--------|------|---------|
| `/api/v1/profile/complete` | POST | ✅ Yes | Complete profile with all details |
| `/api/v1/profile` | PATCH | ✅ Yes | Partial profile update |
| `/api/v1/profile` | GET | ✅ Yes | Get current user's profile |
| `/api/v1/profile/{userId}` | GET | ❌ No | Get any user's profile (public) |

---

## 💡 Best Practices

1. **Complete profile after signup** for better user experience
2. **Add barNumber and specialization during signup** for lawyers (saves a step)
3. **Use specific endpoints** for role-specific information
4. **Update profile as needed** using PATCH for single field updates
5. **Check `isProfileComplete`** flag in response to know completion status

---

**All fields are optional in the API, but role-specific fields are required for profile completion status!** ✅
