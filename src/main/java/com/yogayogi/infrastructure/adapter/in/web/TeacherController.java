package com.yogayogi.infrastructure.adapter.in.web;

import com.yogayogi.domain.model.TeacherProfileDTO;
import com.yogayogi.domain.port.in.TeacherProfileUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

/**
 * Driving adapter: REST API for teacher profile management.
 *
 * <p>Runs on Project Loom virtual threads (enabled globally in application.yml).
 */
@RestController
@RequestMapping("/api/v1/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherProfileUseCase teacherProfileUseCase;

    /**
     * Register a new teacher. The AI extracts vibe, lineage, and difficulty
     * from the bio automatically.
     *
     * <p>POST /api/v1/teachers
     */
    @PostMapping
    public ResponseEntity<Void> register(@Valid @RequestBody TeacherProfileDTO dto) {
        UUID id = teacherProfileUseCase.registerTeacher(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    /**
     * Trigger AI re-analysis of an existing teacher's bio.
     *
     * <p>POST /api/v1/teachers/{id}/refresh
     */
    @PostMapping("/{id}/refresh")
    public ResponseEntity<TeacherProfileDTO> refresh(@PathVariable UUID id) {
        TeacherProfileDTO updated = teacherProfileUseCase.refreshProfile(id);
        return ResponseEntity.ok(updated);
    }
}
