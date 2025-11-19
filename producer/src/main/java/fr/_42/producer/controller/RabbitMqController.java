package fr._42.producer.controller;


import fr._42.producer.config.RabbitmqConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RabbitMqController {
    private final RabbitTemplate rabbitTemplate;


    public RabbitMqController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping("/send")
    public String sendMessage() {
//        rabbitTemplate.convertAndSend(RabbitmqConfig.Test_Queue, "Hello RabbitMQ!");
        return "Message sent";
    }

}
