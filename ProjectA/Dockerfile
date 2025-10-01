# syntax=docker/dockerfile:1

FROM maven:3.9.9-amazoncorretto-21 AS build
WORKDIR /workspace
COPY pom.xml .
COPY src src
RUN mvn -B -DskipTests clean package

FROM amazoncorretto:21-alpine
WORKDIR /app
COPY --from=build /workspace/target/ProjectA-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
