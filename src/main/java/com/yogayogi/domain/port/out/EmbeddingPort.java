package com.yogayogi.domain.port.out;

/**
 * Output port – generates vector embeddings for text using the local Ollama
 * model ({@code nomic-embed-text}).
 *
 * <p>Implemented by {@code infrastructure.adapter.out.ai.LangChain4jEmbeddingAdapter}.
 */
public interface EmbeddingPort {

    /**
     * Convert a text string into a dense vector embedding.
     *
     * @param text the input text (bio, goal statement, etc.)
     * @return float array representing the embedding vector
     */
    float[] embed(String text);
}
