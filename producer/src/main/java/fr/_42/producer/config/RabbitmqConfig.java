package fr._42.producer.config;


import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitmqConfig {

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public AmqpAdmin amqpAdmin(ConnectionFactory connectionFactory) {
        RabbitAdmin admin = new RabbitAdmin(connectionFactory);
        admin.setAutoStartup(true);
        return admin;
    }

    public static final String SOCIAL_ASSISTANCE_EXCHANGE = "social_assistance_exchange";
    public static final String GRANT_EXCHANGE = "grant_exchange";

    public static final String FOOD_APPLICATION_QUEUE = "food_application_queue";
    public static final String FINANCIAL_ASSISTANCE_QUEUE = "financial_assistance_queue";
    public static final String TRANSPORTATION_COSTS_QUEUE = "transportation_costs_queue";

    public static final String CONSENT_QUEUE = "consent_queue";
    public static final String GUARANTEE_LETTER_QUEUE = "guarantee_letter_queue";
    public static final String GRANT_APPLICATION_QUEUE = "grant_application_queue";
    public static final String GRANT_CONTRACT_QUEUE = "grant_contract_queue";

    public static final String GRANT_ROUTING_KEY_PATTERN = "grant.%s.documents";

    @Bean
    public FanoutExchange socialAssistanceExchange() {
        return new FanoutExchange(SOCIAL_ASSISTANCE_EXCHANGE, true, false);
    }

    @Bean
    public TopicExchange grantExchange() {
        return new TopicExchange(GRANT_EXCHANGE, true, false);
    }

    @Bean
    public Queue foodApplicationQueue() {
        return new Queue(FOOD_APPLICATION_QUEUE, true);
    }

    @Bean
    public Queue financialAssistanceQueue() {
        return new Queue(FINANCIAL_ASSISTANCE_QUEUE, true);
    }

    @Bean
    public Queue transportationCostsQueue() {
        return new Queue(TRANSPORTATION_COSTS_QUEUE, true);
    }

    @Bean
    public Queue consentQueue() {
        return new Queue(CONSENT_QUEUE, true);
    }

    @Bean
    public Queue guaranteeLetterQueue() {
        return new Queue(GUARANTEE_LETTER_QUEUE, true);
    }

    @Bean
    public Queue grantApplicationQueue() {
        return new Queue(GRANT_APPLICATION_QUEUE, true);
    }

    @Bean
    public Queue grantContractQueue() {
        return new Queue(GRANT_CONTRACT_QUEUE, true);
    }

    @Bean
    public Binding foodApplicationBinding(Queue foodApplicationQueue, FanoutExchange socialAssistanceExchange) {
        return BindingBuilder.bind(foodApplicationQueue).to(socialAssistanceExchange);
    }

    @Bean
    public Binding financialAssistanceBinding(Queue financialAssistanceQueue, FanoutExchange socialAssistanceExchange) {
        return BindingBuilder.bind(financialAssistanceQueue).to(socialAssistanceExchange);
    }

    @Bean
    public Binding transportationCostsBinding(Queue transportationCostsQueue, FanoutExchange socialAssistanceExchange) {
        return BindingBuilder.bind(transportationCostsQueue).to(socialAssistanceExchange);
    }

    @Bean
    public Binding consentBinding(Queue consentQueue, TopicExchange grantExchange) {
        return BindingBuilder.bind(consentQueue).to(grantExchange).with("grant.#");
    }

    @Bean
    public Binding guaranteeLetterBinding(Queue guaranteeLetterQueue, TopicExchange grantExchange) {
        return BindingBuilder.bind(guaranteeLetterQueue).to(grantExchange).with("grant.#");
    }

    @Bean
    public Binding grantApplicationBinding(Queue grantApplicationQueue, TopicExchange grantExchange) {
        return BindingBuilder.bind(grantApplicationQueue).to(grantExchange).with("grant.#");
    }

    @Bean
    public Binding grantContractBinding(Queue grantContractQueue, TopicExchange grantExchange) {
        return BindingBuilder.bind(grantContractQueue).to(grantExchange).with("grant.1.*");
    }
}
