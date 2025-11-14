# Spring Boot + RabbitMQ Configuration Guide

This guide shows the **minimum configuration** needed to connect Spring Boot to RabbitMQ and send messages.

---

## Step 1: Application Configuration

### File: `application.yml` (or `application.properties`)

**Location:** `src/main/resources/application.yml`

```yaml
spring:
  application:
    name: students-data-producer
  
  rabbitmq:
    host: localhost
    port: 5672
    username: admin
    password: admin
```

**That's it!** This is the minimum configuration needed.

### Alternative: `application.properties` format

```properties
spring.application.name=students-data-producer
spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=admin
spring.rabbitmq.password=admin
```

---

## Step 2: Queue Creation (Programmatic)

### File: `RabbitMQConfig.java`

**Location:** `src/main/java/com/example/producer/config/RabbitMQConfig.java`

```java
package com.example.producer.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    
    // Queue name constant
    public static final String TEST_QUEUE = "test.queue";
    
    // Create the queue
    @Bean
    public Queue testQueue() {
        return new Queue(TEST_QUEUE, true); // true = durable (survives restart)
    }
}
```

**What happens:**
- When the application starts, Spring automatically creates this queue in RabbitMQ
- If the queue already exists, it does nothing
- `durable = true` means the queue survives RabbitMQ restarts

---

## Step 3: Sending Messages

### File: `TestController.java`

**Location:** `src/main/java/com/example/producer/controller/TestController.java`

```java
package com.example.producer.controller;

import com.example.producer.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    
    private final RabbitTemplate rabbitTemplate;
    
    // Spring automatically injects RabbitTemplate
    public TestController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
    
    @GetMapping("/send")
    public String sendMessage() {
        String message = "Hello RabbitMQ! Timestamp: " + System.currentTimeMillis();
        
        // Send message to the queue
        rabbitTemplate.convertAndSend(RabbitMQConfig.TEST_QUEUE, message);
        
        return "Message sent: " + message;
    }
}
```

---

## How It Works

### 1. **Application Starts**
```
Spring Boot → Connects to RabbitMQ (localhost:5672)
           → Creates queue "test.queue" (if not exists)
           → Ready to send messages
```

### 2. **You Hit `/send` Endpoint**
```
Browser → GET http://localhost:8080/send
       → Controller receives request
       → RabbitTemplate sends message to "test.queue"
       → Returns confirmation
```

### 3. **Message in RabbitMQ**
```
Message sits in queue waiting for a consumer
You can see it in Management UI: http://localhost:15672
```

---

## Testing

### 1. Start RabbitMQ
```bash
docker-compose up -d
```

### 2. Start Spring Boot Application
```bash
./mvnw spring-boot:run
# or
./gradlew bootRun
```

### 3. Verify Queue Created
- Open: http://localhost:15672
- Login: admin/admin
- Go to **Queues** tab
- You should see: `test.queue`

### 4. Send a Message
- Open browser: http://localhost:8080/send
- You should see: `Message sent: Hello RabbitMQ! Timestamp: 1234567890`

### 5. Check Message in RabbitMQ UI
- Go to **Queues** tab
- Click on `test.queue`
- See **"Ready: 1"** (one message waiting)
- Click **"Get Messages"** to view the message content

---

## Key Components Explained

### `RabbitTemplate`
- **What:** Spring's helper class for sending messages
- **Auto-configured:** Spring Boot creates it automatically
- **Usage:** Just inject it and use `convertAndSend()`

### `Queue` Bean
- **What:** Declares a queue in RabbitMQ
- **When:** Created when application starts
- **Durable:** `true` = survives RabbitMQ restart, `false` = temporary

### `convertAndSend(queueName, message)`
- **What:** Sends a message to a queue
- **Converts:** Automatically converts Java objects to JSON (if needed)
- **Simple:** For basic use cases (we'll learn more later)

---

## What We're NOT Covering Yet

These are important but we'll learn them in later steps:

- ❌ Exchanges (Step 4 & 6)
- ❌ Bindings (Step 4 & 6)
- ❌ Routing keys (Step 6)
- ❌ Message converters (Step 8)
- ❌ Error handling (Step 8)
- ❌ Acknowledgments (Advanced)
- ❌ Dead letter queues (Advanced)

**For now:** Just focus on connecting, creating a queue, and sending a simple message!

---

## Troubleshooting

### Application won't start - "Connection refused"
- **Problem:** RabbitMQ is not running
- **Solution:** `docker-compose up -d`

### Queue not appearing in UI
- **Problem:** Application didn't start properly
- **Solution:** Check application logs for errors

### Message not sent
- **Problem:** Wrong queue name
- **Solution:** Make sure you're using `RabbitMQConfig.TEST_QUEUE` constant

---

## Next Steps

Once this works:
- **Step 4:** Add FANOUT exchange with multiple queues
- **Step 5:** Create a consumer to receive messages
- **Step 6:** Add TOPIC exchange with routing keys

---

## Summary

**Minimum needed:**
1. ✅ `application.yml` - Connection settings
2. ✅ `RabbitMQConfig.java` - Queue declaration
3. ✅ `TestController.java` - Send endpoint

**That's it!** Spring Boot handles everything else automatically.

