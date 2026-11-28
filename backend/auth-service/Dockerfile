
# ==========================================
# Stage 1: Build Spring Boot Application
# ==========================================
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /workspace

# Copy Maven wrapper and project configuration
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

# Make Maven wrapper executable
RUN chmod +x mvnw

# Copy application source code
COPY src/ src/

# Build executable JAR
# Tests are already executed in the Jenkins CI stage
RUN ./mvnw -B -DskipTests package


# ==========================================
# Stage 2: Run Spring Boot Application
# ==========================================
FROM eclipse-temurin:21-jre

WORKDIR /app

# Create a non-root user
RUN groupadd --system spring && \
    useradd --system --gid spring --home-dir /app spring

# Copy executable JAR from build stage
COPY --from=build --chown=spring:spring /workspace/target/*.jar /app/app.jar

# Run application as non-root user
USER spring

# Auth Service port
EXPOSE 8081

# Start Spring Boot application
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
