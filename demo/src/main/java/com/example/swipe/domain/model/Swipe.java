package com.example.swipe.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "swipes", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "target_user_id"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Swipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long targetUserId;

    @Enumerated(EnumType.STRING)
    private SwipeValue value;

    private LocalDateTime createdAt;
}
