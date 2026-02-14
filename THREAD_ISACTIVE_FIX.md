# 🔧 Fix: is_active Column Error

## ❌ Error

```json
{
    "error": "Internal Server Error",
    "message": "could not execute statement [Field 'is_active' doesn't have a default value]"
}
```

---

## ✅ Solution Applied

### **1. Updated Entity (ThreadDetailsDao.java)**

Added `@Builder.Default` and `columnDefinition`:
```java
@Builder.Default
@Column(name = "is_active", nullable = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
private Boolean isActive = true;
```

### **2. Updated Service (ThreadDetailsServiceImpl.java)**

Added null check to ensure `isActive` is always set:
```java
// Ensure isActive is set to true for new threads
if (threadDetails.getIsActive() == null) {
    threadDetails.setIsActive(true);
}
```

---

## 🗄️ Database Fix Required

You need to run this SQL on your database:

### **Option A: If column doesn't exist (New deployment)**
```sql
ALTER TABLE thread_details 
ADD COLUMN is_active BOOLEAN NOT NULL DEFAULT TRUE;
```

### **Option B: If column exists but has no default (Existing table)**
```sql
ALTER TABLE thread_details 
MODIFY COLUMN is_active BOOLEAN NOT NULL DEFAULT TRUE;
```

### **Option C: Update existing records**
```sql
-- Set all existing threads to active
UPDATE thread_details SET is_active = TRUE WHERE is_active IS NULL;
```

---

## 🚀 Quick Fix Steps

### **1. Connect to your database:**
```bash
mysql -h lawyou.cn2k0acc8r2u.eu-north-1.rds.amazonaws.com \
      -u admin \
      -p \
      lawyou
```

### **2. Run the SQL:**
```sql
-- Check current schema
DESCRIBE thread_details;

-- Add or modify the column
ALTER TABLE thread_details 
ADD COLUMN is_active BOOLEAN NOT NULL DEFAULT TRUE;

-- Verify
SELECT * FROM thread_details;
```

### **3. Restart your application:**
```bash
cd "/Users/AbinandhanS/Law you Backend"
mvn spring-boot:run -f dashboard/pom.xml
```

---

## 🧪 Test After Fix

### **Create Thread:**
```bash
curl -X POST http://localhost:8080/api/v1/threads/save \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": 1,
    "description": "Test thread after fix",
    "tags": "test"
  }'
```

**Expected:** Should work without errors and return `true`

### **Get All Threads:**
```bash
curl -X GET http://localhost:8080/api/v1/threads/get-all
```

**Expected:** Should show the new thread with `isActive: true`

---

## ⚙️ Alternative: Let Hibernate Create It

If you want Hibernate to create the column automatically:

### **1. Check application.properties:**
```properties
spring.jpa.hibernate.ddl-auto=update
```

### **2. Restart application:**
- Hibernate will detect the new field and add the column
- Default value will be set automatically

---

## 📋 What This Fix Does

**Before Fix:**
- ❌ `isActive` field exists in Java entity
- ❌ Database column missing or has no default
- ❌ INSERT fails because value not provided

**After Fix:**
- ✅ `@Builder.Default` ensures Java default value
- ✅ `columnDefinition` tells database to use default
- ✅ Service layer explicitly sets value if null
- ✅ Database column has default value
- ✅ INSERT works correctly

---

## 🎯 Summary

**Changes Made:**
1. ✅ Added `@Builder.Default` annotation
2. ✅ Added `columnDefinition = "BOOLEAN DEFAULT TRUE"`
3. ✅ Added null check in service layer
4. ✅ Created SQL script for database migration

**Action Required:**
- Run the SQL script on your database
- OR restart application (if using `ddl-auto=update`)

**Then test and it should work!** 🚀
