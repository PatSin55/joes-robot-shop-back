FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /src/api/
COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY . .
RUN mvn clean package -DskipTests

# app
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app
COPY --from=builder /src/api/target/joes-robot-shop-0.0.1-SNAPSHOT.jar .

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "joes-robot-shop-0.0.1-SNAPSHOT.jar"]