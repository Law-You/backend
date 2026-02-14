# 🔐 How JWT Authentication Works in Profile APIs

## 🎯 Your Question: How does profile complete API know which user without userId?

**Answer:** The user identity comes from the **JWT token** in the Authorization header!

---

## 📊 Complete Flow Diagram

```
1. User Login
   ↓
2. Server Returns JWT Token (contains user email)
   ↓
3. User Calls Profile API with JWT Token in Header
   ↓
4. Spring Security validates JWT Token
   ↓
5. Extracts email from JWT Token
   ↓
6. Controller receives Authentication object
   ↓
7. Gets email: authentication.getName()
   ↓
8. Service finds user by email in database
   ↓
9. Updates that user's record
```

---

## 🔍 Step-by-Step Example

### Step 1: Login and Get JWT Token

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "john@example.com",
    "password": "pass123"
  }'
```

**Response:**
```json
{
  "status": "SUCCESS",
  "data": {
    "userId": 5,
    "email": "john@example.com",
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJqb2huQGV4YW1wbGUuY29tIiwicm9sZSI6IkxBV1lFUiIsImV4cCI6MTY0MDk5NTIwMH0.xyz123..."
  }
}
```

**This JWT token contains:**
- User's email: `john@example.com`
- User's role: `LAWYER`
- Expiration time
- Signature for verification

---

### Step 2: Call Profile Complete API with JWT Token

```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...' \
  -d '{
    "city": "Mumbai",
    "state": "Maharashtra",
    "barNumber": "BAR123456"
  }'
```

**Notice:** No `userId` in the request body! It's in the JWT token!

---

## 🔧 How It Works in Code

### 1. Controller Receives Request

```java
@PostMapping("/complete")
public ResponseEntity<BaseResponse<ProfileResponse>> completeProfile(
        Authentication authentication,  // ← Spring injects this from JWT token
        @Valid @RequestBody CompleteProfileRequest request) {
    
    // Extract email from JWT token
    String email = authentication.getName(); // ← "john@example.com"
    
    // Pass email to service
    ProfileResponse profile = profileService.completeProfile(email, request);
    
    return ResponseEntity.ok(profile);
}
```

**Key Point:** `Authentication authentication` parameter is automatically populated by Spring Security after validating the JWT token!

---

### 2. Service Finds User by Email

```java
@Override
@Transactional
public ProfileResponse completeProfile(String email, CompleteProfileRequest request) {
    // Find user in database using email from JWT token
    User user = lawyouUserRepository.findByEmail(email)  // ← Query: WHERE email = 'john@example.com'
            .orElseThrow(() -> new ResponseException("User not found"));
    
    // Update user fields
    user.setCity(request.getCity());
    user.setState(request.getState());
    user.setBarNumber(request.getBarNumber());
    
    // Save to database
    return lawyouUserRepository.save(user);
}
```

---

## 🔒 Security Flow

### JWT Token Validation (Happens Automatically)

```
Request with JWT Token
    ↓
JwtAuthenticationFilter intercepts
    ↓
Validates JWT signature
    ↓
Checks expiration
    ↓
Extracts user email from token payload
    ↓
Creates Authentication object
    ↓
Sets in SecurityContext
    ↓
Controller method receives Authentication parameter
```

---

## 📝 What's Inside the JWT Token?

A JWT token has 3 parts (separated by dots):

```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJqb2huQGV4YW1wbGUuY29tIiwicm9sZSI6IkxBV1lFUiJ9.xyz123
│                                      │                                                         │
│                                      │                                                         │
Header                                 Payload (contains email, role)                          Signature
```

**Decoded Payload:**
```json
{
  "sub": "john@example.com",  ← User's email (used to identify user)
  "role": "LAWYER",
  "exp": 1640995200
}
```

---

## 🎯 Why This Approach?

### Benefits:

1. **No userId needed in request**
   - Cleaner API
   - User can't modify other users' profiles
   - Identity comes from secure token

2. **Stateless**
   - Server doesn't need to store session
   - Token contains all needed info
   - Scales better

3. **Secure**
   - User can only update their own profile
   - Token is cryptographically signed
   - Can't be forged

4. **Automatic**
   - Spring Security handles everything
   - No manual user lookup needed
   - Just use `authentication.getName()`

---

## 🔐 What If Token is Invalid?

### Scenario 1: Missing Token
```bash
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Content-Type: application/json' \
  -d '{"city": "Mumbai"}'
```

**Response:**
```json
{
  "status": "ERROR",
  "code": 401,
  "message": "Unauthorized - No token provided"
}
```

### Scenario 2: Expired Token
**Response:**
```json
{
  "status": "ERROR",
  "code": 401,
  "message": "Token expired"
}
```

### Scenario 3: Invalid Signature
**Response:**
```json
{
  "status": "ERROR",
  "code": 401,
  "message": "Invalid token signature"
}
```

---

## 📊 All Profile APIs Use Same Pattern

### Get Current User's Profile
```bash
GET /api/v1/profile
Authorization: Bearer {token}
```
**Uses:** `authentication.getName()` to get email → finds user

### Update Profile
```bash
PATCH /api/v1/profile
Authorization: Bearer {token}
```
**Uses:** `authentication.getName()` to get email → finds user

### Complete Profile
```bash
POST /api/v1/profile/complete
Authorization: Bearer {token}
```
**Uses:** `authentication.getName()` to get email → finds user

---

## 🎯 Summary

**Question:** How does API know which user without userId?

**Answer:**
1. JWT token in `Authorization` header contains user's email
2. Spring Security validates token and extracts email
3. Controller gets email via `authentication.getName()`
4. Service uses email to find user: `findByEmail(email)`
5. Updates that user's record in database

**Key Point:** The userId/email comes from the JWT token, not the request body!

---

## 🔍 How to Get JWT Token

```bash
# 1. Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "your@email.com",
    "password": "yourpassword"
  }'

# 2. Copy the "token" from response

# 3. Use it in Authorization header
curl -X POST http://localhost:8080/api/v1/profile/complete \
  -H 'Authorization: Bearer PASTE_TOKEN_HERE' \
  -H 'Content-Type: application/json' \
  -d '{"city": "Mumbai"}'
```

---

**The JWT token is like your ID card - it proves who you are!** 🎫
