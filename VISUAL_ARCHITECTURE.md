# 🎨 LawYou Platform - Visual Architecture

## 📊 Unified User Table Structure

```
┌─────────────────────────────────────────────────────────────────┐
│                       LAWYOU_USERS TABLE                        │
│                    (Single Unified User Table)                  │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  CORE FIELDS (Required for ALL users):                         │
│  ├─ id (PK)                                                     │
│  ├─ email (UNIQUE)                                              │
│  ├─ password (BCrypt)                                           │
│  ├─ firstName                                                   │
│  ├─ lastName                                                    │
│  ├─ phoneNumber                                                 │
│  ├─ role (ENUM) ──────┐                                        │
│  ├─ subRole (optional) │                                        │
│  ├─ isActive           │                                        │
│  ├─ createdAt          │                                        │
│  └─ updatedAt          │                                        │
│                        │                                        │
│  LOCATION FIELDS:      │                                        │
│  ├─ city               │                                        │
│  ├─ state              │                                        │
│  ├─ country            │                                        │
│  ├─ address            │                                        │
│  └─ zipCode            │                                        │
│                        │                                        │
└────────────────────────┼────────────────────────────────────────┘
                         │
            ┌────────────┴────────────┐
            │    ROLE (ENUM)          │
            └────────────┬────────────┘
                         │
        ┌────────────────┼────────────────┬─────────────┬──────────────┐
        │                │                │             │              │
        ▼                ▼                ▼             ▼              ▼
    ┌───────┐       ┌────────┐      ┌─────────┐   ┌──────────┐   ┌───────┐
    │CLIENT │       │ LAWYER │      │ STUDENT │   │ EMPLOYEE │   │ ADMIN │
    └───┬───┘       └────┬───┘      └────┬────┘   └─────┬────┘   └───┬───┘
        │                │               │              │             │
        │                │               │              │             │
        │                ▼               ▼              ▼             │
        │         ┌──────────────┐  ┌──────────┐  ┌──────────┐      │
        │         │ • barNumber  │  │ • univ.  │  │ • empId  │      │
        │         │ • special.   │  │ • course │  │ • dept   │      │
        │         │ • verified   │  └──────────┘  │ • design │      │
        │         │ • rating     │                └──────────┘      │
        │         │ • totalCases │                                  │
        │         └──────────────┘                                  │
        │                                                            │
        └────────────────────────────────────────────────────────────┘
                          (No extra fields needed)

```

---

## 🔄 Data Flow

```
┌─────────────────┐
│   Registration  │
└────────┬────────┘
         │
         ▼
┌─────────────────────────────────┐
│  Choose Role:                   │
│  ○ CLIENT                       │
│  ○ LAWYER                       │
│  ○ STUDENT                      │
│  ○ EMPLOYEE                     │
│  ○ ADMIN                        │
└────────┬────────────────────────┘
         │
         ▼
┌─────────────────────────────────┐
│  Fill Role-Specific Fields      │
│  (Conditional based on role)    │
└────────┬────────────────────────┘
         │
         ▼
┌─────────────────────────────────┐
│  Validate & Encrypt Password    │
└────────┬────────────────────────┘
         │
         ▼
┌─────────────────────────────────┐
│  INSERT INTO lawyou_users       │
│  (role-specific fields=NULL     │
│   if not applicable)            │
└────────┬────────────────────────┘
         │
         ▼
┌─────────────────────────────────┐
│  Success! User Created          │
│  with role: [ROLE]              │
└─────────────────────────────────┘
```

---

## 🔐 Authentication Flow

