FROM openjdk:17

WORKDIR /app

COPY target/transaction-service.jar transaction-service.jar

EXPOSE 8085

ENTRYPOINT ["java", "-jar", "transaction-service.jar"]