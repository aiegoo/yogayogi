package com.yogayogi.application.service;

import com.yogayogi.domain.model.Teacher;
import com.yogayogi.domain.model.TeacherProfileDTO;
import com.yogayogi.domain.port.in.TeacherProfileUseCase;
import com.yogayogi.domain.port.out.AiExtractionPort;
import com.yogayogi.domain.port.out.EmbeddingPort;
import com.yogayogi.domain.port.out.TeacherRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Application service implementing {@link TeacherProfileUseCase}.
 *
 * <p>Orchestrates AI extraction (vibe, lineage, difficulty) and embedding
 * generation before persisting the enriched teacher profile.
 *
 * <p>All methods run on Project Loom virtual threads because
 * {@code spring.threads.virtual.enabled=true} is set in application.yml.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TeacherProfileService implements TeacherProfileUseCase {

    private final TeacherRepositoryPort teacherRepository;
    private final AiExtractionPort aiExtraction;
    private final EmbeddingPort embedding;

    @Override
    @Transactional
    public UUID registerTeacher(TeacherProfileDTO dto) {
        log.info("Registering teacher: {}", dto.name());

        Teacher.Difficulty difficulty = aiExtraction.extractDifficulty(dto.bio());
        String vibe = aiExtraction.extractVibe(dto.bio());
        String lineage = aiExtraction.extractLineage(dto.bio());
        float[] bioEmbedding = embedding.embed(dto.bio());

        Teacher teacher = Teacher.builder()
                .name(dto.name())
                .bio(dto.bio())
                .vibe(vibe)
                .lineage(lineage)
                .technicalDifficulty(difficulty)
                .bioEmbedding(bioEmbedding)
                .specialties(dto.specialties())
                .languages(dto.languages())
                .available(true)
                .build();

        Teacher saved = teacherRepository.save(teacher);
        log.info("Teacher saved with id={}, vibe={}, lineage={}, difficulty={}",
                saved.getId(), vibe, lineage, difficulty);
        return saved.getId();
    }

    @Override
    @Transactional
    public TeacherProfileDTO refreshProfile(UUID teacherId) {
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new IllegalArgumentException("Teacher not found: " + teacherId));

        log.info("Refreshing AI profile for teacher id={}", teacherId);

        teacher.setVibe(aiExtraction.extractVibe(teacher.getBio()));
        teacher.setLineage(aiExtraction.extractLineage(teacher.getBio()));
        teacher.setTechnicalDifficulty(aiExtraction.extractDifficulty(teacher.getBio()));
        teacher.setBioEmbedding(embedding.embed(teacher.getBio()));

        Teacher updated = teacherRepository.save(teacher);
        return toDTO(updated);
    }

    private TeacherProfileDTO toDTO(Teacher t) {
        return new TeacherProfileDTO(
                t.getName(), t.getBio(), t.getVibe(), t.getLineage(),
                t.getTechnicalDifficulty(), t.getSpecialties(), t.getLanguages());
    }
}
