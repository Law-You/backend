# 🎯 Simplified Signup Flow

## ✅ Philosophy: Minimal Signup, Complete Profile Later

**Signup** → Basic info only  
**Profile Completion** → Role-specific details

---

## 📝 Signup API (Minimal Required)

**Endpoint:** `POST /api/v1/auth/signup`

### Required Fields Only:
```json
{
  "name": "Full Name",
  "email": "user@example.com",
  "password": "anypassword",
  "phoneNumber": "1234567890",
  "role": "CLIENT|LAWYER|STUDENT"
}
```

---

## 🎯 Complete Flow Examples

### Client Flow

#### Step 1: Signup (Minimal)
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "Jane Client",
    "email": "jane@example.com",
    "password": "pass123",
    "phoneNumber": "9876543210",
    "role": "CLIENT"
  }'
```

#### Step 2: Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "jane@example.com",
    "password": "pass123"
  }'
```

#### Step 3: Complete Profile (Optional)
```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "bio": "Looking for legal consultation"
  }'
```

---

### Lawyer Flow

#### Step 1: Signup (Minimal)
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "John Lawyer",
    "email": "john@example.com",
    "password": "lawyer123",
    "phoneNumber": "1234567890",
    "role": "LAWYER"
  }'
```

#### Step 2: Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "john@example.com",
    "password": "lawyer123"
  }'
```

#### Step 3: Complete Lawyer Profile
```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "country": "India",
    "barNumber": "BAR123456",
    "specialization": "Criminal Law",
    "yearsOfExperience": 5,
    "bio": "Experienced criminal lawyer",
    "additionalSpecializations": "Tax Law, Property Law"
  }'
```

**Note:** For lawyers, you can add `barNumber` and `specialization` during signup OR later via profile completion.

---

### Student Flow

#### Step 1: Signup (Minimal)
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "Alex Student",
    "email": "alex@example.com",
    "password": "student123",
    "phoneNumber": "5555555555",
    "role": "STUDENT"
  }'
```

#### Step 2: Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "alex@example.com",
    "password": "student123"
  }'
```

#### Step 3: Complete Student Profile
```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer YOUR_JWT_TOKEN' \
  -d '{
    "city": "Bangalore",
    "state": "Karnataka",
    "country": "India",
    "university": "Harvard Law School",
    "course": "LLB",
    "yearOfStudy": "3rd Year",
    "expectedGraduation": "2027-05-15",
    "bio": "Final year law student"
  }'
```

---

## 📊 What Goes Where?

### Signup (Required + Basic Optional)
| Field | Required | Can Add Later |
|-------|----------|---------------|
| `name` | ✅ Yes | ❌ |
| `email` | ✅ Yes | ❌ |
| `password` | ✅ Yes | ❌ |
| `phoneNumber` | ✅ Yes | ❌ |
| `role` | ✅ Yes | ❌ |
| `city`, `state` | ❌ Optional | ✅ Yes |
| `barNumber` | ❌ Optional | ✅ Yes |
| `specialization` | ❌ Optional | ✅ Yes |
| `yearsOfExperience` | ❌ Optional | ✅ Yes |
| `university`, `course` | ❌ Optional | ✅ Yes |

### Profile Completion (All Optional)
- Location: `city`, `state`, `country`, `address`, `zipCode`
- Common: `bio`, `profilePicture`, `linkedinUrl`
- Lawyer: `barNumber`, `specialization`, `yearsOfExperience`, `additionalSpecializations`, `licenseDocument`
- Student: `university`, `course`, `yearOfStudy`, `expectedGraduation`

---

## 🎯 Recommended Approach

### For Quick Onboarding (Minimal)
```bash
# Just signup with basics
POST /api/v1/auth/signup
{
  "name": "User Name",
  "email": "email@example.com",
  "password": "pass",
  "phoneNumber": "1234567890",
  "role": "LAWYER"
}

# Complete profile later
POST /api/v1/profile/complete
{
  "city": "Mumbai",
  "state": "Maharashtra",
  "barNumber": "BAR123",
  "specialization": "Criminal Law"
}
```

### For Complete Onboarding (If You Have Data)
```bash
# Signup with optional fields
POST /api/v1/auth/signup
{
  "name": "User Name",
  "email": "email@example.com",
  "password": "pass",
  "phoneNumber": "1234567890",
  "role": "LAWYER",
  "city": "Mumbai",
  "state": "Maharashtra",
  "barNumber": "BAR123",
  "specialization": "Criminal Law",
  "yearsOfExperience": 5
}

# Optional: Add more details later
POST /api/v1/profile/complete
{
  "bio": "Experienced lawyer",
  "additionalSpecializations": "Tax Law"
}
```

---

## ✅ Best Practices

1. **Minimal Signup First**
   - Only collect: name, email, password, phone, role
   - Get user into the system quickly

2. **Complete Profile Later**
   - Better UX - don't overwhelm users
   - They can skip and come back
   - Can be done in app after login

3. **Check Profile Completion**
   - API returns `isProfileComplete: true/false`
   - Show "Complete Your Profile" banner if false
   - Guide users through completion

---

## 🔍 Profile Completion Status

The API automatically checks if profile is complete:

**CLIENT:** ✅ Complete if has `city`, `state`, `country`  
**LAWYER:** ✅ Complete if has location + `barNumber`, `specialization`  
**STUDENT:** ✅ Complete if has location + `university`, `course`

Get status from any profile API response:
```json
{
  "isProfileComplete": false
}
```

---

## 📝 Summary

**Signup API:**
- ✅ Use for: Basic account creation
- ✅ Required: name, email, password, phoneNumber, role
- ✅ Optional: Everything else (but not recommended)

**Profile Completion API:**
- ✅ Use for: Adding detailed information
- ✅ All fields optional
- ✅ Role-specific fields handled automatically
- ✅ Can be called multiple times to update

---

**Keep signup simple, complete profile later!** 🎯
