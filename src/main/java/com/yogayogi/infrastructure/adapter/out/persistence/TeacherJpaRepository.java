package com.yogayogi.infrastructure.adapter.out.persistence;

import com.yogayogi.domain.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

/**
 * Spring Data JPA repository for {@link Teacher}.
 *
 * <p>The native pgvector query uses {@code <=>} (cosine distance operator)
 * to find the K nearest bio embeddings to the query vector.
 * The similarity score is {@code 1 - distance} so that 1 = perfect match.
 */
public interface TeacherJpaRepository extends JpaRepository<Teacher, UUID> {

    /**
     * Finds the top-K teachers whose bio embedding is most similar to the
     * supplied query vector using pgvector cosine distance.
     *
     * @param queryVector the student's goal embedding as a Postgres vector literal
     * @param topK        maximum number of results
     */
    @Query(value = """
            SELECT t.id,
                   t.name,
                   t.vibe,
                   t.lineage,
                   t.technical_difficulty,
                   1 - (t.bio_embedding <=> CAST(:queryVector AS vector)) AS similarity_score
            FROM teachers t
            WHERE t.available = true
              AND t.bio_embedding IS NOT NULL
            ORDER BY t.bio_embedding <=> CAST(:queryVector AS vector)
            LIMIT :topK
            """,
            nativeQuery = true)
    List<TeacherSimilarityProjection> findTopKBySimilarity(
            @Param("queryVector") String queryVector,
            @Param("topK") int topK);
}
