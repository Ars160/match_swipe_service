package com.example.swipe.messaging.producer;

import com.example.swipe.config.RabbitConfig;
import com.example.swipe.domain.event.SwipeEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SwipeEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public void publish(SwipeEvent event, String routingKey) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.SWIPE_EXCHANGE,
                routingKey,
                event
        );
    }
}


