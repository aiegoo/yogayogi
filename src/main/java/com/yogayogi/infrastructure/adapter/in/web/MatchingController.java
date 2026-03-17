package com.yogayogi.infrastructure.adapter.in.web;

import com.yogayogi.domain.model.MatchResultDTO;
import com.yogayogi.domain.model.YogiGoalDTO;
import com.yogayogi.domain.port.in.YogiMatchingUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Driving adapter: REST API for Yogi (student) teacher-matching.
 *
 * <p>Accepts a student's goal description and returns ranked teacher matches
 * based on cosine similarity of pgvector embeddings.
 */
@RestController
@RequestMapping("/api/v1/matching")
@RequiredArgsConstructor
public class MatchingController {

    private final YogiMatchingUseCase yogiMatchingUseCase;

    /**
     * Find the best matching teachers for a student's goal.
     *
     * <p>POST /api/v1/matching
     *
     * <p>Example request body:
     * <pre>{@code
     * {
     *   "studentName": "Alice",
     *   "goalText": "Back pain relief through gentle Yin yoga",
     *   "topK": 5
     * }
     * }</pre>
     */
    @PostMapping
    public ResponseEntity<List<MatchResultDTO>> match(@Valid @RequestBody YogiGoalDTO goal) {
        List<MatchResultDTO> matches = yogiMatchingUseCase.findMatches(goal);
        return ResponseEntity.ok(matches);
    }
}
