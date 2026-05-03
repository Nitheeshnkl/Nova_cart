FROM openjdk:17

WORKDIR /app

COPY target/novacart-gateway.jar novacart-gateway.jar

EXPOSE 9191

ENTRYPOINT ["java", "-jar", "novacart-gateway.jar"]