package com.example.swipe.repository;

import com.example.swipe.domain.model.Swipe;
import com.example.swipe.domain.model.SwipeValue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SwipeRepository extends JpaRepository<Swipe, Long> {

    Optional<Swipe> findByUserIdAndTargetUserId(Long userId, Long targetUserId);

    boolean existsByUserIdAndTargetUserIdAndValue(
            Long userId,
            Long targetUserId,
            SwipeValue value
    );
}
