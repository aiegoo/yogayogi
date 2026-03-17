package com.yogayogi.domain.model;

import java.util.UUID;

/**
 * Immutable DTO representing a single teacher match result.
 *
 * <p>Contains the teacher summary and the cosine-similarity score (0–1).
 */
public record MatchResultDTO(
        UUID teacherId,
        String teacherName,
        String vibe,
        String lineage,
        Teacher.Difficulty technicalDifficulty,
        /** Cosine similarity score in [0, 1]. Higher is better. */
        double similarityScore,
        String matchReason
) {}
