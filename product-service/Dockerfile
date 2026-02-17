FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY pom.xml .
RUN ./mvnw dependency:go-offline
COPY src ./src
RUN ./mvnw clean package -DskipTests
EXPOSE 5002
CMD ["java", "-jar", "target/product-service-0.0.1-SNAPSHOT.jar"]
