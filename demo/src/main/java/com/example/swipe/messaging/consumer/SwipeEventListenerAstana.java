package com.example.swipe.messaging.consumer;

import com.example.swipe.domain.event.SwipeEvent;
import com.example.swipe.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SwipeEventListenerAstana {

    private final MatchService matchService;

    @RabbitListener(queues = "swipe.match.astana.queue")
    public void handleSwipe(SwipeEvent event) {
        // Логика обработки для Астаны
        matchService.processSwipe(event);
    }
}
