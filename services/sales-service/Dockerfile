# ---- 1. Build stage: use Maven to build the jar ----
FROM maven:3.9.6-eclipse-temurin-17 AS build

# Inside the container, work from /app
WORKDIR /app

# Copy pom.xml and download dependencies first (cache layer)
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline

# Now copy source code
COPY src ./src

# Build the jar
RUN mvn -q -DskipTests package


# ---- 2. Run stage: slim JRE image to run the jar ----
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy the built jar from previous stage
# If your jar name is different, we can switch to *.jar
COPY --from=build /app/target/*.jar app.jar

# Spring Boot default port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
