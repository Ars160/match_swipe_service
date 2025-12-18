package com.example.swipe.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userA;
    private Long userB;

    private LocalDateTime createdAt;

    public Match(Long userA, Long userB) {
        this.userA = userA;
        this.userB = userB;
        this.createdAt = LocalDateTime.now();
    }
}


