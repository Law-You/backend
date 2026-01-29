# LawYou Booking System - Database Schema Documentation

## Overview
This document provides a comprehensive description of all database tables, columns, use cases, and relationships for the LawYou booking system. The system enables clients to post legal cases, lawyers to submit bids, and facilitates secure booking and payment processing.

---

## Table of Contents
1. [lawyou_users](#1-lawyou_users)
2. [legal_cases](#2-legal_cases)
3. [bids](#3-bids)
4. [bookings](#4-bookings)
5. [consultations](#5-consultations)
6. [payments](#6-payments)
7. [Enums Reference](#enums-reference)
8. [Table Relationships](#table-relationships)

---

## 1. lawyou_users

### Purpose
Stores user information for the LawYou booking platform. Supports multiple user roles: clients (who need legal services), lawyers (who provide services), and students (who learn from the platform).

### Use Cases
- User registration and authentication
- Profile management for clients, lawyers, and students
- Location-based lawyer search
- Lawyer verification and rating system
- Student profile tracking for educational features

### Columns

| Column Name | Data Type | Constraints | Description |
|------------|-----------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for each user |
| `email` | VARCHAR | NOT NULL, UNIQUE | User's email address (used for login) |
| `password` | VARCHAR | NOT NULL | Encrypted password for authentication |
| `first_name` | VARCHAR | NOT NULL | User's first name |
| `last_name` | VARCHAR | NOT NULL | User's last name |
| `phone_number` | VARCHAR | NOT NULL | Contact phone number |
| `role` | ENUM | NOT NULL | User role: CLIENT, LAWYER, STUDENT, ADMIN |
| `city` | VARCHAR | NOT NULL | User's city (for location-based matching) |
| `state` | VARCHAR | NOT NULL | User's state/province |
| `country` | VARCHAR | NOT NULL | User's country |
| `address` | VARCHAR | NULL | Full street address (optional) |
| `zip_code` | VARCHAR | NULL | Postal/ZIP code (optional) |
| `bar_number` | VARCHAR | NULL | Lawyer's bar association number (lawyer only) |
| `specialization` | VARCHAR | NULL | Lawyer's area of specialization (lawyer only) |
| `is_verified` | BOOLEAN | DEFAULT FALSE | Whether lawyer is verified by platform (lawyer only) |
| `rating` | DOUBLE | NULL | Average rating from clients (lawyer only, 0-5 scale) |
| `total_cases` | INT | NULL | Total number of cases handled (lawyer only) |
| `university` | VARCHAR | NULL | University name (student only) |
| `course` | VARCHAR | NULL | Course/degree program (student only) |
| `created_at` | TIMESTAMP | NOT NULL | Record creation timestamp |
| `updated_at` | TIMESTAMP | NOT NULL | Last update timestamp |
| `is_active` | BOOLEAN | DEFAULT TRUE | Whether the account is active |

### Notes
- `role` determines which optional fields are relevant (lawyer fields vs student fields)
- Location fields (`city`, `state`, `country`) are used for matching clients with nearby lawyers
- `is_verified` helps clients identify trusted lawyers
- `rating` and `total_cases` help clients evaluate lawyer experience

---

## 2. legal_cases

### Purpose
Stores legal case postings created by clients. Clients post their legal requirements with location and case type, allowing lawyers to discover and bid on relevant cases.

### Use Cases
- Client posts a new legal case requirement
- Location-based case discovery for lawyers
- Case type filtering (civil, criminal, family, corporate, etc.)
- Budget range matching
- Anonymous case posting for privacy
- Case status tracking (open/closed)

### Columns

| Column Name | Data Type | Constraints | Description |
|------------|-----------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for each case |
| `client_id` | BIGINT | NOT NULL, FOREIGN KEY → lawyou_users(id) | Reference to the client who posted the case |
| `title` | VARCHAR | NOT NULL | Brief title/summary of the case |
| `description` | TEXT | NOT NULL | Detailed description of the legal requirement |
| `case_type` | ENUM | NOT NULL | Type of case: CIVIL, CRIMINAL, FAMILY, CORPORATE, PROPERTY, LABOR, TAX, INTELLECTUAL_PROPERTY, OTHER |
| `city` | VARCHAR | NOT NULL | City where legal services are needed |
| `state` | VARCHAR | NOT NULL | State/province where services are needed |
| `country` | VARCHAR | NOT NULL | Country where services are needed |
| `min_budget` | DECIMAL(10,2) | NULL | Minimum budget client is willing to pay |
| `max_budget` | DECIMAL(10,2) | NULL | Maximum budget client is willing to pay |
| `is_open` | BOOLEAN | DEFAULT TRUE | Whether the case is open for new bids |
| `is_anonymous` | BOOLEAN | DEFAULT FALSE | Whether client information should be hidden |
| `created_at` | TIMESTAMP | NOT NULL | Case posting timestamp |
| `updated_at` | TIMESTAMP | NOT NULL | Last update timestamp |
| `closed_at` | TIMESTAMP | NULL | When the case was closed (booking created) |

### Notes
- `is_open` is set to FALSE when a booking is created
- `is_anonymous` allows clients to post sensitive cases without revealing identity
- Location fields enable location-based case discovery
- Budget range helps lawyers determine if they should bid

---

## 3. bids

### Purpose
Stores bids/proposals submitted by lawyers on legal cases. Lawyers can view open cases and submit competitive bids with their proposed fee and approach.

### Use Cases
- Lawyer submits a bid on an open case
- Client compares multiple bids from different lawyers
- Bid status tracking (pending, accepted, rejected, withdrawn)
- Proposal and estimated duration tracking
- Preventing duplicate bids from same lawyer

### Columns

| Column Name | Data Type | Constraints | Description |
|------------|-----------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for each bid |
| `case_id` | BIGINT | NOT NULL, FOREIGN KEY → legal_cases(id) | Reference to the legal case |
| `lawyer_id` | BIGINT | NOT NULL, FOREIGN KEY → lawyou_users(id) | Reference to the lawyer submitting the bid |
| `amount` | DECIMAL(10,2) | NOT NULL | Proposed fee amount |
| `proposal` | TEXT | NULL | Detailed proposal explaining approach and expertise |
| `estimated_duration` | VARCHAR | NULL | Estimated time to complete the case (e.g., "2-3 months") |
| `status` | ENUM | NOT NULL, DEFAULT 'PENDING' | Bid status: PENDING, ACCEPTED, REJECTED, WITHDRAWN |
| `created_at` | TIMESTAMP | NOT NULL | Bid submission timestamp |
| `updated_at` | TIMESTAMP | NOT NULL | Last update timestamp |

### Notes
- Only one bid per lawyer per case is allowed
- `status` changes to ACCEPTED when client creates a booking with this bid
- `proposal` helps clients understand lawyer's approach and expertise
- `estimated_duration` helps clients plan their timeline

---

## 4. bookings

### Purpose
Stores booking records when a client selects a lawyer's bid. This is the central record that tracks the relationship between client, lawyer, case, and bid, along with payment and contact release information.

### Use Cases
- Client creates a booking after selecting a lawyer's bid
- Track booking status throughout the service lifecycle
- Manage contact information release (privacy feature)
- Schedule meetings and track completion
- Calculate and track service fees and lawyer payments

### Columns

| Column Name | Data Type | Constraints | Description |
|------------|-----------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for each booking |
| `case_id` | BIGINT | NOT NULL, FOREIGN KEY → legal_cases(id) | Reference to the legal case |
| `client_id` | BIGINT | NOT NULL, FOREIGN KEY → lawyou_users(id) | Reference to the client |
| `lawyer_id` | BIGINT | NOT NULL, FOREIGN KEY → lawyou_users(id) | Reference to the selected lawyer |
| `bid_id` | BIGINT | NOT NULL, FOREIGN KEY → bids(id), UNIQUE | Reference to the accepted bid |
| `amount` | DECIMAL(10,2) | NOT NULL | Total booking amount (from bid) |
| `service_fee` | DECIMAL(10,2) | NULL | Platform commission (10% of amount) |
| `lawyer_amount` | DECIMAL(10,2) | NULL | Amount lawyer receives (amount - service_fee) |
| `status` | ENUM | NOT NULL, DEFAULT 'PENDING' | Booking status: PENDING, ACCEPTED, REJECTED, COMPLETED, CANCELLED |
| `scheduled_date` | TIMESTAMP | NULL | Scheduled meeting/consultation date |
| `meeting_location` | VARCHAR | NULL | Physical or virtual meeting location |
| `client_contact_released` | BOOLEAN | DEFAULT FALSE | Whether client contact info is released to lawyer |
| `lawyer_contact_released` | BOOLEAN | DEFAULT FALSE | Whether lawyer contact info is released to client |
| `created_at` | TIMESTAMP | NOT NULL | Booking creation timestamp |
| `updated_at` | TIMESTAMP | NOT NULL | Last update timestamp |
| `completed_at` | TIMESTAMP | NULL | When the booking was marked as completed |

### Notes
- `service_fee` is calculated as 10% of the booking amount
- `lawyer_amount` = `amount` - `service_fee`
- Contact release flags ensure privacy until payment is confirmed
- `status` tracks the booking lifecycle from creation to completion
- When booking is created, the case is automatically closed (`is_open` = FALSE)

---

## 5. consultations

### Purpose
Stores direct consultation bookings between clients and lawyers. This allows clients to book immediate consultations with lawyers without posting a case or going through the bidding process.

### Use Cases
- Client books a direct video/phone/in-person consultation with a lawyer
- Lawyer accepts or rejects consultation requests
- Schedule and manage consultation meetings
- Track consultation completion and payment
- Support multiple consultation types (video, phone, in-person, chat)
- Facilitate quick legal advice or initial case assessment

### Columns

| Column Name | Data Type | Constraints | Description |
|------------|-----------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for each consultation |
| `client_id` | BIGINT | NOT NULL, FOREIGN KEY → lawyou_users(id) | Reference to the client booking the consultation |
| `lawyer_id` | BIGINT | NOT NULL, FOREIGN KEY → lawyou_users(id) | Reference to the lawyer providing consultation |
| `consultation_type` | VARCHAR | NOT NULL | Type of consultation: VIDEO_CALL, PHONE_CALL, IN_PERSON, CHAT |
| `amount` | DECIMAL(10,2) | NOT NULL | Total consultation fee |
| `service_fee` | DECIMAL(10,2) | NULL | Platform commission (10% of amount) |
| `lawyer_amount` | DECIMAL(10,2) | NULL | Amount lawyer receives (amount - service_fee) |
| `status` | ENUM | NOT NULL, DEFAULT 'PENDING' | Consultation status: PENDING, ACCEPTED, REJECTED, COMPLETED, CANCELLED |
| `scheduled_date` | TIMESTAMP | NULL | Scheduled date and time for consultation |
| `duration_minutes` | INT | NULL | Duration of consultation in minutes |
| `meeting_location` | VARCHAR | NULL | Physical location for in-person consultations |
| `meeting_link` | VARCHAR | NULL | Video/phone meeting link (e.g., Zoom, Google Meet) |
| `client_notes` | TEXT | NULL | Client's description of what they need help with |
| `lawyer_notes` | TEXT | NULL | Lawyer's notes after completing consultation |
| `client_contact_released` | BOOLEAN | DEFAULT FALSE | Whether client contact info is released to lawyer |
| `lawyer_contact_released` | BOOLEAN | DEFAULT FALSE | Whether lawyer contact info is released to client |
| `created_at` | TIMESTAMP | NOT NULL | Consultation booking creation timestamp |
| `updated_at` | TIMESTAMP | NOT NULL | Last update timestamp |
| `completed_at` | TIMESTAMP | NULL | When the consultation was marked as completed |

### Notes
- `consultation_type` determines the format of the meeting
- `meeting_link` is used for VIDEO_CALL and PHONE_CALL types
- `meeting_location` is used for IN_PERSON consultations
- `service_fee` is calculated as 10% of the consultation amount
- `duration_minutes` helps both parties plan their schedule
- Contact release flags ensure privacy until payment is confirmed
- No case or bid required - this is a direct booking system

---

## 6. payments

### Purpose
Stores payment transaction records for bookings. Tracks payment processing, commission calculation, and payment gateway integration.

### Use Cases
- Process payment when client confirms booking
- Track payment status (pending, processing, completed, failed, refunded)
- Store transaction IDs for payment gateway reconciliation
- Calculate and record commission/service fees
- Payment history and audit trail

### Columns

| Column Name | Data Type | Constraints | Description |
|------------|-----------|-------------|-------------|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for each payment |
| `booking_id` | BIGINT | NOT NULL, FOREIGN KEY → bookings(id), UNIQUE | Reference to the booking (one-to-one relationship) |
| `amount` | DECIMAL(10,2) | NOT NULL | Total payment amount |
| `service_fee` | DECIMAL(10,2) | NULL | Platform commission amount |
| `lawyer_amount` | DECIMAL(10,2) | NULL | Amount to be paid to lawyer |
| `commission_percentage` | DECIMAL(5,2) | DEFAULT 10.00 | Commission percentage (default 10%) |
| `status` | ENUM | NOT NULL, DEFAULT 'PENDING' | Payment status: PENDING, PROCESSING, COMPLETED, FAILED, REFUNDED |
| `payment_method` | VARCHAR | NULL | Payment method used (e.g., CREDIT_CARD, DEBIT_CARD, BANK_TRANSFER) |
| `transaction_id` | VARCHAR | NULL, UNIQUE | Unique transaction ID from payment gateway |
| `payment_gateway` | VARCHAR | NULL | Payment gateway used (e.g., STRIPE, PAYPAL, RAZORPAY) |
| `paid_at` | TIMESTAMP | NULL | When payment was successfully completed |
| `created_at` | TIMESTAMP | NOT NULL | Payment record creation timestamp |
| `updated_at` | TIMESTAMP | NOT NULL | Last update timestamp |

### Notes
- One-to-one relationship with bookings (one payment per booking)
- `transaction_id` is unique and used for payment gateway reconciliation
- `commission_percentage` is configurable (default 10%)
- `status` tracks payment processing workflow
- When payment is COMPLETED, contact information is typically released

---

## Enums Reference

### UserRole
- **CLIENT**: Users who need legal services
- **LAWYER**: Users who provide legal services
- **STUDENT**: Users learning from the platform
- **ADMIN**: Platform administrators

### CaseType
- **CIVIL**: Civil law cases
- **CRIMINAL**: Criminal law cases
- **FAMILY**: Family law cases (divorce, custody, etc.)
- **CORPORATE**: Corporate/business law cases
- **PROPERTY**: Property law cases
- **LABOR**: Labor/employment law cases
- **TAX**: Tax law cases
- **INTELLECTUAL_PROPERTY**: IP law cases
- **OTHER**: Other types of cases

### BidStatus
- **PENDING**: Bid submitted, awaiting client decision
- **ACCEPTED**: Bid accepted by client (booking created)
- **REJECTED**: Bid rejected by client
- **WITHDRAWN**: Bid withdrawn by lawyer

### BookingStatus
- **PENDING**: Booking created, awaiting payment
- **ACCEPTED**: Payment completed, booking accepted
- **REJECTED**: Booking rejected
- **COMPLETED**: Legal services completed
- **CANCELLED**: Booking cancelled

### PaymentStatus
- **PENDING**: Payment initiated, awaiting processing
- **PROCESSING**: Payment being processed by gateway
- **COMPLETED**: Payment successfully completed
- **FAILED**: Payment failed
- **REFUNDED**: Payment refunded

---

## Table Relationships

### Entity Relationship Diagram (Text Representation)

```
lawyou_users (User)
    ├── legal_cases (LegalCase) [One-to-Many via client_id]
    ├── bids (Bid) [One-to-Many via lawyer_id]
    ├── bookings (Booking) [One-to-Many via client_id]
    ├── bookings (Booking) [One-to-Many via lawyer_id]
    ├── consultations (Consultation) [One-to-Many via client_id]
    └── consultations (Consultation) [One-to-Many via lawyer_id]

legal_cases (LegalCase)
    ├── bids (Bid) [One-to-Many via case_id]
    └── bookings (Booking) [One-to-Many via case_id]

bids (Bid)
    └── bookings (Booking) [One-to-One via bid_id]

bookings (Booking)
    └── payments (Payment) [One-to-One via booking_id]

consultations (Consultation)
    └── payments (Payment) [One-to-One via consultation_id] (optional)
```

### Foreign Key Relationships

1. **legal_cases.client_id** → **lawyou_users.id**
   - Many cases belong to one client
   - Cascade: DELETE RESTRICT (cannot delete client with active cases)

2. **bids.case_id** → **legal_cases.id**
   - Many bids belong to one case
   - Cascade: DELETE CASCADE (delete bids when case is deleted)

3. **bids.lawyer_id** → **lawyou_users.id**
   - Many bids belong to one lawyer
   - Cascade: DELETE RESTRICT (cannot delete lawyer with active bids)

4. **bookings.case_id** → **legal_cases.id**
   - Many bookings can reference one case (though typically one)
   - Cascade: DELETE RESTRICT

5. **bookings.client_id** → **lawyou_users.id**
   - Many bookings belong to one client
   - Cascade: DELETE RESTRICT

6. **bookings.lawyer_id** → **lawyou_users.id**
   - Many bookings belong to one lawyer
   - Cascade: DELETE RESTRICT

7. **bookings.bid_id** → **bids.id**
   - One booking references one bid (unique constraint)
   - Cascade: DELETE RESTRICT

8. **payments.booking_id** → **bookings.id**
   - One payment per booking (unique constraint)
   - Cascade: DELETE RESTRICT

9. **consultations.client_id** → **lawyou_users.id**
   - Many consultations belong to one client
   - Cascade: DELETE RESTRICT

10. **consultations.lawyer_id** → **lawyou_users.id**
   - Many consultations belong to one lawyer
   - Cascade: DELETE RESTRICT

---

## Business Rules and Constraints

### Data Integrity Rules

1. **User Registration**
   - Email must be unique across all users
   - Role-specific fields are optional based on role type
   - Location fields (city, state, country) are mandatory

2. **Case Posting**
   - Only CLIENT role can create cases
   - Case must have valid location information
   - Budget range is optional but recommended

3. **Bid Submission**
   - Only LAWYER role can submit bids
   - One bid per lawyer per case (enforced at application level)
   - Cannot bid on closed cases
   - Amount must be positive

4. **Booking Creation**
   - Only case owner (client) can create booking
   - Case must be open
   - Bid must be in PENDING status
   - Only one active booking per case

5. **Payment Processing**
   - Payment is required before contact release
   - Service fee is automatically calculated (10%)
   - Transaction ID must be unique

6. **Contact Release**
   - Contacts are released only after payment completion
   - Both parties must have payment completed before full contact access

---

## Indexes (Recommended)

For optimal query performance, consider adding indexes on:

1. **lawyou_users**
   - `email` (already unique)
   - `role`
   - `city`, `state`, `country` (for location-based searches)
   - `is_verified` (for lawyer verification filtering)

2. **legal_cases**
   - `client_id`
   - `case_type`
   - `city`, `state`, `country` (for location-based searches)
   - `is_open` (for filtering open cases)

3. **bids**
   - `case_id`
   - `lawyer_id`
   - `status`

4. **bookings**
   - `client_id`
   - `lawyer_id`
   - `case_id`
   - `status`

5. **payments**
   - `booking_id` (already unique)
   - `transaction_id` (already unique)
   - `status`

---

## Use Case Scenarios

### Scenario 1: Client Posts a Case
1. Client creates account in `lawyou_users` (role: CLIENT)
2. Client posts case in `legal_cases` with location and case type
3. Case appears in open cases list for lawyers

### Scenario 2: Lawyer Submits Bid
1. Lawyer views open cases matching their location/specialization
2. Lawyer submits bid in `bids` table with amount and proposal
3. Bid status is PENDING

### Scenario 3: Client Creates Booking
1. Client reviews all bids for their case
2. Client selects a bid and creates booking in `bookings` table
3. Case is automatically closed (`is_open` = FALSE)
4. Bid status changes to ACCEPTED
5. Service fee and lawyer amount are calculated

### Scenario 4: Payment Processing
1. Client initiates payment through payment gateway
2. Payment record created in `payments` table
3. Payment status moves from PENDING → PROCESSING → COMPLETED
4. Transaction ID stored for reconciliation
5. Booking status changes to ACCEPTED

### Scenario 5: Contact Release
1. After payment completion, client can release contact info
2. `client_contact_released` or `lawyer_contact_released` set to TRUE
3. Both parties can now communicate directly

### Scenario 6: Case Completion
1. Lawyer completes legal services
2. Booking status changed to COMPLETED
3. `completed_at` timestamp recorded
4. Lawyer rating can be updated in `lawyou_users`

---

## Data Migration Notes

- All timestamps use `LocalDateTime` (Java) / `TIMESTAMP` (MySQL)
- Decimal amounts use `DECIMAL(10,2)` for precision
- Boolean fields use `BOOLEAN` type
- Enum fields are stored as `VARCHAR` with enum constraint
- Foreign keys maintain referential integrity
- Soft deletes can be implemented using `is_active` flag in users table

---

## Maintenance and Monitoring

### Key Metrics to Monitor
- Number of open cases by location
- Average bid amounts by case type
- Booking conversion rate (bids to bookings)
- Payment success rate
- Average service fee collected
- Lawyer verification rate
- Case completion time

### Common Queries
- Find all open cases in a city
- Get all bids for a specific case
- List all bookings for a lawyer
- Calculate total revenue (service fees)
- Find pending payments
- Get lawyer ratings and reviews

---

**Document Version:** 1.0  
**Last Updated:** January 2025  
**Maintained By:** LawYou Development Team



