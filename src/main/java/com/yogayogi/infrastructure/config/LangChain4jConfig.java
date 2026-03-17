package com.yogayogi.infrastructure.config;

import org.springframework.context.annotation.Configuration;

/**
 * LangChain4j configuration notes.
 *
 * <p>Model beans ({@code ChatLanguageModel} and {@code EmbeddingModel}) are
 * provisioned automatically by the LangChain4j Spring Boot starters using
 * properties defined in {@code application.yml}:
 *
 * <ul>
 *   <li>{@code langchain4j.open-ai.chat-model.*} &rarr; OpenAI GPT-4o-mini
 *       (high-reasoning structured extraction, used sparingly)</li>
 *   <li>{@code langchain4j.ollama.embedding-model.*} &rarr; Ollama nomic-embed-text
 *       (local GPU embeddings, zero API cost, 768-dim vectors)</li>
 * </ul>
 *
 * <p>If you need to override a model bean with custom timeout / retry settings,
 * declare a {@code @Bean} here annotated with {@code @Primary} and add
 * {@code spring.main.allow-bean-definition-overriding=true} to
 * {@code application.yml}.
 */
@Configuration
public class LangChain4jConfig {
    // Model beans auto-configured by:
    //   dev.langchain4j:langchain4j-open-ai-spring-boot-starter
    //   dev.langchain4j:langchain4j-ollama-spring-boot-starter
}
