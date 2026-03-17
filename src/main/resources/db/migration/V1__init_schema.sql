-- ============================================================
-- V1 – Initial schema for Yogayogi
-- Requires PostgreSQL 16 + pgvector extension
-- ============================================================

-- Enable the pgvector extension (must be done once per database)
CREATE EXTENSION IF NOT EXISTS vector;

-- ----------------------------------------------------------
-- teachers
-- ----------------------------------------------------------
CREATE TABLE teachers (
    id                   UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
    name                 VARCHAR(255) NOT NULL,
    bio                  TEXT         NOT NULL,
    vibe                 VARCHAR(255),
    lineage              VARCHAR(255),
    technical_difficulty VARCHAR(50),
    -- 768-dim embedding produced by nomic-embed-text via Ollama
    bio_embedding        vector(768),
    available            BOOLEAN      NOT NULL DEFAULT TRUE
);

-- Cosine-similarity index (IVFFlat) for fast approximate nearest-neighbour search.
-- Adjust lists to sqrt(row_count) after the table is populated.
CREATE INDEX idx_teachers_bio_embedding
    ON teachers USING ivfflat (bio_embedding vector_cosine_ops)
    WITH (lists = 100);

-- ----------------------------------------------------------
-- teacher_specialties  (element collection)
-- ----------------------------------------------------------
CREATE TABLE teacher_specialties (
    teacher_id UUID         NOT NULL REFERENCES teachers (id) ON DELETE CASCADE,
    specialty  VARCHAR(255) NOT NULL
);

-- ----------------------------------------------------------
-- teacher_languages  (element collection)
-- ----------------------------------------------------------
CREATE TABLE teacher_languages (
    teacher_id UUID         NOT NULL REFERENCES teachers (id) ON DELETE CASCADE,
    language   VARCHAR(100) NOT NULL
);

-- ----------------------------------------------------------
-- students
-- ----------------------------------------------------------
CREATE TABLE students (
    id             UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
    name           VARCHAR(255) NOT NULL,
    goal           TEXT         NOT NULL,
    -- 768-dim embedding of the student's goal statement
    goal_embedding vector(768)
);

-- ----------------------------------------------------------
-- sessions
-- ----------------------------------------------------------
CREATE TABLE sessions (
    id           UUID        PRIMARY KEY DEFAULT gen_random_uuid(),
    teacher_id   UUID        NOT NULL REFERENCES teachers (id),
    student_id   UUID        NOT NULL REFERENCES students (id),
    scheduled_at TIMESTAMPTZ NOT NULL,
    type         VARCHAR(50) NOT NULL,
    status       VARCHAR(50) NOT NULL DEFAULT 'PENDING'
);

CREATE INDEX idx_sessions_teacher_id ON sessions (teacher_id);
CREATE INDEX idx_sessions_student_id ON sessions (student_id);
