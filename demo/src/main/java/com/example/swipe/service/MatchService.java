package com.example.swipe.service;

import com.example.swipe.domain.event.SwipeEvent;
import com.example.swipe.domain.model.Match;
import com.example.swipe.domain.model.SwipeValue;
import com.example.swipe.repository.MatchRepository;
import com.example.swipe.repository.SwipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final SwipeRepository swipeRepository;
    private final MatchRepository matchRepository;

    @Transactional
    public void processSwipe(SwipeEvent event) {

        if (event.getValue() != SwipeValue.LIKE) return;

        boolean reciprocalLike = swipeRepository
                .existsByUserIdAndTargetUserIdAndValue(
                        event.getToUserId(),
                        event.getFromUserId(),
                        SwipeValue.LIKE
                );

        if (reciprocalLike) {
            matchRepository.save(
                    new Match(event.getFromUserId(), event.getToUserId())
            );
        }
    }

}

