package com.yogayogi;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

/**
 * Smoke test – verifies the Spring application context loads without errors.
 *
 * <p>External dependencies (PostgreSQL, Ollama, OpenAI) are disabled via
 * property overrides so the context can start in a CI environment without
 * any running services.
 */
@SpringBootTest
@ActiveProfiles("test")
@TestPropertySource(properties = {
        // Disable Flyway so the context starts without a real database
        "spring.flyway.enabled=false",
        // Use H2 in-memory database for context loading
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;MODE=PostgreSQL",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        // none = no DDL (H2 doesn't support the pgvector 'vector' type)
        "spring.jpa.hibernate.ddl-auto=none",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
        // Disable LangChain4j auto-config that requires live endpoints
        "langchain4j.open-ai.chat-model.api-key=demo",
        "langchain4j.ollama.embedding-model.base-url=http://localhost:11434"
})
class YogayogiApplicationTests {

    @Test
    void contextLoads() {
        // If the application context starts successfully, this test passes.
    }
}
