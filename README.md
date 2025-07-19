# Dashboard Backend API

A Spring Boot REST API for the Law You Dashboard application.

## Features

- RESTful API endpoints for dashboard data management
- H2 in-memory database for development
- JPA/Hibernate for data persistence
- CORS configuration for frontend integration
- Actuator endpoints for monitoring
- Global exception handling

## Technology Stack

- **Spring Boot 3.5.3**
- **Java 17**
- **Spring Data JPA**
- **H2 Database**
- **Lombok**
- **Spring Boot Actuator**

## Project Structure

```
src/main/java/com/lawyou/dashboard/
├── DashboardApplication.java          # Main application class
├── controller/
│   └── DashboardController.java       # REST API endpoints
├── service/
│   └── DashboardService.java          # Business logic
├── repository/
│   └── DashboardDataRepository.java   # Data access layer
├── model/
│   └── DashboardData.java             # Entity model
├── config/
│   └── WebConfig.java                 # Web configuration
└── exception/
    └── GlobalExceptionHandler.java    # Exception handling
```

## API Endpoints

### Health Check
- `GET /api/dashboard/health` - Check if API is running
- `GET /api/dashboard/status` - Get service status

### Dashboard Data CRUD
- `GET /api/dashboard/data` - Get all dashboard data
- `GET /api/dashboard/data/{id}` - Get data by ID
- `POST /api/dashboard/data` - Create new data
- `PUT /api/dashboard/data/{id}` - Update existing data
- `DELETE /api/dashboard/data/{id}` - Delete data by ID
- `GET /api/dashboard/data/search?title={title}` - Search data by title

### Monitoring
- `GET /actuator/health` - Health check
- `GET /actuator/info` - Application info
- `GET /actuator/metrics` - Application metrics

### Database Console
- `GET /h2-console` - H2 database console (development only)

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

The application will start on `http://localhost:8080`

### Building the Application
```bash
./mvnw clean package
```

## Configuration

The application uses `application.properties` for configuration:

- **Server Port**: 8080
- **Database**: H2 in-memory database
- **JPA**: Hibernate with auto DDL update
- **CORS**: Enabled for all origins
- **Logging**: DEBUG level for development

## Development

### Database
The application uses H2 in-memory database for development. You can access the H2 console at `http://localhost:8080/h2-console` with:
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

### API Testing
You can test the API endpoints using tools like:
- Postman
- cURL
- Any REST client

Example cURL commands:
```bash
# Get all data
curl http://localhost:8080/api/dashboard/data

# Create new data
curl -X POST http://localhost:8080/api/dashboard/data \
  -H "Content-Type: application/json" \
  -d '{"title":"Test Title","description":"Test Description"}'

# Get data by ID
curl http://localhost:8080/api/dashboard/data/1
```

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
