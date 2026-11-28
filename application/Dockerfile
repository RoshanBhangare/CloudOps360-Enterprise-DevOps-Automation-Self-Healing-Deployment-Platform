
# ==========================================
# Stage 1: Build the Spring Boot Application
# ==========================================

FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

# Copy Maven wrapper and project configuration
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

RUN chmod +x mvnw

# Download dependencies
RUN ./mvnw -B dependency:go-offline

# Copy application source code
COPY src/ src/

# Build application and run tests
RUN ./mvnw -B clean package

# ==========================================
# Stage 2: Production Runtime Image
# ==========================================

FROM eclipse-temurin:21-jre

WORKDIR /app

# Create non-root user
RUN useradd --system --uid 10001 appuser

# Copy the generated JAR
COPY --from=builder /app/target/*.jar app.jar

# Run as non-root user
USER 10001

# Expose Spring Boot port
EXPOSE 8081

# Start application
ENTRYPOINT ["java", "-jar", "app.jar"]
