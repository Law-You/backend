# 🚀 Simplified Signup API Examples

**Endpoint:** `POST /api/v1/auth/signup`

---

## ✅ What Changed

- ✅ **Flexible name field**: Use `name` OR `firstName`+`lastName`
- ✅ **No strict password validation**: Any password works (min 1 char)
- ✅ **Optional role-specific fields**: `barNumber`, `specialization`, `university`, `course` are now optional

---

## 📝 Minimal Required Fields

```json
{
  "name": "Full Name",          // OR use firstName + lastName
  "email": "user@example.com",
  "password": "anypassword",
  "phoneNumber": "1234567890",
  "role": "CLIENT"              // CLIENT, LAWYER, or STUDENT
}
```

---

## 🎯 Examples

### 1. Client Signup (Minimal)
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "Jane Client",
    "email": "jane@example.com",
    "password": "vishnu@123",
    "phoneNumber": "9876543210",
    "role": "CLIENT"
  }'
```

### 2. Lawyer Signup (With Optional Fields)
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "John Lawyer",
    "email": "john@example.com",
    "password": "password123",
    "phoneNumber": "1234567890",
    "role": "LAWYER",
    "barNumber": "BAR123456",
    "specialization": "Criminal Law",
    "yearsOfExperience": 5,
    "city": "Mumbai",
    "state": "Maharashtra"
  }'
```

### 3. Student Signup
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "Alex Student",
    "email": "alex@example.com",
    "password": "student123",
    "phoneNumber": "5555555555",
    "role": "STUDENT",
    "university": "Harvard Law",
    "course": "LLB"
  }'
```

### 4. Using firstName + lastName (Alternative)
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "password": "pass123",
    "phoneNumber": "1231231234",
    "role": "CLIENT"
  }'
```

---

## 📊 Field Reference

### Required Fields (All Roles)
| Field | Type | Description |
|-------|------|-------------|
| `name` | String | Full name (will be split) **OR** use firstName+lastName |
| `firstName` | String | First name (if not using `name`) |
| `lastName` | String | Last name (if not using `name`) |
| `email` | String | Valid email address |
| `password` | String | User password (no restrictions) |
| `phoneNumber` | String | Contact number |
| `role` | String | `CLIENT`, `LAWYER`, or `STUDENT` |

### Optional Fields (All Roles)
| Field | Type | Description |
|-------|------|-------------|
| `city` | String | City name |
| `state` | String | State name |
| `country` | String | Country name |
| `address` | String | Full address |
| `zipCode` | String | Postal code |

### Optional Fields (Lawyers Only)
| Field | Type | Description |
|-------|------|-------------|
| `barNumber` | String | Bar registration number |
| `specialization` | String | Legal specialization |
| `yearsOfExperience` | Integer | Years of legal practice |

### Optional Fields (Students Only)
| Field | Type | Description |
|-------|------|-------------|
| `university` | String | University name |
| `course` | String | Course name |

---

## ✅ Success Response

```json
{
  "status": "SUCCESS",
  "code": 201,
  "message": "Account created successfully",
  "data": {
    "userId": 1,
    "email": "user@example.com",
    "firstName": "Jane",
    "lastName": "Client",
    "role": "CLIENT",
    "message": "Account created successfully",
    "isVerified": true
  }
}
```

---

## ❌ Error Responses

### Email Already Exists
```json
{
  "status": "ERROR",
  "code": 400,
  "message": "Email already registered",
  "data": null
}
```

### Missing Required Fields
```json
{
  "status": "ERROR",
  "code": 400,
  "message": "Either 'name' or 'firstName' and 'lastName' must be provided",
  "data": null
}
```

### Invalid Role
```json
{
  "status": "ERROR",
  "code": 400,
  "message": "Invalid role. Must be one of: CLIENT, LAWYER, STUDENT",
  "data": null
}
```

---

## 🔄 Name Field Handling

**How `name` is split:**

| Input | firstName | lastName |
|-------|-----------|----------|
| `"John Doe"` | `John` | `Doe` |
| `"Jane Mary Smith"` | `Jane` | `Mary Smith` |
| `"Alex"` | `Alex` | `Alex` |

**Tip:** For single-word names, both firstName and lastName will be the same.

---

## 🎯 Quick Test

```bash
# Restart application first!
cd "/Users/AbinandhanS/Law you Backend"
mvn spring-boot:run -f dashboard/pom.xml

# Then test signup (in another terminal)
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "password": "test123",
    "phoneNumber": "1234567890",
    "role": "CLIENT"
  }'

# Test login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test@example.com",
    "password": "test123"
  }'
```

---

**Now it works exactly like the removed separate signup APIs!** 🎉
