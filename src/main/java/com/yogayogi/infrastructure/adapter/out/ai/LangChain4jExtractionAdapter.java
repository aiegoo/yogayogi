package com.yogayogi.infrastructure.adapter.out.ai;

import com.yogayogi.domain.model.Teacher.Difficulty;
import com.yogayogi.domain.port.out.AiExtractionPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Driven adapter implementing {@link AiExtractionPort}.
 *
 * <p>Delegates to the LangChain4j declarative {@link TeacherBioExtractor}
 * AI service proxy, which is auto-wired by the LangChain4j Spring Boot starter.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class LangChain4jExtractionAdapter implements AiExtractionPort {

    private final TeacherBioExtractor bioExtractor;

    @Override
    public String extractVibe(String bio) {
        String vibe = bioExtractor.extractVibe(bio).trim();
        log.debug("Extracted vibe: {}", vibe);
        return vibe;
    }

    @Override
    public String extractLineage(String bio) {
        String lineage = bioExtractor.extractLineage(bio).trim();
        log.debug("Extracted lineage: {}", lineage);
        return lineage;
    }

    @Override
    public Difficulty extractDifficulty(String bio) {
        String raw = bioExtractor.extractDifficultyRaw(bio).trim().toUpperCase();
        log.debug("Extracted difficulty (raw): {}", raw);
        try {
            return Difficulty.valueOf(raw);
        } catch (IllegalArgumentException e) {
            log.warn("Could not parse difficulty '{}', defaulting to INTERMEDIATE", raw);
            return Difficulty.INTERMEDIATE;
        }
    }
}