```
┌──────────────┐
│ Login Screen │
└──────┬───────┘
       │
       ▼
┌──────────────────────┐
│ Enter Email+Password │
└──────┬───────────────┘
       │
       ▼
┌─────────────────────────────────────────┐
│ SELECT * FROM lawyou_users              │
│ WHERE email = ?                         │
└──────┬──────────────────────────────────┘
       │
       ▼
┌──────────────────────┐
│ Verify Password      │
│ (BCrypt compare)     │
└──────┬───────────────┘
       │
       ▼
┌──────────────────────────────────────────┐
│ Generate JWT Token with:                 │
│ • userId                                 │
│ • email                                  │
│ • role (LAWYER/CLIENT/STUDENT/etc.)      │
│ • permissions                            │
└──────┬───────────────────────────────────┘
       │
       ▼
┌──────────────────────┐
│ Return Token to User │
└──────┬───────────────┘
       │
       ▼
┌────────────────────────────────┐
│ Frontend Routes Based on Role: │
│                                │
│ LAWYER   → /lawyer/dashboard   │
│ CLIENT   → /client/dashboard   │
│ STUDENT  → /student/dashboard  │
│ EMPLOYEE → /employee/dashboard │
│ ADMIN    → /admin/dashboard    │
└────────────────────────────────┘
```

---

## 📋 Role-Based Field Matrix

```
┌──────────────┬────────┬────────┬─────────┬──────────┬───────┐
│    FIELD     │ CLIENT │ LAWYER │ STUDENT │ EMPLOYEE │ ADMIN │
├──────────────┼────────┼────────┼─────────┼──────────┼───────┤
│ id           │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
│ email        │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
│ password     │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
│ firstName    │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
│ lastName     │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
│ phoneNumber  │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
│ role         │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
│ subRole      │   ○    │   ○    │    ○    │    ○     │   ○   │
│ city         │   ○    │   ✓    │    ○    │    ○     │   ○   │
│ state        │   ○    │   ✓    │    ○    │    ○     │   ○   │
│ country      │   ○    │   ✓    │    ○    │    ○     │   ○   │
│ address      │   ○    │   ○    │    ○    │    ○     │   ○   │
│ zipCode      │   ○    │   ○    │    ○    │    ○     │   ○   │
├──────────────┼────────┼────────┼─────────┼──────────┼───────┤
│ barNumber    │   -    │   ✓    │    -    │    -     │   -   │
│ special.     │   -    │   ✓    │    -    │    -     │   -   │
│ isVerified   │   -    │   ✓    │    -    │    -     │   -   │
│ rating       │   -    │   ✓    │    -    │    -     │   -   │
│ totalCases   │   -    │   ✓    │    -    │    -     │   -   │
├──────────────┼────────┼────────┼─────────┼──────────┼───────┤
│ university   │   -    │   -    │    ✓    │    -     │   -   │
│ course       │   -    │   -    │    ✓    │    -     │   -   │
├──────────────┼────────┼────────┼─────────┼──────────┼───────┤
│ employeeId   │   -    │   -    │    -    │    ✓     │   -   │
│ department   │   -    │   -    │    -    │    ○     │   -   │
│ designation  │   -    │   -    │    -    │    ○     │   -   │
├──────────────┼────────┼────────┼─────────┼──────────┼───────┤
│ isActive     │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
│ createdAt    │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
│ updatedAt    │   ✓    │   ✓    │    ✓    │    ✓     │   ✓   │
└──────────────┴────────┴────────┴─────────┴──────────┴───────┘

Legend:
✓ = Required
○ = Optional
- = Not Used (NULL)
```

---

## 🗺️ Database Relationships

```
┌─────────────────────┐
│   lawyou_users      │
│   (Unified Table)   │
├─────────────────────┤
│ PK: id              │
│ UK: email           │
│ role: ENUM          │
└──────┬──────────────┘
       │
       │ (Referenced by)
       │
       ├────────────────────────────────┐
       │                                │
       ▼                                ▼
┌──────────────┐              ┌─────────────────┐
│  bookings    │              │ consultations   │
├──────────────┤              ├─────────────────┤
│ FK: client_id│              │ FK: client_id   │
│ FK: lawyer_id│              │ FK: lawyer_id   │
└──────┬───────┘              └─────────────────┘
       │
       │ (Referenced by)
       │
       ▼
┌──────────────┐
│  payments    │
├──────────────┤
│ FK: booking_id│
└──────────────┘
```

---

## 🎯 Registration Examples

### **CLIENT Registration:**
```json
POST /api/users/register
{
  "email": "client@example.com",
  "password": "SecurePass@123",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "+919123456789",
  "role": "CLIENT",
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India"
}
```

