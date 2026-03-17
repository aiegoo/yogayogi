package com.yogayogi.application.service;

import com.yogayogi.domain.model.MatchResultDTO;
import com.yogayogi.domain.model.YogiGoalDTO;
import com.yogayogi.domain.port.in.YogiMatchingUseCase;
import com.yogayogi.domain.port.out.EmbeddingPort;
import com.yogayogi.domain.port.out.TeacherRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Application service implementing {@link YogiMatchingUseCase}.
 *
 * <p>Converts a student's goal statement into an embedding and delegates the
 * cosine-similarity search to the repository port (pgvector native query).
 *
 * <p>Runs on Project Loom virtual threads.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class YogiMatchingService implements YogiMatchingUseCase {

    private final TeacherRepositoryPort teacherRepository;
    private final EmbeddingPort embedding;

    @Override
    @Transactional(readOnly = true)
    public List<MatchResultDTO> findMatches(YogiGoalDTO goal) {
        log.info("Finding matches for student='{}', goal='{}', topK={}",
                goal.studentName(), goal.goalText(), goal.topK());

        float[] goalEmbedding = embedding.embed(goal.goalText());
        List<MatchResultDTO> results = teacherRepository.findTopKBySimilarity(goalEmbedding, goal.topK());

        log.info("Found {} matches for student='{}'", results.size(), goal.studentName());
        return results;
    }
}
