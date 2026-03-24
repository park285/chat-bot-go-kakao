package factorio

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib" // pgx를 database/sql 드라이버로 등록한다.
)

const (
	chunkEmbeddingDim = 1536
	chunkTableName    = "factorio_documents"
)

// Chunk는 Factorio 문서 청크와 임베딩 메타데이터를 표현한다.
type Chunk struct {
	ID          string
	SourceType  string
	SourceKey   string
	SourceURL   string
	PageTitle   string
	Section     string
	ChunkIndex  int
	Content     string
	ContentHash string
	Tags        []string
	EmbedModel  string
	Embedding   []float32
	RevisionID  string
	CreatedAt   time.Time
	UpdatedAt   time.Time
}

// SearchResult는 검색 점수와 함께 청크를 반환한다.
type SearchResult struct {
	Chunk

	Score float64
}

// SearchOptions는 검색 기본 옵션을 정의한다.
type SearchOptions struct {
	TopK     int
	MinScore float64
}

// StoreOptions는 SQL 연결 풀 설정을 정의한다.
type StoreOptions struct {
	MaxOpenConns    int
	MaxIdleConns    int
	ConnMaxLifetime time.Duration
}

// Store는 Factorio 문서 저장소 접근을 담당한다.
type Store struct {
	db     *sql.DB
	logger *slog.Logger
}

// NewStore는 Postgres 기반 Factorio 저장소를 생성하고 연결을 검증한다.
func NewStore(ctx context.Context, databaseURL string, opts StoreOptions, logger *slog.Logger) (*Store, error) {
	if strings.TrimSpace(databaseURL) == "" {
		return nil, errors.New("database url is required")
	}

	db, err := sql.Open("pgx", databaseURL)
	if err != nil {
		return nil, fmt.Errorf("open factorio sql db: %w", err)
	}

	configureSQLDB(db, opts)

	if err := db.PingContext(ctx); err != nil {
		_ = db.Close() //nolint:errcheck // 생성 실패 시 정리 단계에서는 추가 처리할 작업이 없다.

		return nil, fmt.Errorf("ping factorio sql db: %w", err)
	}

	return &Store{db: db, logger: logger}, nil
}

func configureSQLDB(db *sql.DB, opts StoreOptions) {
	if db == nil {
		return
	}

	if opts.MaxOpenConns > 0 {
		db.SetMaxOpenConns(opts.MaxOpenConns)
	}

	if opts.MaxIdleConns >= 0 {
		db.SetMaxIdleConns(opts.MaxIdleConns)
	}

	if opts.ConnMaxLifetime > 0 {
		db.SetConnMaxLifetime(opts.ConnMaxLifetime)
	}
}

// Migrate는 Factorio 문서 테이블과 인덱스를 생성한다.
func (s *Store) Migrate(ctx context.Context) error {
	if s == nil || s.db == nil {
		return errors.New("factorio store unavailable")
	}

	for _, stmt := range migrateStatements() {
		if _, err := s.db.ExecContext(ctx, stmt); err != nil {
			return fmt.Errorf("run factorio migration: %w", err)
		}
	}

	return nil
}

func migrateStatements() []string {
	return []string{
		"CREATE EXTENSION IF NOT EXISTS vector",
		"CREATE EXTENSION IF NOT EXISTS pgcrypto",
		fmt.Sprintf(`CREATE TABLE IF NOT EXISTS %s (
			id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
			source_type TEXT NOT NULL,
			source_key TEXT NOT NULL,
			source_url TEXT,
			page_title TEXT NOT NULL,
			section TEXT,
			chunk_index INT NOT NULL DEFAULT 0,
			content TEXT NOT NULL,
			content_hash TEXT NOT NULL,
			tags TEXT[],
			embed_model TEXT NOT NULL,
			embedding vector(%d) NOT NULL,
			revision_id TEXT,
			created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
			updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
			UNIQUE (source_key, chunk_index)
		)`, chunkTableName, chunkEmbeddingDim),
		fmt.Sprintf("CREATE INDEX IF NOT EXISTS idx_%s_source_key ON %s (source_key)", chunkTableName, chunkTableName),
		fmt.Sprintf("CREATE INDEX IF NOT EXISTS idx_%s_embedding_hnsw ON %s USING hnsw (embedding vector_cosine_ops)", chunkTableName, chunkTableName),
	}
}

// Close는 저장소 연결을 종료한다.
func (s *Store) Close() error {
	if s == nil || s.db == nil {
		return nil
	}

	if err := s.db.Close(); err != nil {
		return fmt.Errorf("close factorio sql db: %w", err)
	}

	return nil
}
