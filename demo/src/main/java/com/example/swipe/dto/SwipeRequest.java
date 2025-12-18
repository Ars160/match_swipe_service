package com.example.swipe.dto;

import com.example.swipe.domain.model.SwipeValue;
import lombok.Data;

@Data
public class SwipeRequest {
    private Long targetUserId;
    private SwipeValue value;
}

