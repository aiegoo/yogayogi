package com.yogayogi.domain.port.in;

import com.yogayogi.domain.model.TeacherProfileDTO;

import java.util.UUID;

/**
 * Input port – Teacher profile use-cases.
 *
 * <p>Implemented by {@code application.service.TeacherProfileService}.
 * Driving adapters (e.g. REST controllers) depend only on this interface.
 */
public interface TeacherProfileUseCase {

    /**
     * Register a new teacher by analysing the bio with the AI model to
     * extract Vibe, Lineage, and Technical Difficulty, then persist the
     * profile and generate a bio embedding.
     *
     * @param dto teacher profile data (name + raw bio at minimum)
     * @return the persisted teacher's UUID
     */
    UUID registerTeacher(TeacherProfileDTO dto);

    /**
     * Re-generate the AI-extracted profile attributes for an existing teacher.
     *
     * @param teacherId existing teacher UUID
     * @return updated profile DTO
     */
    TeacherProfileDTO refreshProfile(UUID teacherId);
}
