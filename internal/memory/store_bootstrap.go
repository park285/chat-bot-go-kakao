package memory

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
)

func (s *Store) bootstrap(ctx context.Context) error {
	if s.logger != nil {
		s.logger.Warn("memory_store_bootstrap_enabled",
			slog.String("warning", "Bootstrap runs startup DDL; disable DATABASE_BOOTSTRAP_ENABLED in production and use explicit migrations"),
		)
	}

	if err := s.Migrate(ctx); err != nil {
		return fmt.Errorf("run bootstrap migration: %w", err)
	}

	return nil
}

// Migrate는 memory store 테이블과 인덱스를 명시적으로 생성한다.
func (s *Store) Migrate(ctx context.Context) error {
	if s == nil || s.db == nil {
		return errors.New("memory store unavailable")
	}

	for _, stmt := range bootstrapStatements() {
		if _, err := s.db.ExecContext(ctx, stmt); err != nil {
			return fmt.Errorf("run memory migration statement: %w", err)
		}
	}

	return nil
}

func bootstrapStatements() []string {
	return []string{
		"CREATE EXTENSION IF NOT EXISTS vector",
		fmt.Sprintf(`CREATE TABLE IF NOT EXISTS %s (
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
			embedding vector(%d) NOT NULL,
			created_at timestamptz,
			updated_at timestamptz
		)`, memoryTableName, annEmbeddingDim),
		fmt.Sprintf("CREATE UNIQUE INDEX IF NOT EXISTS uq_scope_hash ON %s (scope_key, content_hash)", memoryTableName),
		fmt.Sprintf("CREATE INDEX IF NOT EXISTS idx_%s_scope_key ON %s (scope_key)", memoryTableName, memoryTableName),
		fmt.Sprintf("CREATE INDEX IF NOT EXISTS idx_%s_room_id ON %s (room_id)", memoryTableName, memoryTableName),
		fmt.Sprintf("CREATE INDEX IF NOT EXISTS idx_%s_user_id ON %s (user_id)", memoryTableName, memoryTableName),
		fmt.Sprintf("CREATE INDEX IF NOT EXISTS idx_%s_created_at ON %s (created_at)", memoryTableName, memoryTableName),
		fmt.Sprintf("CREATE INDEX IF NOT EXISTS semantic_memories_embedding_hnsw_idx ON %s USING hnsw (embedding vector_cosine_ops) WITH (m = 16, ef_construction = 128)", memoryTableName),
		`CREATE TABLE IF NOT EXISTS user_preferences (
	user_id TEXT PRIMARY KEY,
	memory_enabled BOOLEAN NOT NULL DEFAULT true,
	chat_model TEXT NOT NULL DEFAULT '',
	chat_temperature DOUBLE PRECISION,
	created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
	updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
)`,
		`ALTER TABLE user_preferences ADD COLUMN IF NOT EXISTS chat_model TEXT NOT NULL DEFAULT ''`,
		`ALTER TABLE user_preferences ADD COLUMN IF NOT EXISTS chat_temperature DOUBLE PRECISION`,
	}
}
