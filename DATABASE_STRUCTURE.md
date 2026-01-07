# Database Structure - LawYou Booking System

## Table Conflicts Resolution

### Existing Tables (Do Not Modify)
The following tables are already in use by the existing system:

1. **`users`** - Used by `com.lawyou.dashboard.model.dao.Users`
   - Contains: firstName, lastName, phoneNumber, userName, email, password, role_ids, etc.
   - Used by: Authentication, User Management
   - Repository: `UserRepository` (for existing Users entity)

2. **`user_roles`** - Used by `com.lawyou.dashboard.model.dao.UserRolesDao`
   - Contains: role_name, permissions, etc.

3. **`employee_master`** - Used by `com.lawyou.dashboard.model.dao.EmployeeMasterDao`
   - Contains: Employee information

4. **`application_properties`** - Used by `com.lawyou.dashboard.model.dao.ApplicationPropertiesDao`
   - Contains: Application configuration properties

### New Booking System Tables
The following tables are created for the booking system and **do not conflict** with existing tables:

1. **`lawyou_users`** - Used by `com.lawyou.dashboard.model.entity.User`
   - Contains: Booking system users (clients, lawyers, students)
   - Fields: id, email, password, firstName, lastName, phoneNumber, role (enum), city, state, country, barNumber, specialization, etc.
   - Repository: `LawyouUserRepository`

2. **`legal_cases`** - Used by `com.lawyou.dashboard.model.entity.LegalCase`
   - Contains: Case postings by clients
   - Fields: id, client_id, title, description, caseType, city, state, country, minBudget, maxBudget, etc.
   - Repository: `LegalCaseRepository`

3. **`bids`** - Used by `com.lawyou.dashboard.model.entity.Bid`
   - Contains: Bids submitted by lawyers on cases
   - Fields: id, case_id, lawyer_id, amount, proposal, estimatedDuration, status, etc.
   - Repository: `BidRepository`

4. **`bookings`** - Used by `com.lawyou.dashboard.model.entity.Booking`
   - Contains: Booking information when client selects a lawyer (bid-based)
   - Fields: id, case_id, client_id, lawyer_id, bid_id, amount, serviceFee, lawyerAmount, status, etc.
   - Repository: `BookingRepository`

5. **`consultations`** - Used by `com.lawyou.dashboard.model.entity.Consultation`
   - Contains: Direct consultation bookings with lawyers (no case/bid required)
   - Fields: id, client_id, lawyer_id, consultationType, amount, serviceFee, lawyerAmount, status, scheduledDate, durationMinutes, meetingLocation, meetingLink, clientNotes, lawyerNotes, etc.
   - Repository: `ConsultationRepository`

6. **`payments`** - Used by `com.lawyou.dashboard.model.entity.Payment`
   - Contains: Payment transactions
   - Fields: id, booking_id, amount, serviceFee, lawyerAmount, commissionPercentage, status, transactionId, etc.
   - Repository: `PaymentRepository`

## Repository Separation

### Existing Repositories (For Existing System)
- **`UserRepository`** - Works with `Users` entity (from `model.dao` package)
  - Used by: `AuthServiceImpl`, `UserServiceImpl`, `CustomUserDetailsService`

### New Repositories (For Booking System)
- **`LawyouUserRepository`** - Works with `User` entity (from `model.entity` package)
  - Used by: `BookingService`, `CaseService`, `BidService`, `ConsultationService`, `LawyerService`

- **`LegalCaseRepository`** - Works with `LegalCase` entity
- **`BidRepository`** - Works with `Bid` entity
- **`BookingRepository`** - Works with `Booking` entity
- **`ConsultationRepository`** - Works with `Consultation` entity
- **`PaymentRepository`** - Works with `Payment` entity

## Entity Package Structure

### Existing Entities (`model.dao` package)
- `Users` → `users` table
- `UserRolesDao` → `user_roles` table
- `EmployeeMasterDao` → `employee_master` table
- `ApplicationPropertiesDao` → `application_properties` table

### New Booking Entities (`model.entity` package)
- `User` → `lawyou_users` table (renamed to avoid conflict)
- `LegalCase` → `legal_cases` table
- `Bid` → `bids` table
- `Booking` → `bookings` table (bid-based booking)
- `Consultation` → `consultations` table (direct booking)
- `Payment` → `payments` table

## Key Changes Made

1. **Renamed User Entity Table**: Changed from `users` to `lawyou_users` to avoid conflict with existing `users` table
2. **Created Separate Repository**: Created `LawyouUserRepository` for booking system users
3. **Restored Original UserRepository**: Restored `UserRepository` to work with existing `Users` entity
4. **Updated Service Imports**: Updated all booking services to use `LawyouUserRepository`

## Database Relationships

```
lawyou_users (User)
    ├── legal_cases (LegalCase) - client_id FK
    ├── bids (Bid) - lawyer_id FK
    ├── bookings (Booking) - client_id, lawyer_id FK
    └── consultations (Consultation) - client_id, lawyer_id FK

legal_cases (LegalCase)
    ├── bids (Bid) - case_id FK
    └── bookings (Booking) - case_id FK

bids (Bid)
    └── bookings (Booking) - bid_id FK

bookings (Booking)
    └── payments (Payment) - booking_id FK (one-to-one)

consultations (Consultation)
    └── payments (Payment) - consultation_id FK (one-to-one, optional)
```

## Notes

- The existing `users` table and `UserRepository` remain unchanged and functional
- The booking system uses a separate `lawyou_users` table
- All new tables use snake_case naming convention
- Foreign key relationships are properly defined
- No data migration needed - tables are separate

