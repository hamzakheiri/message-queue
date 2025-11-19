package fr._42.producer.config;

import org.springframework.amqp.core.AmqpAdmin;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQInitializer implements CommandLineRunner {

    private final AmqpAdmin amqpAdmin;

    public RabbitMQInitializer(AmqpAdmin amqpAdmin) {
        this.amqpAdmin = amqpAdmin;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Initializing RabbitMQ queues and exchanges...");
        // The AmqpAdmin bean will automatically declare all Queue, Exchange, and Binding beans
        // when it's used. This forces initialization.
        amqpAdmin.initialize();
        System.out.println("RabbitMQ initialization complete!");
    }
}

