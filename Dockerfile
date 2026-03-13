FROM maven:3.9-eclipse-temurin-21-alpine AS build

WORKDIR /workspace

COPY . .

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine

WORKDIR /aplicacion

COPY --from=build /workspace/target/*.jar aplicacion.jar

CMD ["java","-jar","aplicacion.jar"]