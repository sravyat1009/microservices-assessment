FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY pom.xml .
RUN ./mvnw dependency:go-offline
COPY src ./src
RUN ./mvnw clean package -DskipTests
EXPOSE 5001
CMD ["java", "-jar", "target/auth-service-0.0.1-SNAPSHOT.jar"]
