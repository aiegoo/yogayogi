package com.yogayogi.domain.model;

import jakarta.validation.constraints.NotBlank;

/**
 * Immutable DTO representing a student's matching goal.
 *
 * <p>Examples:
 * <ul>
 *   <li>{@code "Back pain relief through gentle Yin yoga"}</li>
 *   <li>{@code "Vinyasa flow for stress reduction"}</li>
 * </ul>
 */
public record YogiGoalDTO(
        @NotBlank String studentName,
        @NotBlank String goalText,
        /** Maximum number of teacher matches to return. Must be positive. */
        int topK
) {
    public YogiGoalDTO {
        if (topK <= 0) {
            throw new IllegalArgumentException("topK must be a positive integer, got: " + topK);
        }
    }

    /** Factory method that normalises a non-positive topK to the default of 5. */
    public static YogiGoalDTO withDefaultTopK(String studentName, String goalText) {
        return new YogiGoalDTO(studentName, goalText, 5);
    }
}
