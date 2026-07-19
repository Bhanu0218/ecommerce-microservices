# ====================== BUILD ==============

FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /build

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package -DskipTests


# ======================= IMAGE ================

FROM eclipse-temurin:17-jre-jammy

RUN apt-get update && apt-get install -y curl

RUN useradd -ms /bin/bash springuser

WORKDIR /app

COPY opentelemetry-javaagent-2.22.0.jar /app/libs/opentelemetry-javaagent-2.22.0.jar

COPY --from=build /build/target/*.jar app.jar

RUN chown springuser:springuser app.jar

USER springuser

EXPOSE 8080

ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]