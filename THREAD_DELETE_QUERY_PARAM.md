# ✅ Thread Delete - Query Parameter Version

## 🎯 NEW: Delete with Query Parameter

Now you can pass the ID as a query parameter instead of in the URL path!

---

## 📍 Updated Delete Endpoint

### **POST with Query Parameter (Recommended)**
```
POST /api/v1/threads/delete?id={id}
```

**Example:**
```bash
curl -X POST "http://localhost:8080/api/v1/threads/delete?id=1"
```

---

## 🚀 RESTART & TEST

### **1. Restart Application:**
```bash
# Stop with Ctrl+C, then start:
cd "/Users/AbinandhanS/Law you Backend"
mvn spring-boot:run -f dashboard/pom.xml
```

### **2. Test with Query Parameter:**

```bash
# Create a thread
curl -X POST http://localhost:8080/api/v1/threads/save \
  -H 'Content-Type: application/json' \
  -d '{"userId": 1, "description": "Test thread", "tags": "test"}'

# Get all threads (note the ID)
curl -X GET http://localhost:8080/api/v1/threads/get-all

# Delete using query parameter
curl -X POST "http://localhost:8080/api/v1/threads/delete?id=1"

# Verify deletion
curl -X GET http://localhost:8080/api/v1/threads/get-all
```

---

## 📊 All Delete Options

| Method | Endpoint | Example |
|--------|----------|---------|
| POST | `/api/v1/threads/delete?id={id}` | `curl -X POST "http://localhost:8080/api/v1/threads/delete?id=1"` ⭐ **NEW** |
| DELETE | `/api/v1/threads/{id}` | `curl -X DELETE http://localhost:8080/api/v1/threads/1` |

---

## 💡 Query Parameter Format

**Important:** Use quotes when the URL has special characters:

✅ **Correct:**
```bash
curl -X POST "http://localhost:8080/api/v1/threads/delete?id=1"
```

❌ **Wrong:**
```bash
curl -X POST http://localhost:8080/api/v1/threads/delete?id=1
# May not work in some shells
```

---

## 🎯 Complete Example

```bash
# 1. Create thread
curl -X POST http://localhost:8080/api/v1/threads/save \
  -H 'Content-Type: application/json' \
  -d '{"userId": 1, "description": "My thread", "tags": "demo"}'
# Response: true

# 2. Get all threads
curl -X GET http://localhost:8080/api/v1/threads/get-all
# Response: [{"id": 5, "userId": 1, "description": "My thread", ...}]

# 3. Delete with query parameter
curl -X POST "http://localhost:8080/api/v1/threads/delete?id=5"
# Response: true

# 4. Verify it's gone
curl -X GET http://localhost:8080/api/v1/threads/get-all
# Response: [] (thread 5 is gone)
```

---

## ✅ All Thread Endpoints Summary

```bash
# CREATE
POST /api/v1/threads/save
Body: {"userId": 1, "description": "text", "tags": "tags"}

# READ
GET /api/v1/threads/get-all

# DELETE (Query Parameter) ⭐ NEW
POST /api/v1/threads/delete?id=1

# DELETE (Path Variable)
DELETE /api/v1/threads/1
```

---

**Restart your app and use the query parameter format:** `?id=1` 🚀
