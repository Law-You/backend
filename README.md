# LawYou Backend API

A comprehensive Spring Boot REST API for the LawYou platform - connecting clients with lawyers through competitive bidding and direct consultation booking.

## Features

### Core Features
- **Case-Based Booking**: Clients post cases, lawyers submit competitive bids
- **Direct Consultation Booking**: Browse and book lawyers immediately ✨ NEW
- **Lawyer Discovery**: Search and filter available lawyers ✨ NEW
- **Payment Processing**: Integrated payment system with 10% platform commission
- **Bid Management**: Lawyers can submit, withdraw, and manage bids
- **Contact Privacy**: Secure contact release after payment confirmation
- **User Management**: Support for multiple user roles (CLIENT, LAWYER, STUDENT, ADMIN)

### Technical Features
- RESTful API with comprehensive endpoints
- MySQL database (AWS RDS)
- JPA/Hibernate for data persistence
- JWT authentication support
- CORS configuration for frontend integration
- Actuator endpoints for monitoring
- Global exception handling

## Technology Stack

- **Spring Boot 3.x**
- **Java 17**
- **Spring Data JPA**
- **MySQL 8** (AWS RDS)
- **Lombok**
- **Spring Boot Actuator**
- **JWT Authentication**

## Project Structure

```
src/main/java/com/lawyou/dashboard/
├── LawYouDashboardApplication.java    # Main application class
├── controller/
│   ├── AuthController.java            # Authentication endpoints
│   ├── UserController.java            # User management
│   ├── CaseController.java            # Case management
│   ├── BidController.java             # Bid management
│   ├── BookingController.java         # Booking management
│   ├── LawyerController.java          # Lawyer discovery ✨ NEW
│   ├── ConsultationController.java    # Consultation booking ✨ NEW
│   ├── PaymentController.java         # Payment processing
│   └── EmployeeController.java        # Employee management
├── service/
│   ├── AuthService.java
│   ├── CaseService.java
│   ├── BidService.java
│   ├── BookingService.java
│   ├── LawyerService.java             ✨ NEW
│   ├── ConsultationService.java       ✨ NEW
│   ├── PaymentService.java
│   └── UserService.java
├── repository/
│   ├── LawyouUserRepository.java
│   ├── LegalCaseRepository.java
│   ├── BidRepository.java
│   ├── BookingRepository.java
│   ├── ConsultationRepository.java    ✨ NEW
│   └── PaymentRepository.java
├── model/
│   ├── entity/
│   │   ├── User.java
│   │   ├── LegalCase.java
│   │   ├── Bid.java
│   │   ├── Booking.java
│   │   ├── Consultation.java          ✨ NEW
│   │   └── Payment.java
│   └── dto/
│       ├── Request/
│       └── Response/
├── config/
│   └── securityConfig/
│       ├── SecurityConfig.java
│       └── JwtUtil.java
└── exception/
    └── GlobalExceptionHandler.java
```

## API Endpoints

### Lawyer Discovery ✨ NEW
- `GET /api/lawyers` - Get all available lawyers
- `GET /api/lawyers/verified` - Get verified lawyers only
- `GET /api/lawyers/{lawyerId}` - Get lawyer profile by ID
- `GET /api/lawyers/search` - Search lawyers with filters (city, state, specialization, isVerified)
- `GET /api/lawyers/city/{city}` - Get lawyers by city
- `GET /api/lawyers/specialization/{specialization}` - Get lawyers by specialization

### Direct Consultation Booking ✨ NEW
- `POST /api/consultations` - Book a consultation with a lawyer
- `GET /api/consultations/{consultationId}` - Get consultation details
- `GET /api/consultations/client/{clientId}` - Get consultations by client
- `GET /api/consultations/lawyer/{lawyerId}` - Get consultations by lawyer
- `PUT /api/consultations/{consultationId}/accept` - Accept consultation (lawyer)
- `PUT /api/consultations/{consultationId}/complete` - Mark consultation as completed
- `PUT /api/consultations/{consultationId}/cancel` - Cancel consultation
- `PUT /api/consultations/{consultationId}/release-contacts` - Release contact information
- `PUT /api/consultations/{consultationId}/meeting-link` - Update meeting link

### Case Management
- `POST /api/cases` - Create a new legal case
- `GET /api/cases` - Get all open cases (with filters)
- `GET /api/cases/{caseId}` - Get case by ID
- `GET /api/cases/client/{clientId}` - Get cases by client

