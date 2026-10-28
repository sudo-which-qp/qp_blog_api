# ---- Stage 1: Build ----
FROM eclipse-temurin:21-jdk AS build

WORKDIR /app

# Cache deps first, same reasoning as Dockerfile.dev
COPY pom.xml .
COPY mvnw .
COPY .mvn .mvn
RUN chmod +x mvnw && ./mvnw -o dependency:go-offline || true

COPY src src
RUN ./mvnw -o clean package -DskipTests

# ---- Stage 2: Run ----
FROM eclipse-temurin:21-jre AS run

WORKDIR /app

# Don't run as root in prod
RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring:spring

# Only pull the built jar out of the build stage — nothing else
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]