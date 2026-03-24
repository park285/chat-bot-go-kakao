package factorio

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/jackc/pgx/v5/pgtype"
	_ "github.com/jackc/pgx/v5/stdlib" // pgx를 database/sql 드라이버로 등록한다.
	"github.com/pgvector/pgvector-go"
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

// UpsertChunks는 문서 청크를 source_key와 chunk_index 기준으로 갱신 저장한다.
func (s *Store) UpsertChunks(ctx context.Context, chunks []Chunk) error {
	if len(chunks) == 0 {
		return nil
	}

	tx, err := s.beginTx(ctx)
	if err != nil {
		return fmt.Errorf("begin factorio chunk upsert transaction: %w", err)
	}

	defer rollbackTx(tx)

	stmt, err := tx.PrepareContext(ctx, upsertChunksSQL())
	if err != nil {
		return fmt.Errorf("prepare factorio chunk upsert: %w", err)
	}

	defer closeStmt(stmt)

	if err := execChunkUpserts(ctx, stmt, chunks); err != nil {
		return fmt.Errorf("execute factorio chunk upserts: %w", err)
	}

	if err := tx.Commit(); err != nil {
		return fmt.Errorf("commit factorio chunk upsert: %w", err)
	}

	return nil
}

// DeleteBySourceKey는 source_key에 해당하는 청크를 모두 삭제한다.
func (s *Store) DeleteBySourceKey(ctx context.Context, sourceKey string) (int64, error) {
	result, err := s.db.ExecContext(ctx, fmt.Sprintf("DELETE FROM %s WHERE source_key = $1", chunkTableName), sourceKey)
	if err != nil {
		return 0, fmt.Errorf("delete factorio chunks by source key: %w", err)
	}

	deleted, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("read deleted factorio chunk count: %w", err)
	}

	return deleted, nil
}

// Search는 코사인 유사도 기준으로 문서 청크를 검색한다.
func (s *Store) Search(ctx context.Context, embedding []float32, opts SearchOptions) ([]SearchResult, error) {
	rows, err := s.db.QueryContext(ctx, searchChunksSQL(), pgvector.NewVector(embedding), opts.minScore(), opts.topK())
	if err != nil {
		return nil, fmt.Errorf("query factorio chunks: %w", err)
	}

	results, scanErr := scanSearchResults(rows)
	if scanErr != nil {
		return nil, fmt.Errorf("finish factorio search rows after scan failure: %w", closeRowsWithError(rows, fmt.Errorf("scan factorio search results: %w", scanErr), "close factorio chunk rows"))
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("finish factorio search rows after iteration failure: %w", closeRowsWithError(rows, fmt.Errorf("iterate factorio chunk rows: %w", err), "close factorio chunk rows"))
	}

	if err := closeRowsWithError(rows, nil, "close factorio chunk rows"); err != nil {
		return nil, fmt.Errorf("finish factorio search rows: %w", err)
	}

	return results, nil
}

// GetRevisionIDs는 source_key별 최신 revision_id 존재 여부를 조회한다.
func (s *Store) GetRevisionIDs(ctx context.Context, sourceKeys []string) (map[string]string, error) {
	if len(sourceKeys) == 0 {
		return map[string]string{}, nil
	}

	rows, err := s.db.QueryContext(ctx, revisionIDsSQL(), pgtype.FlatArray[string](sourceKeys))
	if err != nil {
		return nil, fmt.Errorf("query factorio revision ids: %w", err)
	}

	revisions, scanErr := scanRevisionIDs(rows)
	if scanErr != nil {
		return nil, fmt.Errorf("finish factorio revision rows after scan failure: %w", closeRowsWithError(rows, fmt.Errorf("scan factorio revision ids: %w", scanErr), "close factorio revision rows"))
	}

	if err := closeRowsWithError(rows, nil, "close factorio revision rows"); err != nil {
		return nil, fmt.Errorf("finish factorio revision rows: %w", err)
	}

	return revisions, nil
}

// ListSourceKeys는 source_type에 연결된 고유 source_key 목록을 반환한다.
func (s *Store) ListSourceKeys(ctx context.Context, sourceType string) ([]string, error) {
	rows, err := s.db.QueryContext(ctx, listSourceKeysSQL(), sourceType)
	if err != nil {
		return nil, fmt.Errorf("list factorio source keys: %w", err)
	}

	keys, scanErr := scanSourceKeys(rows)
	if scanErr != nil {
		return nil, fmt.Errorf("finish factorio source key rows after scan failure: %w", closeRowsWithError(rows, fmt.Errorf("scan factorio source keys: %w", scanErr), "close factorio source key rows"))
	}

	if err := closeRowsWithError(rows, nil, "close factorio source key rows"); err != nil {
		return nil, fmt.Errorf("finish factorio source key rows: %w", err)
	}

	return keys, nil
}

func (s *Store) beginTx(ctx context.Context) (*sql.Tx, error) {
	if s == nil || s.db == nil {
		return nil, errors.New("factorio store unavailable")
	}

	tx, err := s.db.BeginTx(ctx, nil)
	if err != nil {
		return nil, fmt.Errorf("begin factorio transaction: %w", err)
	}

	return tx, nil
}

func execChunkUpserts(ctx context.Context, stmt *sql.Stmt, chunks []Chunk) error {
	for i := range chunks {
		chunk := &chunks[i]

		if _, err := stmt.ExecContext(ctx, chunkUpsertArgs(chunk)...); err != nil {
			return fmt.Errorf("upsert factorio chunk %s/%d: %w", chunk.SourceKey, chunk.ChunkIndex, err)
		}
	}

	return nil
}

