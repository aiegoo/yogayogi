package com.yogayogi.infrastructure.adapter.out.persistence;

import java.util.UUID;

/**
 * JPA projection interface for the pgvector similarity search native query.
 *
 * <p>Spring Data maps each column alias in the native query to the
 * corresponding getter of this interface.
 */
public interface TeacherSimilarityProjection {
    UUID getId();
    String getName();
    String getVibe();
    String getLineage();
    String getTechnicalDifficulty();
    double getSimilarityScore();
}
