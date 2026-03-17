package com.yogayogi.infrastructure.adapter.out.persistence;

import com.yogayogi.domain.model.MatchResultDTO;
import com.yogayogi.domain.model.Teacher;
import com.yogayogi.domain.model.Teacher.Difficulty;
import com.yogayogi.domain.port.out.TeacherRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Driven adapter implementing {@link TeacherRepositoryPort}.
 *
 * <p>Wraps {@link TeacherJpaRepository} and converts pgvector float arrays
 * into the Postgres {@code vector} literal format expected by the native query.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TeacherRepositoryAdapter implements TeacherRepositoryPort {

    private final TeacherJpaRepository jpaRepository;

    @Override
    public Teacher save(Teacher teacher) {
        return jpaRepository.save(teacher);
    }

    @Override
    public Optional<Teacher> findById(UUID id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<MatchResultDTO> findTopKBySimilarity(float[] queryEmbedding, int topK) {
        String vectorLiteral = toVectorLiteral(queryEmbedding);
        List<TeacherSimilarityProjection> projections =
                jpaRepository.findTopKBySimilarity(vectorLiteral, topK);

        return projections.stream()
                .map(p -> new MatchResultDTO(
                        p.getId(),
                        p.getName(),
                        p.getVibe(),
                        p.getLineage(),
                        parseDifficulty(p.getTechnicalDifficulty()),
                        p.getSimilarityScore(),
                        buildMatchReason(p)))
                .collect(Collectors.toList());
    }

    /**
     * Converts a float array to the pgvector literal format, e.g.
     * {@code [0.1, 0.2, 0.3]}.
     */
    private static String toVectorLiteral(float[] vector) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < vector.length; i++) {
            if (i > 0) sb.append(',');
            sb.append(vector[i]);
        }
        sb.append(']');
        return sb.toString();
    }

    private static Difficulty parseDifficulty(String raw) {
        if (raw == null) return Difficulty.INTERMEDIATE;
        try {
            return Difficulty.valueOf(raw.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Difficulty.INTERMEDIATE;
        }
    }

    private static String buildMatchReason(TeacherSimilarityProjection p) {
        return String.format("Matched on vibe='%s', lineage='%s', difficulty=%s (score=%.3f)",
                p.getVibe(), p.getLineage(), p.getTechnicalDifficulty(), p.getSimilarityScore());
    }
}
