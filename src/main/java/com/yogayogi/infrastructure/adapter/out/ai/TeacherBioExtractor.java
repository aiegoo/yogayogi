package com.yogayogi.infrastructure.adapter.out.ai;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

/**
 * LangChain4j declarative AI service that extracts structured profile
 * attributes from a free-text teacher bio.
 *
 * <p>Annotated with {@code @AiService} so LangChain4j + Spring Boot
 * auto-configuration creates a proxy bean backed by the OpenAI chat model.
 *
 * <p>This interface is also the infrastructure implementation of
 * {@link com.yogayogi.domain.port.out.AiExtractionPort} — the concrete
 * adapter class ({@link LangChain4jExtractionAdapter}) delegates to it.
 */
@AiService
public interface TeacherBioExtractor {

    @SystemMessage("""
            You are an expert yoga profiler. Your task is to read a yoga teacher's bio
            and return a concise, single-line answer.
            """)
    @UserMessage("""
            From the following teacher bio, extract only the teaching VIBE in 3-5 words.
            Examples: "Gentle & Nurturing", "Power & Dynamic", "Spiritual & Meditative".
            Bio: {{it}}
            """)
    String extractVibe(String bio);

    @SystemMessage("""
            You are an expert yoga profiler. Your task is to read a yoga teacher's bio
            and return a concise, single-line answer.
            """)
    @UserMessage("""
            From the following teacher bio, identify the primary yoga LINEAGE or style in 1-3 words.
            Examples: Ashtanga, Kundalini, Hatha, Yin, Vinyasa, Iyengar.
            If multiple lineages are mentioned, return the most prominent one.
            Bio: {{it}}
            """)
    String extractLineage(String bio);

    @SystemMessage("""
            You are an expert yoga profiler. Reply with exactly one word.
            """)
    @UserMessage("""
            From the following teacher bio, classify the technical difficulty level.
            Reply with exactly one of: BEGINNER, INTERMEDIATE, ADVANCED.
            Bio: {{it}}
            """)
    String extractDifficultyRaw(String bio);
}
