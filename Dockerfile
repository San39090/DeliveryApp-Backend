# ---- Stage 1: Build the JAR inside Render ----
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copy pom.xml and download dependencies first (for caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and build the application
COPY src ./src
RUN mvn clean package -DskipTests

# ---- Stage 2: Run the built JAR on a lightweight base ----
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copy the JAR built in the previous stage
COPY --from=build /app/target/*.jar app.jar

# Expose port 8080
EXPOSE 8080

# Start the application
ENTRYPOINT ["java", "-jar", "app.jar"]
