FROM openjdk:17

WORKDIR /app

COPY target/novacart-registry-0.0.1-SNAPSHOT.jar /app/novacart-registry-0.0.1-SNAPSHOT.jar

EXPOSE 8761

ENTRYPOINT ["java", "-jar", "novacart-registry-0.0.1-SNAPSHOT.jar"]