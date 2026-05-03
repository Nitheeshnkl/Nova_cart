# NovaCart – AI Powered Microservices E-Commerce Platform

## Project Overview
NovaCart is an enterprise-grade e-commerce backend built with Spring Boot microservices, Kafka event-driven architecture, Redis caching, and Eureka service discovery.

## Architecture
- **novacart-registry** (Eureka Server) – Service discovery, port 8761 (mapped to 5000 in Replit)
- **novacart-gateway** – API Gateway, port 9191
- **user-auth-service** – JWT authentication, port 9898
- **catalog-service** – Product/category management with Redis caching, port 8084
- **purchase-service** – Order processing (Saga pattern) with PayPal, port 8080
- **transaction-service** – Payment handling via Kafka, port 8085
- **notification-service** – Email notifications via Kafka, port 8086
- **common-lib** – Shared DTOs and entities (Maven library, version 1.0.7)

## Tech Stack
- Java 17 (compiled with GraalVM 19 in Replit)
- Spring Boot 3.3.3, Spring Cloud 2023.0.3
- Apache Kafka + Zookeeper (external)
- Redis (external)
- MySQL (per-service databases, external)
- JWT security, Spring Security
- Zipkin/Micrometer tracing

## Build & Run
All services use Maven. The workflow runs the Eureka Registry:

```bash
# Build common-lib first (required by other services)
export JAVA_HOME=/nix/store/c8hr2f0b0dm685yx1dkp6bw24bpx495n-graalvm19-ce-22.3.1
cd common-lib && mvn install -DskipTests -Dgpg.skip=true

# Build individual services
cd <service-dir> && mvn package -DskipTests

# Run registry (entry point)
./start.sh
```

## Important Notes
- **common-lib pom.xml** was fixed: added `maven.compiler.source/target=17` and removed publishing plugins (GPG, Sonatype Central, Javadoc, Source)
- **common-lib OrderItemDTO** was updated to add `variantId` field (required by purchase-service)
- **catalog-service pom.xml** was updated to add `redis.clients:jedis` dependency (required by RedisConfig.java)
- In Replit, Eureka registry runs on port 5000 (instead of default 8761) via `start.sh`
- Full platform requires external Kafka, Redis, and MySQL instances (see docker-compose.yml)

## Service Ports (Native / Docker)
| Service | Port |
|---|---|
| novacart-registry | 5000 (Replit) / 8761 (native) |
| novacart-gateway | 9191 |
| user-auth-service | 9898 |
| catalog-service | 8084 |
| purchase-service | 8080 |
| transaction-service | 8085 |
| notification-service | 8086 |
