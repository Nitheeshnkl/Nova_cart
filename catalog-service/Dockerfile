FROM openjdk:17

WORKDIR /app

COPY target/catalog-service.jar catalog-service.jar

EXPOSE 8084

ENTRYPOINT ["java", "-jar", "catalog-service.jar"]