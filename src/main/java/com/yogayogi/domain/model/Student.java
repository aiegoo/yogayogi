package com.yogayogi.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Core domain entity representing a yoga student / yogi.
 *
 * <p>The {@code goal_embedding} column stores the pgvector representation of
 * the student's stated goal, used for cosine-similarity matching against
 * {@link Teacher#getBioEmbedding()}.
 */
@Entity
@Table(name = "students")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String goal;

    /** pgvector embedding of the student's goal statement. */
    @Column(name = "goal_embedding", columnDefinition = "vector(768)")
    private float[] goalEmbedding;
}
