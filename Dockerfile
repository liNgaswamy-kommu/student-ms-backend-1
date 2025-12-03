# -------- Stage 1: Build the application --------
FROM maven:3.9.6-amazoncorretto-21 AS build
WORKDIR /app

# Copy Maven files first (better caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy the source code
COPY src ./src

# Build the JAR (skip tests)
RUN mvn clean package -DskipTests

# -------- Stage 2: Run the application --------
FROM amazoncorretto:21
WORKDIR /app

# Copy the JAR from the build stage
COPY --from=build /app/target/*.jar app.jar

# Expose default Spring Boot port
EXPOSE 8080

# Run the JAR
ENTRYPOINT ["java", "-jar", "app.jar"]
