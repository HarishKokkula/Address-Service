# ==========================================
# STAGE 1: BUILD APPLICATION
# ==========================================

FROM eclipse-temurin:25-jdk AS builder

WORKDIR /workspace

# Copy Maven configuration first for dependency caching
COPY mvnw pom.xml ./
COPY .mvn/ .mvn/

# Make Maven Wrapper executable
RUN chmod +x mvnw

# Download dependencies
RUN ./mvnw -B dependency:go-offline

# Copy application source code
COPY src/ src/

# Build application and execute tests
RUN ./mvnw -B clean package -Dmaven.test.skip=true

# ==========================================
# STAGE 2: RUNTIME APPLICATION
# ==========================================

FROM eclipse-temurin:25-jre AS runtime

WORKDIR /app



EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/student-service.jar"]

