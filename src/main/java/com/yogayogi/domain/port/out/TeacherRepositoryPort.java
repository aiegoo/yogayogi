package com.yogayogi.domain.port.out;

import com.yogayogi.domain.model.MatchResultDTO;
import com.yogayogi.domain.model.Teacher;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Output port – persistence operations for {@link Teacher}.
 *
 * <p>Implemented by the JPA adapter in the infrastructure layer.
 */
public interface TeacherRepositoryPort {

    Teacher save(Teacher teacher);

    Optional<Teacher> findById(UUID id);

    /**
     * Semantic search: find the top-K teachers whose bio embedding is closest
     * to the provided query embedding using cosine similarity (pgvector).
     *
     * @param queryEmbedding the student's goal embedding
     * @param topK           maximum number of results to return
     * @return ordered list of match results (best match first)
     */
    List<MatchResultDTO> findTopKBySimilarity(float[] queryEmbedding, int topK);
}