### Bid Management
- `POST /api/bids` - Submit a bid on a case
- `GET /api/bids/case/{caseId}` - Get bids for a case
- `GET /api/bids/lawyer/{lawyerId}` - Get bids by lawyer
- `PUT /api/bids/{bidId}/withdraw` - Withdraw a bid

### Booking Management (Bid-Based)
- `POST /api/bookings` - Create booking from accepted bid
- `GET /api/bookings/{bookingId}` - Get booking details
- `GET /api/bookings/client/{clientId}` - Get bookings by client
- `GET /api/bookings/lawyer/{lawyerId}` - Get bookings by lawyer
- `PUT /api/bookings/{bookingId}/accept` - Accept booking
- `PUT /api/bookings/{bookingId}/complete` - Complete booking
- `PUT /api/bookings/{bookingId}/cancel` - Cancel booking

### Payment Management
- `POST /api/payments` - Process payment
- `GET /api/payments/booking/{bookingId}` - Get payment by booking
- `GET /api/payments/transaction/{transactionId}` - Get payment by transaction ID

### User Management
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login
- `GET /api/users/{userId}` - Get user profile

### Monitoring
- `GET /actuator/health` - Health check
- `GET /actuator/info` - Application info
- `GET /actuator/metrics` - Application metrics

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

The application will start on `http://localhost:2001`

### Building the Application
```bash
./mvnw clean package
```

## Configuration

The application uses `application.properties` for configuration:

- **Server Port**: 2001
- **Database**: MySQL 8 on AWS RDS
- **JPA**: Hibernate with auto DDL update
- **CORS**: Enabled for all origins
- **Logging**: DEBUG level for development
- **JWT**: Secret key configured for authentication

## Development

### Database
The application uses MySQL database hosted on AWS RDS:
- **Host**: lawyou.cn2k0acc8r2u.eu-north-1.rds.amazonaws.com
- **Database**: lawyou
- **Port**: 3306
- **Tables**: Auto-created by JPA (ddl-auto=update)

### API Testing
You can test the API endpoints using tools like:
- Postman
- cURL
- Any REST client

Example cURL commands:

```bash
# Get all available lawyers
curl http://localhost:2001/api/lawyers

# Search lawyers by city
curl "http://localhost:2001/api/lawyers/search?city=New%20York&isVerified=true"

# Book a consultation
curl -X POST http://localhost:2001/api/consultations \
  -H "Content-Type: application/json" \
  -H "X-User-Id: 1" \
  -d '{
    "lawyerId": 2,
    "consultationType": "VIDEO_CALL",
    "amount": 200.0,
    "scheduledDate": "2025-02-01T14:00:00",
    "durationMinutes": 60,
    "clientNotes": "Need consultation about property dispute"
  }'

# Get consultations by client
curl http://localhost:2001/api/consultations/client/1

# Create a case
curl -X POST http://localhost:2001/api/cases \
  -H "Content-Type: application/json" \
  -H "X-User-Id: 1" \
  -d '{
    "title": "Divorce Case",
    "description": "Need legal help",
    "caseType": "FAMILY",
    "city": "New York",
    "state": "NY",
    "country": "USA",
    "minBudget": 2000.0,
    "maxBudget": 8000.0
  }'
```

## Two Ways to Hire a Lawyer

### Option 1: Case-Based Booking (Competitive Bidding)
1. Client posts a case (`POST /api/cases`)
2. Lawyers submit bids (`POST /api/bids`)
3. Client reviews bids (`GET /api/bids/case/{caseId}`)
4. Client creates booking (`POST /api/bookings`)
5. Payment processing
6. Contact release

### Option 2: Direct Consultation Booking ✨ NEW
1. Client browses lawyers (`GET /api/lawyers`)
2. Client selects a lawyer
3. Client books consultation immediately (`POST /api/consultations`)
4. Lawyer accepts consultation
5. Meeting link shared
6. Consultation completed

## Database Tables

- **lawyou_users** - User information (clients, lawyers, students)
- **legal_cases** - Case postings by clients
- **bids** - Bids submitted by lawyers
- **bookings** - Bid-based bookings
- **consultations** - Direct consultation bookings ✨ NEW
- **payments** - Payment transactions

## Documentation

- **API_DOCUMENTATION.md** - Comprehensive API documentation with examples
- **DATABASE_SCHEMA_DOCUMENTATION.md** - Complete database schema details
- **DATABASE_STRUCTURE.md** - Table relationships and structure
- **IMPLEMENTATION_SUMMARY.md** - Latest implementation details

## Deployment

The application can be deployed as a JAR file:
```bash
java -jar target/dashboard-0.0.1-SNAPSHOT.jar
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License.
