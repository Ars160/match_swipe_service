package com.example.swipe.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitQueueConfig {

    @Bean
    public Queue matchQueue() {
        return new Queue("swipe.match.queue", true);
    }

    @Bean
    public Binding matchBindingCity(
            Queue matchQueue,
            TopicExchange swipeExchange
    ) {
        return BindingBuilder
                .bind(matchQueue)
                .to(swipeExchange)
                .with("swipe.city.*");
    }
}
