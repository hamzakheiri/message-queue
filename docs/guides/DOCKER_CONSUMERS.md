# Docker Compose Integration for Consumers

This guide explains how to integrate all 7 consumers into docker-compose for easy deployment.

---

## 🎯 Benefits

- All services start with one command: `docker-compose up`
- Automatic dependency management (consumers wait for RabbitMQ)
- Easy scaling and monitoring
- Consistent environment across all consumers

---

## 📦 Approach

Each consumer will be:
1. A simple Java application
2. Built as a Docker image
3. Added as a service in docker-compose.yml
4. Configured to connect to RabbitMQ service

---

## 🏗️ Consumer Structure

```
consumers/
├── food-consumer/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/main/java/...
├── financial-consumer/
├── transportation-consumer/
├── consent-consumer/
├── guarantee-consumer/
├── grant-consumer/
└── contract-consumer/
```

---

## 🐳 Dockerfile Template

Each consumer uses the same Dockerfile:

```dockerfile
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## 📝 Updated docker-compose.yml

Add these services to your existing docker-compose.yml:

```yaml
  food-consumer:
    build: ./consumers/food-consumer
    depends_on:
      rabbitmq:
        condition: service_healthy
    environment:
      RABBITMQ_HOST: rabbitmq
    networks:
      - message-queue-network

  financial-consumer:
    build: ./consumers/financial-consumer
    depends_on:
      rabbitmq:
        condition: service_healthy
    environment:
      RABBITMQ_HOST: rabbitmq
    networks:
      - message-queue-network

  transportation-consumer:
    build: ./consumers/transportation-consumer
    depends_on:
      rabbitmq:
        condition: service_healthy
    environment:
      RABBITMQ_HOST: rabbitmq
    networks:
      - message-queue-network

  consent-consumer:
    build: ./consumers/consent-consumer
    depends_on:
      rabbitmq:
        condition: service_healthy
    environment:
      RABBITMQ_HOST: rabbitmq
    networks:
      - message-queue-network

  guarantee-consumer:
    build: ./consumers/guarantee-consumer
    depends_on:
      rabbitmq:
        condition: service_healthy
    environment:
      RABBITMQ_HOST: rabbitmq
    networks:
      - message-queue-network

  grant-consumer:
    build: ./consumers/grant-consumer
    depends_on:
      rabbitmq:
        condition: service_healthy
    environment:
      RABBITMQ_HOST: rabbitmq
    networks:
      - message-queue-network

  contract-consumer:
    build: ./consumers/contract-consumer
    depends_on:
      rabbitmq:
        condition: service_healthy
    environment:
      RABBITMQ_HOST: rabbitmq
    networks:
      - message-queue-network
```

---

## 🚀 Usage

```bash
# Start all services
docker-compose up -d

# View logs for specific consumer
docker-compose logs -f food-consumer

# View all consumer logs
docker-compose logs -f food-consumer financial-consumer

# Stop all services
docker-compose down
```

---

## ✅ Key Features

- **depends_on with healthcheck**: Consumers wait for RabbitMQ to be ready
- **Environment variables**: RabbitMQ host configured via env vars
- **Shared network**: All services communicate on same network
- **Auto-restart**: Containers restart if they crash

