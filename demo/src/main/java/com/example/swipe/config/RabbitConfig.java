package com.example.swipe.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String SWIPE_EXCHANGE = "swipe.exchange";

    @Bean
    public TopicExchange swipeExchange() {
        return new TopicExchange(SWIPE_EXCHANGE);
    }

    // Определяем очереди для разных городов
    @Bean
    public Queue almatyQueue() {
        return new Queue("swipe.match.almaty.queue", true); // durable: true
    }

    @Bean
    public Queue astanaQueue() {
        return new Queue("swipe.match.astana.queue", true); // durable: true
    }

    // Привязываем очереди к обменнику с соответствующими binding keys
    @Bean
    public Binding almatyBinding(Queue almatyQueue, TopicExchange swipeExchange) {
        return BindingBuilder.bind(almatyQueue).to(swipeExchange).with("match.almaty");
    }

    @Bean
    public Binding astanaBinding(Queue astanaQueue, TopicExchange swipeExchange) {
        return BindingBuilder.bind(astanaQueue).to(swipeExchange).with("match.astana");
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        return new Jackson2JsonMessageConverter(objectMapper);
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         MessageConverter converter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        return template;
    }
}
