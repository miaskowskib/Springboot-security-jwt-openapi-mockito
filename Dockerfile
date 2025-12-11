# syntax=docker/dockerfile:1

## Build stage: compile and package the Spring Boot app
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Run full build (including tests) to produce the bootable jar
RUN mvn -B clean package

## Runtime stage: lightweight image to run the jar
FROM eclipse-temurin:17-jre
WORKDIR /app
ENV SPRING_PROFILES_ACTIVE=default \
    SERVER_PORT=8181
COPY --from=builder /app/target/*-SNAPSHOT.jar /app/app.jar
LABEL org.opencontainers.image.exposedPorts="8181"
EXPOSE 8181
ENTRYPOINT ["java","-jar","/app/app.jar"]
