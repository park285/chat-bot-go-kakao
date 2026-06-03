-- 출처: 구 internal/memory/store_bootstrap.go bootstrapStatements() (memory-service 폐기로 삭제됨)
CREATE TABLE IF NOT EXISTS user_preferences (
    user_id TEXT PRIMARY KEY,
    memory_enabled BOOLEAN NOT NULL DEFAULT true,
    chat_model TEXT NOT NULL DEFAULT '',
    chat_temperature DOUBLE PRECISION,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

ALTER TABLE user_preferences ADD COLUMN IF NOT EXISTS chat_model TEXT NOT NULL DEFAULT '';
ALTER TABLE user_preferences ADD COLUMN IF NOT EXISTS chat_temperature DOUBLE PRECISION;
