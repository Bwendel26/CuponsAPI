FROM maven:3.9.6-eclipse-temurin-21 AS build
LABEL authors="BrunoFernandes"
WORKDIR /CuponsAPI
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests
FROM eclipse-temurin:21-jre-jammy
WORKDIR /CuponsAPI
COPY --from build /CuponsAPI/target/*.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]