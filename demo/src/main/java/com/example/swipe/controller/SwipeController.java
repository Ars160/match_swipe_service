package com.example.swipe.controller;

import com.example.swipe.dto.SwipeRequest;
import com.example.swipe.service.SwipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/swipes")
@RequiredArgsConstructor
public class SwipeController {

    private final SwipeService swipeService;

    @PostMapping
    public ResponseEntity<Void> swipe(
            @RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-Current-User-City") String currentUserCity, // Новый заголовок
            @RequestHeader("X-Target-User-City") String targetUserCity,   // Новый заголовок
            @RequestBody SwipeRequest request
    ) {
        swipeService.swipe(userId, request, currentUserCity, targetUserCity); // Передаем новые параметры
        return ResponseEntity.ok().build();
    }
}


