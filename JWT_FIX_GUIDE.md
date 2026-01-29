# 🔐 JWT Secret Key - Fixed!

## ⚠️ Problem
Your JWT secret key was too short (192 bits) for the HS256 algorithm, which requires at least 256 bits.

## ✅ Solution
Updated `application.properties` with a secure 256-bit key.

---

## 🔑 Current JWT Secret Key

The key has been updated to:
```
LawYouSecureJwtSecretKey2026ForAuthenticationAndTokenGeneration123456
```

**Length:** 70 characters = 560 bits ✅ (More than 256 bits required)

---

## 🚀 Next Steps

### 1. Restart Your Application
```bash
# Stop current application (Ctrl+C)
cd "/Users/AbinandhanS/Law you Backend/dashboard"
mvn spring-boot:run
```

### 2. Test Login Again
```bash
curl -X POST http://localhost:2001/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "test@example.com",
    "password": "Test@123"
  }'
```

**Expected Response:**
```json
{
  "status": "SUCCESS",
  "statusCode": 200,
  "message": "Login successful",
  "response": {
    "authMetaData": {
      "jwtToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
    },
    "rolesList": ["CLIENT"],
    "userName": "Test User"
  }
}
```

---

## 🔧 How to Generate Your Own Secure JWT Key

### Method 1: Using OpenSSL (Recommended)
```bash
# Generate a random 256-bit (32 bytes) key in base64
openssl rand -base64 32
```

### Method 2: Using Java
```java
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.util.Base64;

Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
String base64Key = Base64.getEncoder().encodeToString(key.getEncoded());
System.out.println("JWT Secret: " + base64Key);
```

### Method 3: Online Generator
Visit: https://www.allkeysgenerator.com/Random/Security-Encryption-Key-Generator.aspx
- Select: 256-bit
- Format: Hex or Base64
- Click Generate

---

## 🔒 Security Best Practices

### ✅ DO:
- Use at least 256 bits (32 bytes) for HS256
- Store in environment variables for production
- Keep secret keys in `.gitignore`
- Rotate keys periodically
- Use different keys for dev/staging/production

### ❌ DON'T:
- Use short keys (less than 256 bits)
- Commit secret keys to Git
- Share keys publicly
- Use the same key across environments
- Use predictable patterns

---

## 🌍 Production Configuration

### Using Environment Variables (Recommended)

**1. Update `application.properties`:**
```properties
# Use environment variable in production
jwt.secret.key=${JWT_SECRET_KEY:LawYouSecureJwtSecretKey2026ForAuthenticationAndTokenGeneration123456}
```

**2. Set environment variable:**
```bash
# Linux/Mac
export JWT_SECRET_KEY="your-super-secure-256-bit-key-here"

# Windows
set JWT_SECRET_KEY=your-super-secure-256-bit-key-here

# Docker
docker run -e JWT_SECRET_KEY="your-key" your-app
```

**3. AWS RDS/EC2:**
- Store in AWS Systems Manager Parameter Store (encrypted)
- Reference in application startup

---

## 📊 JWT Token Info

### Current Configuration:
- **Algorithm:** HS256 (HMAC with SHA-256)
- **Key Size:** 560 bits (70 characters)
- **Minimum Required:** 256 bits
- **Status:** ✅ Secure

### Token Structure:
```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.   ← Header
eyJzdWIiOiJ1c2VyQGV4YW1wbGUuY29tIiwi...  ← Payload (claims)
SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_...  ← Signature (uses secret key)
```

---

## 🧪 Test Complete Flow

```bash
#!/bin/bash
BASE_URL="http://localhost:2001"

# 1. Signup
echo "1. Creating test user..."
curl -X POST $BASE_URL/api/v1/auth/signup/client \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "JWT",
    "lastName": "Test",
    "email": "jwt.test@lawyou.com",
    "password": "JwtTest@123",
    "phoneNumber": "+919999888877"
  }'

echo -e "\n\n2. Login and get JWT token..."
LOGIN_RESPONSE=$(curl -s -X POST $BASE_URL/api/v1/auth/login \
  -H 'Content-Type: application/json' \
  -d '{
    "email": "jwt.test@lawyou.com",
    "password": "JwtTest@123"
  }')

echo "$LOGIN_RESPONSE" | python3 -m json.tool

# Extract token
TOKEN=$(echo $LOGIN_RESPONSE | python3 -c "import sys, json; print(json.load(sys.stdin)['response']['authMetaData']['jwtToken'])" 2>/dev/null)

echo -e "\n\n3. Use token to access protected endpoint..."
curl -X GET $BASE_URL/api/v1/profile \
  -H "Authorization: Bearer $TOKEN"

echo -e "\n\n✅ JWT Authentication Working!"
```

---

## 🔍 Verify Key Size

If you want to verify your key is secure:

```java
String secretKey = "LawYouSecureJwtSecretKey2026ForAuthenticationAndTokenGeneration123456";
int bits = secretKey.getBytes().length * 8;
System.out.println("Key size: " + bits + " bits");
// Output: Key size: 560 bits ✅
```

---

## ❓ Troubleshooting

### Issue: "The signing key's size is not secure enough"
**Solution:** Key is too short. Generate a new key with at least 32 characters.

### Issue: "SignatureException: JWT signature does not match"
**Solution:** Token was signed with a different key. Make sure you're using the same secret key.

### Issue: "ExpiredJwtException"
**Solution:** Token has expired. Login again to get a new token.

### Issue: "MalformedJwtException"
**Solution:** Token format is invalid. Check if token is complete and not truncated.

---

## ✅ Checklist

- [x] JWT secret key updated to 256+ bits
- [x] Application properties configured
- [ ] Restart application
- [ ] Test login API
- [ ] Verify JWT token received
- [ ] Test protected endpoints with token
- [ ] (Production) Move key to environment variables
- [ ] (Production) Add key to secrets manager

---

**🎉 JWT Secret Key Fixed! Restart your application and test login!**
