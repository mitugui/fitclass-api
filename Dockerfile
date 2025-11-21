FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn package -DskipTests

FROM eclipse-temurin:17

WORKDIR /app

COPY --from=build /app/target/fitclass*.jar /app/fitclass.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/fitclass.jar"]