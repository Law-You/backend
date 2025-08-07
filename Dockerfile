# Use official JDK image
FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Copy all files into the container
COPY . .

# Build the app using Maven Wrapper
RUN ./mvnw clean package -DskipTests

# Run the JAR file (update the jar name below if different)
CMD ["java", "-jar", "target/lawyou-dashboard-0.0.1-SNAPSHOT.jar"]
