# Yogayogi 🧘

An **AI-driven matching platform** connecting Yoga teachers / institutions with students globally for live online sessions.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 (Virtual Threads / Project Loom) |
| Framework | Spring Boot 3.4 |
| Build | Maven |
| AI Orchestration | LangChain4j 0.36+ |
| Chat Model | OpenAI GPT-4o-mini (structured extraction) |
| Embedding Model | Ollama `nomic-embed-text` (local GPU, zero API cost) |
| Database | PostgreSQL 16 + pgvector extension |
| Schema Migrations | Flyway |
| Architecture | Hexagonal (Ports & Adapters) |
| Deployment | Cloudflare Tunnels |
| Hardware | Windows 11 + WSL2 + NVIDIA RTX 4050 8 GB |

---

## Architecture

```
com.yogayogi/
├── domain/               ← Pure business logic (no framework deps)
│   ├── model/            ← Entities (JPA) + Records (DTOs)
│   └── port/
│       ├── in/           ← Input ports  (use-case interfaces)
│       └── out/          ← Output ports (repository / AI / embedding interfaces)
├── application/
│   └── service/          ← Use-case implementations (orchestrate domain)
└── infrastructure/
    ├── adapter/
    │   ├── in/web/       ← REST controllers (driving adapters)
    │   └── out/
    │       ├── persistence/  ← Spring Data JPA + pgvector adapters
    │       └── ai/           ← LangChain4j embedding & extraction adapters
    └── config/           ← Spring @Configuration classes
```

---

## Quick Start (Docker Compose)

### Prerequisites (WSL2)

```bash
# Install NVIDIA Container Toolkit inside WSL2
sudo apt-get install -y nvidia-container-toolkit
sudo nvidia-ctk runtime configure --runtime=docker
sudo service docker restart

# Verify GPU is visible to Docker
docker run --rm --gpus all nvidia/cuda:12.3.0-base-ubuntu22.04 nvidia-smi
```

### 1. Configure secrets

```bash
cp .env.example .env
# Edit .env with your real OPENAI_API_KEY and POSTGRES_PASSWORD
```

### 2. Start infrastructure (PostgreSQL + Ollama GPU)

```bash
docker compose up postgres ollama ollama-init -d
```

### 3. Run the Spring Boot app

```bash
./mvnw spring-boot:run
```

Or start everything including the app and Cloudflare tunnel:

```bash
docker compose --profile full up -d
```

---

## Key Domain Concepts

| Concept | Description |
|---|---|
| **Vibe** | AI-extracted teaching style, e.g. _"Gentle & Nurturing"_, _"Power & Dynamic"_ |
| **Lineage** | Yoga tradition, e.g. _Ashtanga_, _Kundalini_, _Yin_ |
| **Technical Difficulty** | `BEGINNER` / `INTERMEDIATE` / `ADVANCED` |
| **Bio Embedding** | 768-dim vector (nomic-embed-text) stored in pgvector |
| **Cosine Similarity** | Matching metric between student goal and teacher bio embeddings |

---

## API

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/teachers` | Register a teacher (AI profile extraction auto-triggered) |
| `POST` | `/api/v1/teachers/{id}/refresh` | Re-run AI analysis on a teacher's bio |
| `POST` | `/api/v1/matching` | Find best matching teachers for a student goal |

### Example: register a teacher

```json
POST /api/v1/teachers
{
  "name": "Priya Sharma",
  "bio": "I have practised Kundalini yoga for 15 years under Yogi Bhajan's lineage...",
  "specialties": ["Kundalini", "Breathwork"],
  "languages": ["English", "Hindi"]
}
```

### Example: find matching teachers

```json
POST /api/v1/matching
{
  "studentName": "Alice",
  "goalText": "Back pain relief through gentle Yin yoga",
  "topK": 5
}
```