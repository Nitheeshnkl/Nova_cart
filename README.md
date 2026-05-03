# NovaCart – AI Powered Microservices E-Commerce Platform

Welcome to **NovaCart**, an enterprise-grade, modern e-commerce backend built with Spring Boot microservices, Kafka event-driven architecture, and state-of-the-art caching and service discovery. 

## 🚀 Architecture Overview

NovaCart is designed with a highly scalable microservices architecture. Each service has its own responsibility and database, ensuring true decoupling and independent scalability.

### Microservices List
- **Gateway Service (`novacart-gateway`)**: The entry point for all API requests.
- **Service Registry (`novacart-registry`)**: Eureka server for service discovery.
- **Auth Service (`user-auth-service`)**: Handles JWT authentication and authorization.
- **Catalog Service (`catalog-service`)**: Manages products, categories, and caching via Redis.
- **Purchase Service (`purchase-service`)**: Processes orders using the Saga pattern.
- **Transaction Service (`transaction-service`)**: Handles payments securely.
- **Notification Service (`notification-service`)**: Listens to Kafka events to send emails.
- **Stock Service (`stock-service`)**: Manages inventory dynamically.

## 🔄 API Flow & Event-Driven Communication

NovaCart relies heavily on **Apache Kafka** for asynchronous communication between services.

1. **Order Creation**: When a user creates an order, `purchase-service` initiates a saga and publishes an event to Kafka.
2. **Payment Processing**: `transaction-service` listens to the event, processes payment, and publishes the result.
3. **Inventory Allocation**: `stock-service` updates stock levels accordingly.
4. **Notifications**: `notification-service` sends order confirmations asynchronously.

## 🛠 Tech Stack

- **Backend Framework**: Java 17, Spring Boot 3.3.3
- **Service Discovery**: Spring Cloud Netflix Eureka
- **API Gateway**: Spring Cloud Gateway
- **Message Broker**: Apache Kafka + Zookeeper
- **Caching**: Redis
- **Database**: MySQL (per service)
- **Security**: Spring Security + JWT
- **Observability**: Zipkin, Micrometer Tracing
- **Containerization**: Docker & Docker Compose

## 🐳 Deployment & Execution

You can run the entire NovaCart platform seamlessly using Docker Compose.

1. **Build all services (Requires Java 17)**:
   ```bash
   export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home
   for d in */ ; do
       if [ -f "$d/pom.xml" ]; then
           (cd "$d" && sh ./mvnw clean install -DskipTests)
       fi
   done
   ```

2. **Start the Infrastructure and Services**:
   ```bash
   docker-compose up -d --build
   ```

3. **Verify Eureka Dashboard**:
   Visit: `http://localhost:8761`

4. **Stop Services**:
   ```bash
   docker-compose down
   ```

## 📸 Screenshots
*(To be added)*

## 🔮 Future Enhancements
- Kubernetes Deployment manifests (Helm Charts)
- AI-Powered Product Recommendations using Machine Learning
- Centralized Logging with ELK Stack (Elasticsearch, Logstash, Kibana)
- GraphQL Federation for improved client-side fetching

---
**Author**: Nitheesh V  
**Project**: NovaCart
