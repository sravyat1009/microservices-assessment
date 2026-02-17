# Use OpenJDK 21
FROM eclipse-temurin:17-jdk-alpine

# Set work directory
WORKDIR /app

# Copy pom.xml and download dependencies first (cache layer)
COPY pom.xml .
RUN ./mvnw dependency:go-offline

# Copy source code
COPY src ./src

# Build the project
RUN ./mvnw clean package -DskipTests

# Expose port
EXPOSE 5000

# Run the application
CMD ["java", "-jar", "target/api-gateway-0.0.1-SNAPSHOT.jar"]
