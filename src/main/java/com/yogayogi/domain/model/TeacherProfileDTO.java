package com.yogayogi.domain.model;

import com.yogayogi.domain.model.Teacher.Difficulty;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

/**
 * Immutable DTO carrying the AI-extracted profile attributes of a teacher.
 *
 * <p>Java 21 Record – no boilerplate needed.
 */
public record TeacherProfileDTO(
        @NotBlank String name,
        @NotBlank String bio,
        /** e.g. "Gentle & Nurturing", "Power & Dynamic" */
        String vibe,
        /** e.g. "Ashtanga", "Kundalini", "Hatha" */
        String lineage,
        Difficulty technicalDifficulty,
        List<String> specialties,
        List<String> languages
) {}
