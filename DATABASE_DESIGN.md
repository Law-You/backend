# LawYou Database Design - Unified User Table

## 📊 **Single Unified User Table: `lawyou_users`**

All users in the LawYou platform (Lawyers, Students, Clients, Employees, Admins) are stored in **ONE table** with role-based differentiation.

---

## 🗄️ **Table Structure**

### **`lawyou_users` Table**

| Column | Type | Required | Description |
|--------|------|----------|-------------|
| **id** | BIGINT | Yes | Primary key (auto-increment) |
| **email** | VARCHAR(255) | Yes | Unique email address (login) |
| **password** | VARCHAR(255) | Yes | BCrypt encrypted password |
| **first_name** | VARCHAR(255) | Yes | User's first name |
| **last_name** | VARCHAR(255) | Yes | User's last name |
| **phone_number** | VARCHAR(255) | Yes | Contact number |
| **role** | ENUM | Yes | USER ROLE (see below) |
| **sub_role** | VARCHAR(255) | No | Optional granular sub-role |
| | | | |
| **-- Location Fields --** | | | |
| **city** | VARCHAR(255) | No | City |
| **state** | VARCHAR(255) | No | State/Province |
| **country** | VARCHAR(255) | No | Country |
| **address** | VARCHAR(255) | No | Street address |
| **zip_code** | VARCHAR(255) | No | Postal code |
| | | | |
| **-- Lawyer Specific --** | | | |
| **bar_number** | VARCHAR(255) | No | Bar council registration |
| **specialization** | VARCHAR(255) | No | Legal specialization |
| **is_verified** | BOOLEAN | No | Lawyer verification status |
| **rating** | DOUBLE | No | Average rating (0-5) |
| **total_cases** | INTEGER | No | Number of cases handled |
| | | | |
| **-- Student Specific --** | | | |
| **university** | VARCHAR(255) | No | University name |
| **course** | VARCHAR(255) | No | Course/Program |
| | | | |
| **-- Employee Specific --** | | | |
| **employee_id** | VARCHAR(255) | No | Internal employee ID |
| **department** | VARCHAR(255) | No | Department (HR, Tech, etc.) |
| **designation** | VARCHAR(255) | No | Job title |
| | | | |
| **-- System Fields --** | | | |
| **is_active** | BOOLEAN | Yes | Account active status |
| **created_at** | DATETIME | Yes | Account creation timestamp |
| **updated_at** | DATETIME | Yes | Last update timestamp |

---

## 👥 **User Roles (Enum)**

```java
public enum UserRole {
    CLIENT,      // End users who need legal services
    LAWYER,      // Legal professionals providing services
    STUDENT,     // Law students (learning platform)
    EMPLOYEE,    // Internal employees/staff
    ADMIN        // System administrators
}
```

---

## 📋 **Role-Specific Fields Usage**

### **1. CLIENT (General User)**
Required fields:
- id, email, password, firstName, lastName, phoneNumber, role
- city, state, country (for location-based matching)

Optional fields:
- address, zipCode

**Example:**
```json
{
  "email": "john.client@example.com",
  "password": "encrypted",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "+919123456789",
  "role": "CLIENT",
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India"
}
```

---

### **2. LAWYER**
Required fields:
- All CLIENT fields +
- barNumber, specialization

Optional fields:
- isVerified (default: false)
- rating (default: 0.0)
- totalCases (default: 0)

**Example:**
```json
{
  "email": "sarah.lawyer@example.com",
  "password": "encrypted",
  "firstName": "Sarah",
  "lastName": "Patel",
  "phoneNumber": "+919876543210",
  "role": "LAWYER",
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India",
  "barNumber": "MH/12345/2015",
  "specialization": "Corporate Law",
  "isVerified": true,
  "rating": 4.8,
  "totalCases": 150
}
```

---

### **3. STUDENT**
Required fields:
- All CLIENT fields +
- university, course

**Example:**
```json
{
  "email": "student@example.com",
  "password": "encrypted",
  "firstName": "Rahul",
  "lastName": "Kumar",
  "phoneNumber": "+919988776655",
  "role": "STUDENT",
  "city": "Delhi",
  "state": "Delhi",
  "country": "India",
  "university": "Delhi University",
  "course": "LLB - 3rd Year"
}
```

---

### **4. EMPLOYEE**
Required fields:
- All CLIENT fields +
- employeeId

Optional fields:
- department, designation, subRole

**Example:**
```json
{
  "email": "employee@lawyou.com",
  "password": "encrypted",
  "firstName": "Priya",
  "lastName": "Sharma",
  "phoneNumber": "+919876543211",
  "role": "EMPLOYEE",
  "employeeId": "EMP001",
  "department": "Customer Support",
  "designation": "Support Manager",
  "subRole": "Senior",
  "city": "Bangalore",
  "state": "Karnataka",
  "country": "India"
}
```

---

### **5. ADMIN**
Required fields:
- All CLIENT fields

Optional fields:
- subRole (for different admin levels: "SUPER_ADMIN", "CONTENT_ADMIN", "SUPPORT_ADMIN")

