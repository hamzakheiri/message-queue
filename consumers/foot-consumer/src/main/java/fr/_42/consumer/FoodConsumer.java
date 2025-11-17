package fr._42.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.*;
import java.nio.charset.StandardCharsets;

public class FoodConsumer {
    private static final String QUEUE_NAME = "food_application_queue";
    private static final String HOST = "localhost";
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(HOST);
        factory.setUsername("admin");
        factory.setPassword("admin");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("Food Consumer started. Waiting for messages...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            try {
                String json = new String(delivery.getBody(), StandardCharsets.UTF_8);
                StudentData studentData = objectMapper.readValue(json, StudentData.class);

                System.out.println("Received student data: " + studentData);
                System.out.println("Generating food application for: " + studentData.getName());

            } catch (Exception e) {
                System.err.println("Error deserializing message: " + e.getMessage());
                e.printStackTrace();
            }
        };

        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
    }
}
