package com.yogayogi.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

/**
 * Core domain entity representing a Yoga teacher.
 *
 * <p>Stored in the {@code teachers} table. The {@code bio_embedding} column
 * is a pgvector {@code vector(1536)} used for cosine-similarity matching.
 */
@Entity
@Table(name = "teachers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String bio;

    /** AI-extracted vibe label, e.g. "Gentle & Nurturing", "Power & Energetic". */
    private String vibe;

    /** AI-extracted lineage, e.g. "Ashtanga", "Kundalini", "Yin". */
    private String lineage;

    /** AI-extracted difficulty: BEGINNER | INTERMEDIATE | ADVANCED. */
    @Enumerated(EnumType.STRING)
    private Difficulty technicalDifficulty;

    /** pgvector embedding of the teacher bio (768-dim for nomic-embed-text via Ollama). */
    @Column(name = "bio_embedding", columnDefinition = "vector(768)")
    private float[] bioEmbedding;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "teacher_specialties", joinColumns = @JoinColumn(name = "teacher_id"))
    @Column(name = "specialty")
    private List<String> specialties;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "teacher_languages", joinColumns = @JoinColumn(name = "teacher_id"))
    @Column(name = "language")
    private List<String> languages;

    private boolean available;

    public enum Difficulty {
        BEGINNER, INTERMEDIATE, ADVANCED
    }
}
