FROM openjdk:17

WORKDIR /app

COPY target/purchase-service.jar purchase-service.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "purchase-service.jar"]