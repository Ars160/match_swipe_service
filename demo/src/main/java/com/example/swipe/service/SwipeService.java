package com.example.swipe.service;

import com.example.swipe.domain.event.SwipeEvent;
import com.example.swipe.domain.model.Swipe;
import com.example.swipe.dto.SwipeRequest;
import com.example.swipe.messaging.producer.SwipeEventPublisher;
import com.example.swipe.repository.SwipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SwipeService {

    private final SwipeRepository swipeRepository;
    private final SwipeEventPublisher publisher;

    public void swipe(Long userId, SwipeRequest request, String currentUserCity, String targetUserCity) {

        if (!currentUserCity.equalsIgnoreCase(targetUserCity)) {
            throw new IllegalArgumentException("Users must be in the same city to swipe.");
        }

        if (swipeRepository
                .findByUserIdAndTargetUserId(userId, request.getTargetUserId())
                .isPresent()) {
            throw new RuntimeException("Swipe already exists");
        }

        Swipe swipe = new Swipe();
        swipe.setUserId(userId);
        swipe.setTargetUserId(request.getTargetUserId());
        swipe.setValue(request.getValue());
        swipe.setCreatedAt(LocalDateTime.now());
        swipeRepository.save(swipe);

        SwipeEvent event = new SwipeEvent(
                userId,
                request.getTargetUserId(),
                request.getValue(),
                currentUserCity
        );

        publisher.publish(event, "match." + currentUserCity.toLowerCase());
    }
}


