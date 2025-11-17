# Consumer Setup Guide

This guide explains how to create a simple Java console application that connects to RabbitMQ and consumes messages.

---

## 📋 Prerequisites

- Java 17+
- Maven
- RabbitMQ running (via docker-compose)

---

## 🚀 Step 1: Create Consumer Project Structure

```bash
mkdir consumers
cd consumers
mkdir food-consumer
cd food-consumer
```

---

## 📦 Step 2: Create `pom.xml`

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>fr._42</groupId>
    <artifactId>food-consumer</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
    </properties>

    <dependencies>
        <dependency>
            <groupId>com.rabbitmq</groupId>
            <artifactId>amqp-client</artifactId>
            <version>5.20.0</version>
        </dependency>
    </dependencies>
</project>
```

---

## 📝 Step 3: Create Main Consumer Class

**File**: `src/main/java/fr/_42/consumer/FoodConsumer.java`

```java
package fr._42.consumer;

import com.rabbitmq.client.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class FoodConsumer {

    private static final String QUEUE_NAME = "food_queue";
    private static final String HOST = "localhost";

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(HOST);
        factory.setUsername("admin");
        factory.setPassword("admin");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("Food Consumer started. Waiting for messages...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), StandardCharsets.UTF_8);
            System.out.println("Received: " + message);
            
            // TODO: Parse JSON and generate document
        };

        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
    }
}
```

---

## ▶️ Step 4: Run the Consumer

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="fr._42.consumer.FoodConsumer"
```

---

## 🔄 How It Works

1. **ConnectionFactory** - Creates connection to RabbitMQ
2. **Connection** - Establishes connection to broker
3. **Channel** - Communication channel for sending/receiving messages
4. **basicConsume** - Listens to queue and receives messages
5. **DeliverCallback** - Handles incoming messages

---

## 📊 Testing

1. Start RabbitMQ: `docker-compose up -d`
2. Start consumer: `mvn exec:java -Dexec.mainClass="fr._42.consumer.FoodConsumer"`
3. Submit form from producer (http://localhost:8080)
4. Consumer should print received message

---

## 🎯 Next Steps

1. Add JSON parsing (Jackson or Gson)
2. Generate text document from student data
3. Save document to file
4. Replicate for other 6 consumers

---

## 📁 Full Project Structure

```
consumers/
├── food-consumer/
│   ├── pom.xml
│   └── src/
│       └── main/
│           └── java/
│               └── fr/_42/consumer/
│                   └── FoodConsumer.java
├── financial-consumer/
├── transportation-consumer/
├── consent-consumer/
├── guarantee-consumer/
├── grant-consumer/
└── contract-consumer/
```

---

## 🔧 Common Issues

**Connection Refused**: Make sure RabbitMQ is running (`docker-compose ps`)

**Queue Not Found**: Producer must run first to create queues

**Authentication Failed**: Check username/password (default: admin/admin)

