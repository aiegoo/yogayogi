package com.yogayogi.domain.port.out;

import com.yogayogi.domain.model.Teacher.Difficulty;

/**
 * Output port – AI-powered extraction of structured attributes from free-text
 * teacher bios.
 *
 * <p>Implemented by {@code infrastructure.adapter.out.ai.LangChain4jExtractionAdapter}
 * using a LangChain4j declarative {@code @AiService}.
 */
public interface AiExtractionPort {

    /**
     * Extract the "Vibe" from a teacher bio.
     * Examples: "Gentle &amp; Nurturing", "Power &amp; Dynamic", "Spiritual &amp; Meditative"
     */
    String extractVibe(String bio);

    /**
     * Extract the yoga lineage from a teacher bio.
     * Examples: "Ashtanga", "Kundalini", "Hatha", "Yin", "Vinyasa"
     */
    String extractLineage(String bio);

    /**
     * Extract the technical difficulty from a teacher bio.
     *
     * @return one of BEGINNER | INTERMEDIATE | ADVANCED
     */
    Difficulty extractDifficulty(String bio);
}
