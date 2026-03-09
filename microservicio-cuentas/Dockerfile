#Imagen oficial de java 21
FROM eclipse-temurin:21-jdk-alpine

LABEL maintainer="reto-tecnico-dv@dv.com"

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]