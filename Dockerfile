# --- Build stage -------------------------------------------------------------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# Cache dependencies in a separate layer
COPY pom.xml .
RUN mvn -B dependency:go-offline

# Copy sources and build (skip tests to keep image build fast; CI runs tests)
COPY src ./src
RUN mvn -B -DskipTests package

# --- Runtime stage -----------------------------------------------------------
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Non-root user
RUN useradd --system --no-create-home --shell /usr/sbin/nologin spring
USER spring

COPY --from=build /workspace/target/*.jar app.jar

EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=3s --start-period=20s --retries=3 \
  CMD wget --quiet --tries=1 --spider http://localhost:8080/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