### **LAWYER Registration:**
```json
POST /api/lawyers
{
  "email": "lawyer@example.com",
  "password": "LawyerPass@123",
  "firstName": "Sarah",
  "lastName": "Patel",
  "phoneNumber": "+919876543210",
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "barNumber": "MH/12345/2015",
  "specialization": "Corporate Law",
  "isVerified": false
}
```

### **STUDENT Registration:**
```json
POST /api/students
{
  "email": "student@example.com",
  "password": "StudentPass@123",
  "firstName": "Rahul",
  "lastName": "Kumar",
  "phoneNumber": "+919988776655",
  "role": "STUDENT",
  "university": "Delhi University",
  "course": "LLB - 3rd Year",
  "city": "Delhi"
}
```

### **EMPLOYEE Registration:**
```json
POST /api/employee/add
{
  "name": "Priya Sharma",
  "email": "employee@lawyou.com",
  "mobileNumber": "+919876543211",
  "password": "EmpPass@123",
  "roleMasterId": 1,
  "status": 1
}

// Stored as:
{
  "role": "EMPLOYEE",
  "employeeId": "EMP1706123456789",
  "firstName": "Priya",
  "lastName": "Sharma",
  ...
}
```

---

## 📈 SubRole Usage Examples

```
LAWYER:
├─ subRole: "PARTNER"     (Senior lawyer, high authority)
├─ subRole: "SENIOR"      (Experienced lawyer)
├─ subRole: "JUNIOR"      (New lawyer)
└─ subRole: "INTERN"      (Learning phase)

CLIENT:
├─ subRole: "PREMIUM"     (Paid subscription)
├─ subRole: "BASIC"       (Free tier)
└─ subRole: "TRIAL"       (Trial period)

STUDENT:
├─ subRole: "INTERN"      (Internship phase)
├─ subRole: "GRADUATE"    (Recent graduate)
└─ subRole: "POSTGRAD"    (Post-graduate student)

EMPLOYEE:
├─ subRole: "MANAGER"     (Management level)
├─ subRole: "SENIOR"      (Senior level)
└─ subRole: "JUNIOR"      (Junior level)

ADMIN:
├─ subRole: "SUPER_ADMIN"    (Full access)
├─ subRole: "CONTENT_ADMIN"  (Content management)
└─ subRole: "SUPPORT_ADMIN"  (Support management)
```

---

## 🔄 Migration Path

```
OLD STRUCTURE:                    NEW STRUCTURE:
┌─────────────┐                   ┌─────────────┐
│   users     │───┐               │             │
├─────────────┤   │               │             │
│employee_mstr│───┼─Migrate───▶   │ lawyou_users│
├─────────────┤   │               │  (unified)  │
│lawyou_users │───┘               │             │
└─────────────┘                   └─────────────┘
   (3 tables)                        (1 table)
```

**Migration Steps:**
1. ✅ Create unified User entity with all fields
2. ✅ Add EMPLOYEE role to UserRole enum
3. ✅ Update services to use unified table
4. ⏳ Migrate existing data (if any)
5. ⏳ Drop old tables
6. ⏳ Remove old entity classes

---

## 🎯 Query Examples

### **Get all lawyers in Mumbai:**
```sql
SELECT * FROM lawyou_users
WHERE role = 'LAWYER'
  AND city = 'Mumbai'
  AND is_active = true
  AND is_verified = true
ORDER BY rating DESC;
```

### **Get all employees in Tech department:**
```sql
SELECT * FROM lawyou_users
WHERE role = 'EMPLOYEE'
  AND department = 'Tech'
  AND is_active = true;
```

### **Get premium clients:**
```sql
SELECT * FROM lawyou_users
WHERE role = 'CLIENT'
  AND sub_role = 'PREMIUM'
  AND is_active = true;
```

### **Get all admins:**
```sql
SELECT * FROM lawyou_users
WHERE role = 'ADMIN'
  AND is_active = true;
```

---

## 🎉 Result

**ONE TABLE TO RULE THEM ALL!** 👑

```
           lawyou_users
      /       |       \
     /        |        \
LAWYERS   STUDENTS   CLIENTS
    |        |          |
EMPLOYEES  ADMINS  (All Users)
```

**Simple. Clean. Efficient. Scalable.** ✨