func chunkUpsertArgs(chunk *Chunk) []any {
	return []any{
		chunk.ID,
		chunk.SourceType,
		chunk.SourceKey,
		chunk.SourceURL,
		chunk.PageTitle,
		nullableString(chunk.Section),
		chunk.ChunkIndex,
		chunk.Content,
		chunk.ContentHash,
		pgtype.FlatArray[string](chunk.Tags),
		chunk.EmbedModel,
		pgvector.NewVector(chunk.Embedding),
		nullableString(chunk.RevisionID),
	}
}

func nullableString(value string) sql.NullString {
	trimmed := strings.TrimSpace(value)
	if trimmed == "" {
		return sql.NullString{}
	}

	return sql.NullString{String: value, Valid: true}
}

func scanSearchResults(rows *sql.Rows) ([]SearchResult, error) {
	results := make([]SearchResult, 0)

	for rows.Next() {
		result, err := scanSearchResult(rows)
		if err != nil {
			return nil, fmt.Errorf("scan factorio search row: %w", err)
		}

		results = append(results, result)
	}

	return results, nil
}

func scanSearchResult(rows *sql.Rows) (SearchResult, error) {
	var (
		result     SearchResult
		embedding  pgvector.Vector
		tags       []string
		sourceURL  sql.NullString
		section    sql.NullString
		revisionID sql.NullString
	)

	if err := rows.Scan(
		&result.ID,
		&result.SourceType,
		&result.SourceKey,
		&sourceURL,
		&result.PageTitle,
		&section,
		&result.ChunkIndex,
		&result.Content,
		&result.ContentHash,
		&tags,
		&result.EmbedModel,
		&embedding,
		&revisionID,
		&result.CreatedAt,
		&result.UpdatedAt,
		&result.Score,
	); err != nil {
		return SearchResult{}, fmt.Errorf("scan factorio search result: %w", err)
	}

	result.SourceURL = sourceURL.String
	result.Section = section.String
	result.RevisionID = revisionID.String
	result.Tags = tags
	result.Embedding = embedding.Slice()

	return result, nil
}

func scanRevisionIDs(rows *sql.Rows) (map[string]string, error) {
	revisions := make(map[string]string)

	for rows.Next() {
		var sourceKey string

		var revisionID sql.NullString

		if err := rows.Scan(&sourceKey, &revisionID); err != nil {
			return nil, fmt.Errorf("scan factorio revision id: %w", err)
		}

		if revisionID.Valid {
			revisions[sourceKey] = revisionID.String
		}
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate factorio revision rows: %w", err)
	}

	return revisions, nil
}

func scanSourceKeys(rows *sql.Rows) ([]string, error) {
	keys := make([]string, 0)

	for rows.Next() {
		var sourceKey string

		if err := rows.Scan(&sourceKey); err != nil {
			return nil, fmt.Errorf("scan factorio source key: %w", err)
		}

		keys = append(keys, sourceKey)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate factorio source key rows: %w", err)
	}

	return keys, nil
}

func rollbackTx(tx *sql.Tx) {
	if tx == nil {
		return
	}

	_ = tx.Rollback() //nolint:errcheck // 롤백 정리 실패는 추가 처리 이점이 없다.
}

func closeStmt(stmt *sql.Stmt) {
	if stmt == nil {
		return
	}

	_ = stmt.Close() //nolint:errcheck // 준비된 구문 정리 실패는 추가 처리 이점이 없다.
}

func closeRowsWithError(rows *sql.Rows, currentErr error, message string) error {
	if rows == nil {
		return currentErr
	}

	if err := rows.Close(); err != nil && currentErr == nil {
		return fmt.Errorf("%s: %w", message, err)
	}

	return currentErr
}

func upsertChunksSQL() string {
	return fmt.Sprintf(`INSERT INTO %s (
		id, source_type, source_key, source_url, page_title, section,
		chunk_index, content, content_hash, tags, embed_model, embedding, revision_id
	) VALUES (
		$1, $2, $3, $4, $5, $6,
		$7, $8, $9, $10, $11, $12, $13
	)
	ON CONFLICT (source_key, chunk_index) DO UPDATE SET
		id = EXCLUDED.id,
		source_type = EXCLUDED.source_type,
		source_url = EXCLUDED.source_url,
		page_title = EXCLUDED.page_title,
		section = EXCLUDED.section,
		content = EXCLUDED.content,
		content_hash = EXCLUDED.content_hash,
		tags = EXCLUDED.tags,
		embed_model = EXCLUDED.embed_model,
		embedding = EXCLUDED.embedding,
		revision_id = EXCLUDED.revision_id,
		updated_at = NOW()`, chunkTableName)
}

func searchChunksSQL() string {
	return fmt.Sprintf(`SELECT id, source_type, source_key, source_url, page_title, section,
		chunk_index, content, content_hash, tags, embed_model, embedding,
		revision_id, created_at, updated_at, 1 - (embedding <=> $1) AS score
	FROM %s
	WHERE 1 - (embedding <=> $1) >= $2
	ORDER BY embedding <=> $1
	LIMIT $3`, chunkTableName)
}

func revisionIDsSQL() string {
	return fmt.Sprintf(`SELECT DISTINCT source_key, revision_id
	FROM %s
	WHERE source_key = ANY($1)`, chunkTableName)
}

func listSourceKeysSQL() string {
	return fmt.Sprintf(`SELECT DISTINCT source_key
	FROM %s
	WHERE source_type = $1
	ORDER BY source_key`, chunkTableName)
}

func (o SearchOptions) topK() int {
	if o.TopK < 1 {
		return 5
	}

	return o.TopK
}

func (o SearchOptions) minScore() float64 {
	return o.MinScore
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
