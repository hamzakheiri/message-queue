package fr._42.producer.config;


import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitmqConfig {
    public static final String Test_Queue = "test.queue";

    @Bean
    public Queue testQueue() {
        return new Queue(Test_Queue, true);
    }
}
