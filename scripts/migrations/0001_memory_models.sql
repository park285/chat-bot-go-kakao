-- 출처: internal/memory/store_bootstrap.go bootstrapStatements() (memoryTableName="memory_models", annEmbeddingDim=1536)
CREATE EXTENSION IF NOT EXISTS vector;

CREATE TABLE IF NOT EXISTS memory_models (
    id varchar(36) PRIMARY KEY,
    scope_key varchar(255),
    content_hash varchar(64),
    room_id varchar(128),
    user_id varchar(128),
    thread_id varchar(128),
    title text,
    summary text,
    body text,
    tags jsonb,
    importance double precision NOT NULL DEFAULT 0,
    source_kind varchar(64),
    embed_model varchar(128),
    index_model varchar(128),
    embedding vector(1536) NOT NULL,
    created_at timestamptz,
    updated_at timestamptz
);

CREATE UNIQUE INDEX IF NOT EXISTS uq_scope_hash ON memory_models (scope_key, content_hash);
CREATE INDEX IF NOT EXISTS idx_memory_models_scope_key ON memory_models (scope_key);
CREATE INDEX IF NOT EXISTS idx_memory_models_room_id ON memory_models (room_id);
CREATE INDEX IF NOT EXISTS idx_memory_models_user_id ON memory_models (user_id);
CREATE INDEX IF NOT EXISTS idx_memory_models_created_at ON memory_models (created_at);
CREATE INDEX IF NOT EXISTS semantic_memories_embedding_hnsw_idx ON memory_models USING hnsw (embedding vector_cosine_ops) WITH (m = 16, ef_construction = 128);
