package com.example.swipe.domain.event;

import com.example.swipe.domain.model.SwipeValue;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SwipeEvent {
    private Long fromUserId;
    private Long toUserId;
    private SwipeValue value;
    private String city;
}


