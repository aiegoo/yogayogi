package com.yogayogi.infrastructure.config;

import org.springframework.context.annotation.Configuration;

/**
 * Top-level Spring configuration class.
 *
 * <p>Individual beans (LangChain4j models, custom type converters, etc.)
 * are declared in dedicated {@code @Configuration} classes in this package
 * to keep concerns separated.
 */
@Configuration
public class AppConfig {
    // Bean declarations are in LangChain4jConfig and PersistenceConfig.
}
