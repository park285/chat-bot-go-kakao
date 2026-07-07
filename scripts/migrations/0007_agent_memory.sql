-- agent memory: pgvector(HNSW) 벡터 장기메모리를 대체하는 키워드/trigram 기반 관계형 메모리.
-- 성공한 migration은 schema_migrations ledger가 skip하지만, 기존 DB 흡수와 파일 중간 실패 재시도를 위해 DDL은 멱등이어야 한다.
-- 주의: CREATE EXTENSION pg_trgm은 db-migrate 실행 롤의 extension 생성 권한을 요구한다.
-- 권한이 제한된 managed PG에서는 DBA가 사전 설치해야 하며, 그렇지 않으면 0007 전체가 실패한다.
CREATE EXTENSION IF NOT EXISTS pg_trgm;

CREATE TABLE IF NOT EXISTS memories (
    id TEXT PRIMARY KEY,
    scope_key TEXT NOT NULL,
    room_id TEXT NOT NULL,
    user_id TEXT NOT NULL,
    thread_id TEXT NOT NULL DEFAULT '',
    title TEXT,
    summary TEXT,
    body TEXT,
    tags JSONB NOT NULL DEFAULT '[]',
    importance DOUBLE PRECISION NOT NULL DEFAULT 0,
    source_kind TEXT NOT NULL DEFAULT '',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
