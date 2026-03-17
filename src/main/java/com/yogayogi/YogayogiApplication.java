package com.yogayogi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Yogayogi – AI-driven Yoga teacher-student matching platform.
 *
 * <p>Architecture: Hexagonal (Ports &amp; Adapters)
 * <ul>
 *   <li>{@code domain}  – pure business logic; no framework dependencies</li>
 *   <li>{@code application} – orchestrates domain use-cases via services</li>
 *   <li>{@code infrastructure} – Spring, JPA, LangChain4j adapters</li>
 * </ul>
 *
 * <p>Virtual Threads (Project Loom) are enabled via {@code spring.threads.virtual.enabled=true}
 * in {@code application.yml}, so all servlet threads are virtual threads automatically.
 */
@SpringBootApplication
public class YogayogiApplication {

    public static void main(String[] args) {
        SpringApplication.run(YogayogiApplication.class, args);
    }
}
