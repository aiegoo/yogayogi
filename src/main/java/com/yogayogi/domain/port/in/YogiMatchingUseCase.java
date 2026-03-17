package com.yogayogi.domain.port.in;

import com.yogayogi.domain.model.MatchResultDTO;
import com.yogayogi.domain.model.YogiGoalDTO;

import java.util.List;

/**
 * Input port – Yogi (student) matching use-cases.
 *
 * <p>Implemented by {@code application.service.YogiMatchingService}.
 */
public interface YogiMatchingUseCase {

    /**
     * Find the best matching teachers for a student's stated goal using
     * cosine similarity between the goal embedding and teacher bio embeddings.
     *
     * @param goal the student's goal statement and search parameters
     * @return ordered list of match results (best match first)
     */
    List<MatchResultDTO> findMatches(YogiGoalDTO goal);
}