**Example:**
```json
{
  "email": "admin@lawyou.com",
  "password": "encrypted",
  "firstName": "Admin",
  "lastName": "User",
  "phoneNumber": "+919999999999",
  "role": "ADMIN",
  "subRole": "SUPER_ADMIN",
  "city": "Mumbai",
  "state": "Maharashtra",
  "country": "India"
}
```

---

## 🔄 **Migration from Old Tables**

### **Deprecated Tables (TO BE REMOVED):**
1. ❌ `users` table
2. ❌ `employee_master` table

### **Current Active Table:**
✅ `lawyou_users` (unified table for ALL users)

### **Related Tables:**
- `bookings` - Links to `lawyou_users` (client_id, lawyer_id)
- `consultations` - Links to `lawyou_users` (client_id, lawyer_id)
- `payments` - Links to `bookings`

---

## 🎯 **Benefits of Unified Table**

1. **Single Source of Truth** - All users in one place
2. **Simplified Authentication** - One login system for all roles
3. **Easy Role Changes** - Update role field to change user type
4. **Consistent Data Model** - Same structure for common fields
5. **Efficient Queries** - No joins needed for user lookup
6. **Flexible Permissions** - Role + subRole for granular access
7. **Better Data Integrity** - Foreign keys reference one table

---

## 🔐 **Authentication & Authorization**

### **Login Flow:**
1. User provides email + password
2. System looks up in `lawyou_users` table
3. Verify password (BCrypt)
4. Generate JWT with role information
5. Frontend shows role-specific features

### **Role-Based Access:**
```java
// Example authorization check
if (user.getRole() == UserRole.LAWYER) {
    // Show lawyer dashboard
} else if (user.getRole() == UserRole.CLIENT) {
    // Show client dashboard
} else if (user.getRole() == UserRole.ADMIN) {
    // Show admin panel
}
```

---

## 📝 **Example Queries**

### **Get all lawyers:**
```sql
SELECT * FROM lawyou_users WHERE role = 'LAWYER' AND is_active = true;
```

### **Get verified lawyers in Mumbai:**
```sql
SELECT * FROM lawyou_users 
WHERE role = 'LAWYER' 
  AND is_verified = true 
  AND city = 'Mumbai' 
  AND is_active = true;
```

### **Get all clients:**
```sql
SELECT * FROM lawyou_users WHERE role = 'CLIENT' AND is_active = true;
```

### **Get employee by ID:**
```sql
SELECT * FROM lawyou_users 
WHERE role = 'EMPLOYEE' 
  AND employee_id = 'EMP001';
```

---

## 🚀 **API Endpoints**

### **User Management:**
- `POST /api/users/register` - Register any type of user
- `POST /api/v1/auth/login` - Login (all roles)
- `GET /api/users/profile` - Get current user profile
- `PUT /api/users/profile` - Update profile

### **Lawyer Specific:**
- `POST /api/lawyers` - Create lawyer account
- `GET /api/lawyers` - List all lawyers
- `GET /api/lawyers/search` - Search lawyers

### **Client Specific:**
- `POST /api/clients` - Create client account
- `GET /api/clients/{id}` - Get client details

### **Student Specific:**
- `POST /api/students` - Create student account
- `GET /api/students` - List students

### **Employee Specific:**
- `POST /api/employees` - Create employee account
- `GET /api/employees` - List employees

---

## 🔄 **Subile Field Usage**

The `subRole` field provides additional granularity:

| Role | Example SubRoles |
|------|-----------------|
| **LAWYER** | "SENIOR", "JUNIOR", "PARTNER" |
| **CLIENT** | "PREMIUM", "BASIC", "TRIAL" |
| **STUDENT** | "INTERN", "GRADUATE", "POSTGRAD" |
| **EMPLOYEE** | "MANAGER", "SENIOR", "JUNIOR" |
| **ADMIN** | "SUPER_ADMIN", "CONTENT_ADMIN", "SUPPORT_ADMIN" |

---

## ✅ **Migration Checklist**

- [x] Create unified User entity with all fields
- [x] Add EMPLOYEE role to UserRole enum
- [x] Add employee-specific fields (employeeId, department, designation)
- [x] Add subRole field for granular permissions
- [ ] Update EmployeeService to use User entity
- [ ] Deprecate Users and EmployeeMasterDao entities
- [ ] Drop old tables in production after migration
- [ ] Update all services to use LawyouUserRepository
- [ ] Create migration script for existing data

---

## 📚 **Next Steps**

1. **Test the unified structure** with dummy data
2. **Update Employee APIs** to use User entity
3. **Create Client and Student registration APIs**
4. **Remove deprecated tables** (users, employee_master)
5. **Update authentication** to handle all roles
6. **Implement role-based access control** (RBAC)

---

## 💡 **Pro Tips**

1. **Always check role** before performing role-specific operations
2. **Use nullable fields** for role-specific data
3. **Validate required fields** based on role during registration
4. **Index frequently queried columns** (role, city, email)
5. **Use subRole** for additional permissions without creating new roles

---

**Questions? Check the code in:**
- `User.java` - Main entity
- `UserRole.java` - Role enum
- `LawyouUserRepository.java` - Repository
- `LawyerService.java` - Example service using User entity
