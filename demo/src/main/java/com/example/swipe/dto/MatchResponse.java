package com.example.swipe.dto;

import java.time.LocalDateTime;

public record MatchResponse(
        Long matchId,
        Long userA,
        Long userB,
        LocalDateTime createdAt
) {}

