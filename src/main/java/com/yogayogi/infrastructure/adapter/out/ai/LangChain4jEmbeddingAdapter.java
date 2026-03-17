package com.yogayogi.infrastructure.adapter.out.ai;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import com.yogayogi.domain.port.out.EmbeddingPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Driven adapter: generates vector embeddings via LangChain4j's Ollama
 * {@code nomic-embed-text} model (768-dimensional, runs locally on the GPU).
 *
 * <p>Using Ollama for embeddings avoids consuming OpenAI API quota.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class LangChain4jEmbeddingAdapter implements EmbeddingPort {

    /** Auto-configured by {@code langchain4j-ollama-spring-boot-starter}. */
    private final EmbeddingModel embeddingModel;

    @Override
    public float[] embed(String text) {
        log.debug("Generating embedding for text (length={})", text.length());
        TextSegment segment = TextSegment.from(text);
        Embedding embedding = embeddingModel.embed(segment).content();
        return embedding.vector();
    }
}
