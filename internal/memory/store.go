package memory

import (
	"context"
	"crypto/sha256"
	"database/sql"
	"encoding/hex"
	"encoding/json"
	"errors"
	"fmt"
	"log/slog"
	"math"
	"sort"
	"strings"
	"time"

	"github.com/google/uuid"
	"github.com/jackc/pgx/v5/pgconn"
	_ "github.com/jackc/pgx/v5/stdlib" // Register pgx as the database/sql driver for the memory store.
	"github.com/pgvector/pgvector-go"
)

const (
	annEmbeddingDim               = 1536
	defaultSemanticDedupThreshold = 0.95
	memoryTableName               = "memory_models"
	undefinedTableSQLState        = "42P01"
)

// ErrNoSimilarRecord is returned by FindSimilar when no record meets the similarity threshold.
var ErrNoSimilarRecord = errors.New("no similar memory record found")

var validHNSWIterativeScanModes = map[string]bool{
	"relaxed_order": true,
	"strict_order":  true,
	"off":           true,
}

type Hit struct {
	ID    string
	Score float64
}

type Record struct {
	ID          string
	ScopeKey    string
	ContentHash string
	RoomID      string
	UserID      string
	ThreadID    string
	Title       string
	Summary     string
	Body        string
	Tags        []string
	Importance  float64
	SourceKind  string
	EmbedModel  string
	IndexModel  string
	CreatedAt   time.Time
	UpdatedAt   time.Time
}

type SearchResult struct {
	Record

	Score float64
}

type UpsertInput struct {
	ScopeKey   string
	RoomID     string
	UserID     string
	ThreadID   string
	Title      string
	Summary    string
	Body       string
	Tags       []string
	Importance float64
	SourceKind string
	EmbedModel string
	IndexModel string
	Embedding  []float32
	CreatedAt  time.Time
}

type SearchOptions struct {
	Limit               int
	MinScore            float64
	SemanticWeight      float64
	ImportanceWeight    float64
	FreshnessWeight     float64
	FreshnessHalfLife   time.Duration
	CandidateMultiplier int
	HNSWEFSearch        int
	HNSWIterativeScan   string
	Now                 time.Time
}

type MigrationResult struct {
	FromScope string
	ToScope   string
	Processed int
	Deleted   int64
}

type memoryModel struct {
	ID          string
	ScopeKey    string
	ContentHash string
	RoomID      string
	UserID      string
	ThreadID    string
	Title       string
	Summary     string
	Body        string
	Tags        []string
	Importance  float64
	SourceKind  string
	EmbedModel  string
	IndexModel  string
	Embedding   pgvector.Vector
	CreatedAt   time.Time
	UpdatedAt   time.Time
}

type searchRow struct {
	ID            string
	ScopeKey      string
	RoomID        string
	UserID        string
	ThreadID      string
	Title         string
	Summary       string
	Body          string
	Tags          []string
	Importance    float64
	SourceKind    string
	EmbedModel    string
	IndexModel    string
	CreatedAt     time.Time
	UpdatedAt     time.Time
	SemanticScore float64
	FinalScore    *float64
}

type StoreOptions struct {
	BootstrapEnabled bool
	MaxOpenConns     int
	MaxIdleConns     int
	ConnMaxLifetime  time.Duration
	ConnMaxIdleTime  time.Duration
}

type Store struct {
	db     *sql.DB
	logger *slog.Logger
}

type searchPlan struct {
	scopeKey       string
	queryVector    pgvector.Vector
	opts           SearchOptions
	candidateLimit int
}

type searchScoreProjection struct {
	sql  string
	vars []any
}

type sqlExecutor interface {
	ExecContext(ctx context.Context, query string, args ...any) (sql.Result, error)
}

type rowScanner interface {
	Scan(dest ...any) error
}

const defaultSearchCandidateMultiplier = 8

func NewStore(ctx context.Context, databaseURL string, embeddingDim int, opts StoreOptions, logger *slog.Logger) (*Store, error) {
	if strings.TrimSpace(databaseURL) == "" {
		return nil, errors.New("database url is required")
	}

	if embeddingDim != annEmbeddingDim {
		return nil, fmt.Errorf("db-native vector search currently requires MEMORY_EMBED_DIM=%d, got %d", annEmbeddingDim, embeddingDim)
	}

	db, err := sql.Open("pgx", databaseURL)
	if err != nil {
		return nil, fmt.Errorf("connect postgres with native sql: %w", err)
	}

	if err := configureSQLDB(db, opts); err != nil {
		_ = db.Close() //nolint:errcheck // Constructor cleanup best effort.
		return nil, fmt.Errorf("configure memory store sql db: %w", err)
	}

	store := &Store{db: db, logger: logger}

	if opts.BootstrapEnabled {
		if err := store.bootstrap(ctx); err != nil {
			store.Close()
			return nil, fmt.Errorf("bootstrap memory store: %w", err)
		}
	}

	return store, nil
}

func configureSQLDB(db *sql.DB, opts StoreOptions) error {
	if db == nil {
		return nil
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

	if opts.ConnMaxIdleTime > 0 {
		db.SetConnMaxIdleTime(opts.ConnMaxIdleTime)
	}

	return nil
}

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
	created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
	updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
)`,
	}
}

func (s *Store) IsMemoryEnabled(ctx context.Context, userID string) (bool, error) {
	if s == nil || s.db == nil {
		return true, nil
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return true, nil
	}

	var enabled bool

	err := s.db.QueryRowContext(ctx,
		"SELECT memory_enabled FROM user_preferences WHERE user_id = $1",
		userID,
	).Scan(&enabled)

	if errors.Is(err, sql.ErrNoRows) {
		return true, nil
	}

	if err != nil {
		if isUndefinedTableError(err) {
			if s.logger != nil {
				s.logger.Warn("memory_preference_schema_missing",
					slog.String("hint", "run cmd/memory-migrate to create user_preferences"),
					slog.String("user_id", userID),
					slog.Any("error", err),
				)
			}

			return true, nil
		}

		return true, fmt.Errorf("query memory preference: %w", err)
	}

	return enabled, nil
}

func (s *Store) SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error {
	if s == nil || s.db == nil {
		return errors.New("memory store unavailable")
	}

	userID = strings.TrimSpace(userID)
	if userID == "" {
		return errors.New("user id is required")
	}

	_, err := s.db.ExecContext(ctx,
		`INSERT INTO user_preferences (user_id, memory_enabled, created_at, updated_at)
		 VALUES ($1, $2, now(), now())
		 ON CONFLICT (user_id) DO UPDATE SET memory_enabled = $2, updated_at = now()`,
		userID, enabled,
	)
	if err != nil {
		return fmt.Errorf("upsert memory preference: %w", err)
	}

	return nil
}

func (s *Store) Close() {
	if s == nil || s.db == nil {
		return
	}

	_ = s.db.Close() //nolint:errcheck // Close errors during shutdown are not actionable for the store wrapper.
}

func (s *Store) Ping(ctx context.Context) error {
	if s == nil || s.db == nil {
		return errors.New("memory store unavailable")
	}

	if err := s.db.PingContext(ctx); err != nil {
		return fmt.Errorf("ping memory sql db: %w", err)
	}

	return nil
}

func isUndefinedTableError(err error) bool {
	var pgErr *pgconn.PgError

	return errors.As(err, &pgErr) && pgErr.Code == undefinedTableSQLState
}

func (s *Store) Search(ctx context.Context, scopeKey string, embedding []float32, opts *SearchOptions) ([]SearchResult, error) {
	results, err := s.searchInternal(ctx, scopeKey, embedding, opts)
	if err != nil {
		return nil, fmt.Errorf("search semantic memories: %w", err)
	}

	if len(results) == 0 {
		return nil, nil
	}

	records, err := s.LoadRecords(ctx, searchResultIDs(results))
	if err != nil {
		return nil, fmt.Errorf("load searched memory records: %w", err)
	}

	return hydrateSearchResults(results, records), nil
}

func (s *Store) SearchCandidates(ctx context.Context, scopeKey string, embedding []float32, opts *SearchOptions) ([]Hit, error) {
	results, err := s.searchInternal(ctx, scopeKey, embedding, opts)
	if err != nil {
		return nil, fmt.Errorf("search candidate semantic memories: %w", err)
	}

	if len(results) == 0 {
		return nil, nil
	}

	hits := make([]Hit, 0, len(results))
	for i := range results {
		hits = append(hits, Hit{ID: results[i].ID, Score: results[i].Score})
	}

	return hits, nil
}

func (s *Store) searchInternal(ctx context.Context, scopeKey string, embedding []float32, opts *SearchOptions) ([]SearchResult, error) {
	searchOpts := SearchOptions{}

	if opts != nil {
		searchOpts = *opts
	}

	plan := newSearchPlan(scopeKey, embedding, searchOpts)

	rows, err := runSearchPlan(ctx, s.db, plan)
	if err != nil {
		return nil, fmt.Errorf("native vector search semantic memories: %w", err)
	}

	return buildSearchResults(rows, plan.opts), nil
}

func (s *Store) LoadRecords(ctx context.Context, ids []string) ([]Record, error) {
	if len(ids) == 0 {
		return nil, nil
	}

	normalizedIDs := normalizeRecordIDs(ids)
	if len(normalizedIDs) == 0 {
		return nil, nil
	}

	//nolint:gosec // Query shape is assembled from package constants and internally generated placeholders only.
	query := fmt.Sprintf(
		`SELECT id, scope_key, content_hash, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, embed_model, index_model, created_at, updated_at
		FROM %s
		WHERE id IN (%s)`,
		memoryTableName,
		strings.Join(numberedPlaceholders(1, len(normalizedIDs)), ", "),
	)

	args := make([]any, 0, len(normalizedIDs))
	for _, id := range normalizedIDs {
		args = append(args, id)
	}

	rows, err := s.db.QueryContext(ctx, query, args...)
	if err != nil {
		return nil, fmt.Errorf("load semantic memories by id: %w", err)
	}
	defer rows.Close() //nolint:errcheck // Read-only query cleanup.

	recordsByID := make(map[string]Record, len(normalizedIDs))

	for rows.Next() {
		record, scanErr := scanRecord(rows)
		if scanErr != nil {
			return nil, fmt.Errorf("scan semantic memory record: %w", scanErr)
		}

		recordsByID[record.ID] = record
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate semantic memory records: %w", err)
	}

	records := make([]Record, 0, len(normalizedIDs))
	for _, id := range normalizedIDs {
		record, ok := recordsByID[id]
		if !ok {
			continue
		}

		records = append(records, record)
	}

	return records, nil
}

// ListCursor represents a pagination cursor for ListByScope.
type ListCursor struct {
	UpdatedAt time.Time
	ID        string
}

// IsZero returns true if the cursor is empty.
func (c ListCursor) IsZero() bool {
	return c.UpdatedAt.IsZero() && c.ID == ""
}

// ListOptions configures ListByScope pagination.
type ListOptions struct {
	Limit  int
	Cursor ListCursor
}

// ListResult contains paginated records and the cursor for the next page.
type ListResult struct {
	Records []Record
	Next    *ListCursor
}

// Normalized returns a copy with defaults applied.
func (o ListOptions) Normalized() ListOptions {
	out := o
	if out.Limit <= 0 {
		out.Limit = 50
	}

	if out.Limit > 500 {
		out.Limit = 500
	}

	return out
}

func (s *Store) ListByScope(ctx context.Context, scopeKey string, opts ...ListOptions) (ListResult, error) {
	o := ListOptions{Limit: 50}

	if len(opts) > 0 {
		o = opts[0].Normalized()
	}

	args := []any{strings.TrimSpace(scopeKey)}
	query := fmt.Sprintf(
		`SELECT id, scope_key, content_hash, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, embed_model, index_model, created_at, updated_at
		FROM %s
		WHERE scope_key = $1`,
		memoryTableName,
	)

	if !o.Cursor.IsZero() {
		query += fmt.Sprintf(" AND (updated_at < $%d OR (updated_at = $%d AND id > $%d))", len(args)+1, len(args)+2, len(args)+3)

		args = append(args, o.Cursor.UpdatedAt, o.Cursor.UpdatedAt, o.Cursor.ID)
	}

	query += fmt.Sprintf(" ORDER BY updated_at DESC, id ASC LIMIT $%d", len(args)+1)

	args = append(args, o.Limit)

	rows, err := s.db.QueryContext(ctx, query, args...)
	if err != nil {
		return ListResult{}, fmt.Errorf("list semantic memories: %w", err)
	}
	defer rows.Close() //nolint:errcheck // Read-only query cleanup.

	records := make([]Record, 0, o.Limit)

	for rows.Next() {
		record, scanErr := scanRecord(rows)
		if scanErr != nil {
			return ListResult{}, fmt.Errorf("scan list semantic memory row: %w", scanErr)
		}

		records = append(records, record)
	}

	if err := rows.Err(); err != nil {
		return ListResult{}, fmt.Errorf("iterate semantic memory rows: %w", err)
	}

	result := ListResult{Records: records}
	if len(records) == o.Limit {
		last := records[len(records)-1]

		result.Next = &ListCursor{UpdatedAt: last.UpdatedAt, ID: last.ID}
	}

	return result, nil
}

func (s *Store) DeleteByID(ctx context.Context, id string) error {
	if strings.TrimSpace(id) == "" {
		return errors.New("memory id is required")
	}

	if _, err := s.db.ExecContext(ctx, fmt.Sprintf("DELETE FROM %s WHERE id = $1", memoryTableName), strings.TrimSpace(id)); err != nil {
		return fmt.Errorf("delete semantic memory: %w", err)
	}

	return nil
}

func (s *Store) DeleteByScope(ctx context.Context, scopeKey string) (int64, error) {
	if strings.TrimSpace(scopeKey) == "" {
		return 0, errors.New("memory scope key is required")
	}

	result, err := s.db.ExecContext(ctx, fmt.Sprintf("DELETE FROM %s WHERE scope_key = $1", memoryTableName), strings.TrimSpace(scopeKey))
	if err != nil {
		return 0, fmt.Errorf("delete semantic memories by scope: %w", err)
	}

	deleted, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("rows affected delete semantic memories by scope: %w", err)
	}

	return deleted, nil
}

// isSemanticDuplicate reports whether a cosine similarity score meets the dedup threshold.
func isSemanticDuplicate(score, threshold float64) bool {
	return score >= threshold
}

// dedupRow holds the minimal fields needed for semantic dedup merging.
type dedupRow struct {
	ID            string
	ContentHash   string
	Importance    float64
	SemanticScore float64
}

// findSimilarRow는 트랜잭션 내에서 의미적 유사 레코드를 조회한다.
func findSimilarRow(ctx context.Context, tx *sql.Tx, scopeKey string, vec pgvector.Vector, threshold float64) (dedupRow, bool, error) {
	var row dedupRow

	err := tx.QueryRowContext(
		ctx,
		fmt.Sprintf(`SELECT id, content_hash, importance, 1 - (embedding <=> $1) AS semantic_score
			FROM %s
			WHERE scope_key = $2
			ORDER BY semantic_score DESC
			LIMIT 1`, memoryTableName),
		vec,
		scopeKey,
	).Scan(&row.ID, &row.ContentHash, &row.Importance, &row.SemanticScore)
	if err != nil {
		if errors.Is(err, sql.ErrNoRows) {
			return row, false, nil
		}

		return row, false, fmt.Errorf("scan similar memory row: %w", err)
	}

	return row, isSemanticDuplicate(row.SemanticScore, threshold), nil
}

// FindSimilar returns the most similar existing record in the same scope.
// Returns ErrNoSimilarRecord if no record meets the threshold.
func (s *Store) FindSimilar(ctx context.Context, scopeKey string, embedding []float32, threshold float64) (*Record, error) {
	if threshold <= 0 {
		threshold = defaultSemanticDedupThreshold
	}

	tx, err := s.db.BeginTx(ctx, &sql.TxOptions{ReadOnly: true})
	if err != nil {
		return nil, fmt.Errorf("begin find similar transaction: %w", err)
	}
	defer rollbackTx(tx)

	if settingsErr := applySearchSessionSettings(ctx, tx); settingsErr != nil {
		return nil, fmt.Errorf("apply search session settings: %w", settingsErr)
	}

	row, found, err := findSimilarRow(ctx, tx, scopeKey, pgvector.NewVector(embedding), threshold)
	if err != nil {
		return nil, fmt.Errorf("find similar memory: %w", err)
	}

	if err := tx.Commit(); err != nil {
		return nil, fmt.Errorf("commit find similar transaction: %w", err)
	}

	if !found {
		return nil, ErrNoSimilarRecord
	}

	return &Record{ID: row.ID, ContentHash: row.ContentHash, Importance: row.Importance}, nil
}

// resolveUpsertInput는 nil 입력을 처리하고 타임스탬프 기본값을 적용한다.
func resolveUpsertInput(input *UpsertInput) UpsertInput {
	resolved := UpsertInput{}

	if input != nil {
		resolved = *input
	}

	if resolved.CreatedAt.IsZero() {
		resolved.CreatedAt = time.Now().UTC()
	}

	return resolved
}

// buildUpsertModel은 입력으로부터 upsert용 memoryModel을 구성한다.
func buildUpsertModel(input *UpsertInput) memoryModel {
	now := time.Now().UTC()
	hash := hashContent(input.ScopeKey, input.Title, input.Summary, input.Body)

	return memoryModel{
		ID:          uuid.NewString(),
		ScopeKey:    input.ScopeKey,
		ContentHash: hash,
		RoomID:      input.RoomID,
		UserID:      input.UserID,
		ThreadID:    input.ThreadID,
		Title:       input.Title,
		Summary:     input.Summary,
		Body:        input.Body,
		Tags:        input.Tags,
		Importance:  input.Importance,
		SourceKind:  input.SourceKind,
		EmbedModel:  input.EmbedModel,
		IndexModel:  input.IndexModel,
		Embedding:   pgvector.NewVector(input.Embedding),
		CreatedAt:   input.CreatedAt,
		UpdatedAt:   now,
	}
}

// applySemanticDedup는 동일 TX 내에서 의미적 중복 레코드를 조회하여
// content_hash와 importance를 기존 레코드에 맞게 조정한다.
func applySemanticDedup(ctx context.Context, tx *sql.Tx, model *memoryModel, input *UpsertInput) error {
	if len(input.Embedding) == 0 {
		return nil
	}

	row, found, err := findSimilarRow(ctx, tx, input.ScopeKey, model.Embedding, defaultSemanticDedupThreshold)
	if err != nil {
		return fmt.Errorf("find semantic duplicate: %w", err)
	}

	if !found {
		return nil
	}

	model.ContentHash = row.ContentHash

	if row.Importance > model.Importance {
		model.Importance = row.Importance
	}

	return nil
}

func (s *Store) Upsert(ctx context.Context, input *UpsertInput) error {
	resolved := resolveUpsertInput(input)
	model := buildUpsertModel(&resolved)

	tx, err := s.db.BeginTx(ctx, nil)
	if err != nil {
		return fmt.Errorf("begin upsert transaction: %w", err)
	}
	defer rollbackTx(tx)

	if err := applySemanticDedup(ctx, tx, &model, &resolved); err != nil {
		return fmt.Errorf("apply semantic dedup: %w", err)
	}

	if err := insertMemoryModels(ctx, tx, []memoryModel{model}); err != nil {
		return fmt.Errorf("upsert semantic memory: %w", err)
	}

	if err := tx.Commit(); err != nil {
		return fmt.Errorf("commit upsert transaction: %w", err)
	}

	return nil
}

func (s *Store) MigrateScope(ctx context.Context, fromScope, toScope string) (MigrationResult, error) {
	result, shouldMigrate, err := normalizeMigrationRequest(fromScope, toScope)
	if err != nil {
		return result, fmt.Errorf("normalize memory scope migration request: %w", err)
	}

	if !shouldMigrate {
		return result, nil
	}

	rows, err := listScopeRows(ctx, s.db, result.FromScope)
	if err != nil {
		return result, fmt.Errorf("list memory scope rows: %w", err)
	}

	if len(rows) == 0 {
		return result, nil
	}

	now := time.Now().UTC()

	result, err = executeScopeMigration(ctx, s.db, rows, result, now)
	if err != nil {
		return result, fmt.Errorf("migrate memory scope: %w", err)
	}

	return result, nil
}

func newSearchPlan(scopeKey string, embedding []float32, opts ...SearchOptions) searchPlan {
	normalizedOpts := resolveVariadicSearchOptions(opts)

	normalizedOpts = normalizedOpts.normalized()

	return searchPlan{
		scopeKey:       scopeKey,
		queryVector:    pgvector.NewVector(embedding),
		opts:           normalizedOpts,
		candidateLimit: max(normalizedOpts.Limit, normalizedOpts.Limit*normalizedOpts.CandidateMultiplier),
	}
}

func runSearchPlan(ctx context.Context, db *sql.DB, plan ...searchPlan) ([]searchRow, error) {
	resolvedPlan := resolveSearchPlan(plan)

	tx, err := db.BeginTx(ctx, &sql.TxOptions{ReadOnly: true})
	if err != nil {
		return nil, fmt.Errorf("begin search transaction: %w", err)
	}
	defer rollbackTx(tx)

	if settingsErr := applySearchSessionSettings(ctx, tx, resolvedPlan.opts); settingsErr != nil {
		return nil, fmt.Errorf("apply search session settings: %w", settingsErr)
	}

	rows, err := scanSearchRows(ctx, tx, resolvedPlan.scopeKey, resolvedPlan.queryVector, resolvedPlan.candidateLimit, &resolvedPlan.opts)
	if err != nil {
		return nil, fmt.Errorf("scan search rows: %w", err)
	}

	if err := tx.Commit(); err != nil {
		return nil, fmt.Errorf("commit search transaction: %w", err)
	}

	return rows, nil
}

func normalizeMigrationRequest(fromScope, toScope string) (MigrationResult, bool, error) {
	result := MigrationResult{
		FromScope: strings.TrimSpace(fromScope),
		ToScope:   strings.TrimSpace(toScope),
	}
	if result.FromScope == "" || result.ToScope == "" {
		return result, false, errors.New("fromScope and toScope are required")
	}

	if result.FromScope == result.ToScope {
		return result, false, nil
	}

	return result, true, nil
}

func listScopeRows(ctx context.Context, db *sql.DB, scopeKey string) ([]memoryModel, error) {
	rows, err := db.QueryContext(
		ctx,
		fmt.Sprintf(`SELECT id, scope_key, content_hash, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, embed_model, index_model, embedding, created_at, updated_at
			FROM %s
			WHERE scope_key = $1`, memoryTableName),
		scopeKey,
	)
	if err != nil {
		return nil, fmt.Errorf("list legacy semantic memories: %w", err)
	}
	defer rows.Close() //nolint:errcheck // Read-only query cleanup.

	out := make([]memoryModel, 0)

	for rows.Next() {
		row, scanErr := scanMemoryModel(rows)
		if scanErr != nil {
			return nil, fmt.Errorf("scan legacy semantic memory: %w", scanErr)
		}

		out = append(out, row)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate legacy semantic memories: %w", err)
	}

	return out, nil
}

func applySearchSessionSettings(ctx context.Context, tx sqlExecutor, opts ...SearchOptions) error {
	resolvedOpts := resolveVariadicSearchOptions(opts)

	mode := strings.TrimSpace(resolvedOpts.HNSWIterativeScan)
	if mode == "" && resolvedOpts.HNSWEFSearch <= 0 {
		return nil
	}

	if mode != "" {
		if !validHNSWIterativeScanModes[mode] {
			return fmt.Errorf("invalid hnsw.iterative_scan mode: %s", mode)
		}

		if err := execSearchSetting(ctx, tx, "SET LOCAL hnsw.iterative_scan = '"+mode+"'"); err != nil {
			return fmt.Errorf("set local hnsw.iterative_scan: %w", err)
		}
	}

	if resolvedOpts.HNSWEFSearch > 0 {
		if err := execSearchSetting(ctx, tx, fmt.Sprintf("SET LOCAL hnsw.ef_search = %d", clampHNSWEFSearch(resolvedOpts.HNSWEFSearch))); err != nil {
			return fmt.Errorf("set local hnsw.ef_search: %w", err)
		}
	}

	return nil
}

func clampHNSWEFSearch(value int) int {
	const maxEFSearch = 1000
	if value > maxEFSearch {
		return maxEFSearch
	}

	return value
}

func execSearchSetting(ctx context.Context, tx sqlExecutor, query string) error {
	if tx == nil {
		return nil
	}

	if _, err := tx.ExecContext(ctx, query); err != nil {
		return fmt.Errorf("exec search setting: %w", err)
	}

	return nil
}

func scanSearchRows(ctx context.Context, tx *sql.Tx, scopeKey string, queryVector pgvector.Vector, candidateLimit int, opts *SearchOptions) ([]searchRow, error) {
	resolvedOpts := SearchOptions{}

	if opts != nil {
		resolvedOpts = opts.normalized()
	}

	finalScoreProjection := searchFinalScoreProjection(4, &resolvedOpts)
	args := []any{queryVector, scopeKey, candidateLimit}

	args = append(args, finalScoreProjection.vars...)

	minScorePlaceholder := len(args) + 1

	args = append(args, resolvedOpts.MinScore)

	limitPlaceholder := len(args) + 1

	args = append(args, resolvedOpts.Limit)

	//nolint:gosec // Query is composed from package-controlled SQL fragments and numbered placeholders.
	query := fmt.Sprintf(`WITH candidates AS (
		SELECT id, importance, updated_at, 1 - (embedding <=> $1) AS semantic_score
		FROM %s
		WHERE scope_key = $2
		ORDER BY embedding <=> $1
		LIMIT $3
	)
	SELECT id, importance, updated_at, semantic_score, %s AS final_score
	FROM candidates
	WHERE semantic_score >= $%d
	ORDER BY final_score DESC, semantic_score DESC, updated_at DESC, id ASC
	LIMIT $%d`, memoryTableName, finalScoreProjection.sql, minScorePlaceholder, limitPlaceholder)

	rows, err := tx.QueryContext(ctx, query, args...)
	if err != nil {
		return nil, fmt.Errorf("query search rows: %w", err)
	}
	defer rows.Close() //nolint:errcheck // Read-only query cleanup.

	searchRows, collectErr := collectSearchRows(rows, resolvedOpts.Limit)
	if collectErr != nil {
		return nil, fmt.Errorf("collect search rows: %w", collectErr)
	}

	return searchRows, nil
}

func searchFinalScoreProjection(startAt int, opts *SearchOptions) searchScoreProjection {
	resolvedOpts := SearchOptions{}

	if opts != nil {
		resolvedOpts = opts.normalized()
	}

	totalWeight := resolvedOpts.SemanticWeight + resolvedOpts.ImportanceWeight + resolvedOpts.FreshnessWeight
	if totalWeight <= 0 {
		return searchScoreProjection{sql: "semantic_score"}
	}

	semanticWeightPlaceholder := fmt.Sprintf("$%d", startAt)
	importanceWeightPlaceholder := fmt.Sprintf("$%d", startAt+1)
	nowFloorPlaceholder := fmt.Sprintf("$%d", startAt+2)
	nowPlaceholder := fmt.Sprintf("$%d", startAt+3)
	halfLifePlaceholder := fmt.Sprintf("$%d", startAt+4)
	freshnessWeightPlaceholder := fmt.Sprintf("$%d", startAt+5)
	totalWeightPlaceholder := fmt.Sprintf("$%d", startAt+6)

	return searchScoreProjection{
		sql: strings.Join([]string{
			"(",
			fmt.Sprintf("(semantic_score * %s)", semanticWeightPlaceholder),
			fmt.Sprintf("+ (importance * %s)", importanceWeightPlaceholder),
			"+ (",
			"CASE",
			fmt.Sprintf("WHEN %s <= updated_at THEN 1", nowFloorPlaceholder),
			fmt.Sprintf("ELSE POWER(0.5, GREATEST(EXTRACT(EPOCH FROM (%s - updated_at)), 0) / %s)", nowPlaceholder, halfLifePlaceholder),
			"END",
			fmt.Sprintf(") * %s", freshnessWeightPlaceholder),
			fmt.Sprintf(") / %s", totalWeightPlaceholder),
		}, " "),
		vars: []any{
			resolvedOpts.SemanticWeight,
			resolvedOpts.ImportanceWeight,
			resolvedOpts.Now,
			resolvedOpts.Now,
			resolvedOpts.FreshnessHalfLife.Seconds(),
			resolvedOpts.FreshnessWeight,
			totalWeight,
		},
	}
}

func collectSearchRows(rows *sql.Rows, limit int) ([]searchRow, error) {
	out := make([]searchRow, 0, limit)

	for rows.Next() {
		var row searchRow

		var finalScore sql.NullFloat64

		if scanErr := rows.Scan(&row.ID, &row.Importance, &row.UpdatedAt, &row.SemanticScore, &finalScore); scanErr != nil {
			return nil, fmt.Errorf("scan search row: %w", scanErr)
		}

		if finalScore.Valid {
			score := finalScore.Float64

			row.FinalScore = &score
		}

		out = append(out, row)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate search rows: %w", err)
	}

	return out, nil
}

func buildSearchResults(rows []searchRow, opts ...SearchOptions) []SearchResult {
	resolvedOpts := resolveVariadicSearchOptions(opts)
	useProjectedFinalScore := searchRowsUseProjectedFinalScore(rows)

	results := make([]SearchResult, 0, len(rows))
	for i := range rows {
		result, ok := buildSearchResult(&rows[i], resolvedOpts)
		if !ok {
			continue
		}

		results = append(results, result)
	}

	if !useProjectedFinalScore {
		sort.SliceStable(results, func(i, j int) bool {
			return results[i].Score > results[j].Score
		})
	}

	if len(results) > resolvedOpts.Limit {
		results = results[:resolvedOpts.Limit]
	}

	return results
}

func searchRowsUseProjectedFinalScore(rows []searchRow) bool {
	if len(rows) == 0 {
		return false
	}

	for i := range rows {
		if rows[i].FinalScore == nil {
			return false
		}
	}

	return true
}

func searchResultIDs(results []SearchResult) []string {
	if len(results) == 0 {
		return nil
	}

	ids := make([]string, 0, len(results))
	for i := range results {
		if strings.TrimSpace(results[i].ID) == "" {
			continue
		}

		ids = append(ids, results[i].ID)
	}

	return ids
}

func hydrateSearchResults(results []SearchResult, records []Record) []SearchResult {
	if len(results) == 0 {
		return nil
	}

	recordsByID := make(map[string]Record, len(records))
	for i := range records {
		recordsByID[records[i].ID] = records[i]
	}

	hydrated := make([]SearchResult, 0, len(results))
	for i := range results {
		record, ok := recordsByID[results[i].ID]
		if !ok {
			continue
		}

		hydrated = append(hydrated, SearchResult{
			Record: record,
			Score:  results[i].Score,
		})
	}

	return hydrated
}

func buildSearchResult(row *searchRow, opts ...SearchOptions) (SearchResult, bool) {
	if row == nil {
		return SearchResult{}, false
	}

	resolvedOpts := resolveVariadicSearchOptions(opts)

	if row.FinalScore != nil {
		return SearchResult{
			Record: row.toRecord(),
			Score:  *row.FinalScore,
		}, true
	}

	score, ok := scoreSearchRow(row, resolvedOpts)
	if !ok {
		return SearchResult{}, false
	}

	return SearchResult{
		Record: row.toRecord(),
		Score:  score,
	}, true
}

func normalizeRecordIDs(ids []string) []string {
	seen := make(map[string]struct{}, len(ids))

	normalized := make([]string, 0, len(ids))
	for _, id := range ids {
		trimmed := strings.TrimSpace(id)
		if trimmed == "" {
			continue
		}

		if _, ok := seen[trimmed]; ok {
			continue
		}

		seen[trimmed] = struct{}{}
		normalized = append(normalized, trimmed)
	}

	return normalized
}

func scoreSearchRow(row *searchRow, opts ...SearchOptions) (float64, bool) {
	if row == nil {
		return 0, false
	}

	resolvedOpts := resolveVariadicSearchOptions(opts)
	if row.SemanticScore < resolvedOpts.MinScore {
		return 0, false
	}

	freshness := freshnessScore(row.UpdatedAt, resolvedOpts.Now, resolvedOpts.FreshnessHalfLife)

	return blendSearchScore(
		row.SemanticScore,
		row.Importance,
		freshness,
		resolvedOpts.SemanticWeight,
		resolvedOpts.ImportanceWeight,
		resolvedOpts.FreshnessWeight,
	), true
}

func executeScopeMigration(ctx context.Context, db *sql.DB, rows []memoryModel, result MigrationResult, now time.Time) (MigrationResult, error) {
	tx, err := db.BeginTx(ctx, nil)
	if err != nil {
		return result, fmt.Errorf("begin scope migration transaction: %w", err)
	}
	defer rollbackTx(tx)

	processed, migrateErr := migrateScopeRows(ctx, tx, rows, result.ToScope, now)
	if migrateErr != nil {
		return result, fmt.Errorf("migrate scope rows: %w", migrateErr)
	}

	result.Processed = processed

	deleted, deleteErr := deleteScopeRows(ctx, tx, result.FromScope)
	if deleteErr != nil {
		return result, fmt.Errorf("delete source scope rows: %w", deleteErr)
	}

	result.Deleted = deleted

	if err := tx.Commit(); err != nil {
		return result, fmt.Errorf("commit scope migration transaction: %w", err)
	}

	return result, nil
}

func migrateScopeRows(ctx context.Context, tx *sql.Tx, rows []memoryModel, toScope string, now time.Time) (int, error) {
	const batchSize = 50

	migrated := make([]memoryModel, 0, len(rows))
	for i := range rows {
		migrated = append(migrated, migratedMemoryModel(&rows[i], toScope, now))
	}

	for start := 0; start < len(migrated); start += batchSize {
		end := min(start+batchSize, len(migrated))
		batch := migrated[start:end]

		if err := insertMemoryModels(ctx, tx, batch); err != nil {
			return start, fmt.Errorf("batch upsert migrated semantic memories: %w", err)
		}
	}

	return len(migrated), nil
}

func migratedMemoryModel(row *memoryModel, toScope string, now time.Time) memoryModel {
	if row == nil {
		return memoryModel{}
	}

	resolvedRow := *row

	resolvedRow.ID = uuid.NewString()
	resolvedRow.ScopeKey = toScope
	resolvedRow.ContentHash = hashContent(toScope, resolvedRow.Title, resolvedRow.Summary, resolvedRow.Body)
	resolvedRow.UpdatedAt = now

	return resolvedRow
}

func deleteScopeRows(ctx context.Context, tx *sql.Tx, scopeKey string) (int64, error) {
	result, err := tx.ExecContext(ctx, fmt.Sprintf("DELETE FROM %s WHERE scope_key = $1", memoryTableName), scopeKey)
	if err != nil {
		return 0, fmt.Errorf("delete legacy semantic memories: %w", err)
	}

	rowsAffected, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("rows affected delete legacy semantic memories: %w", err)
	}

	return rowsAffected, nil
}

func LongTermScope(roomID, userID string) string {
	if trimmedUser := strings.TrimSpace(userID); trimmedUser != "" {
		return "user::" + trimmedUser
	}

	return "room::" + strings.TrimSpace(roomID)
}

func LegacyLongTermScope(roomID, userID string) string {
	return strings.TrimSpace(roomID) + "::" + strings.TrimSpace(userID)
}

func upsertAssignmentColumns() []string {
	return []string{
		"room_id",
		"user_id",
		"thread_id",
		"title",
		"summary",
		"body",
		"tags",
		"importance",
		"source_kind",
		"embed_model",
		"index_model",
		"embedding",
		"updated_at",
	}
}

func upsertAssignmentClause() string {
	assignments := make([]string, 0, len(upsertAssignmentColumns()))
	for _, column := range upsertAssignmentColumns() {
		assignments = append(assignments, fmt.Sprintf("%s = EXCLUDED.%s", column, column))
	}

	return strings.Join(assignments, ", ")
}

func (m *memoryModel) toRecord() Record {
	if m == nil {
		return Record{}
	}

	return newRecord(
		m.ID,
		m.ScopeKey,
		m.ContentHash,
		m.RoomID,
		m.UserID,
		m.ThreadID,
		m.Title,
		m.Summary,
		m.Body,
		m.Tags,
		m.Importance,
		m.SourceKind,
		m.EmbedModel,
		m.IndexModel,
		m.CreatedAt,
		m.UpdatedAt,
	)
}

func (r *searchRow) toRecord() Record {
	if r == nil {
		return Record{}
	}

	return newRecord(
		r.ID,
		r.ScopeKey,
		"",
		r.RoomID,
		r.UserID,
		r.ThreadID,
		r.Title,
		r.Summary,
		r.Body,
		r.Tags,
		r.Importance,
		r.SourceKind,
		r.EmbedModel,
		r.IndexModel,
		r.CreatedAt,
		r.UpdatedAt,
	)
}

func newRecord(
	id, scopeKey, contentHash, roomID, userID, threadID, title, summary, body string,
	tags []string,
	importance float64,
	sourceKind, embedModel, indexModel string,
	createdAt, updatedAt time.Time,
) Record {
	return Record{
		ID:          id,
		ScopeKey:    scopeKey,
		ContentHash: contentHash,
		RoomID:      roomID,
		UserID:      userID,
		ThreadID:    threadID,
		Title:       title,
		Summary:     summary,
		Body:        body,
		Tags:        tags,
		Importance:  importance,
		SourceKind:  sourceKind,
		EmbedModel:  embedModel,
		IndexModel:  indexModel,
		CreatedAt:   createdAt,
		UpdatedAt:   updatedAt,
	}
}

func hashContent(scopeKey, title, summary, body string) string {
	sum := sha256.Sum256([]byte(strings.Join([]string{
		strings.TrimSpace(scopeKey),
		normalizeIdentityField(title),
		normalizeIdentityField(summary),
		normalizeIdentityField(body),
	}, "\n")))

	return hex.EncodeToString(sum[:])
}

func normalizeIdentityField(value string) string {
	return strings.ToLower(strings.TrimSpace(value))
}

func (o *SearchOptions) normalized() SearchOptions {
	if o == nil {
		defaultOptions := SearchOptions{}
		return defaultOptions.normalized()
	}

	normalized := *o

	if normalized.Limit < 1 {
		normalized.Limit = 1
	}

	if normalized.FreshnessHalfLife <= 0 {
		normalized.FreshnessHalfLife = 30 * 24 * time.Hour
	}

	if normalized.CandidateMultiplier < 1 {
		normalized.CandidateMultiplier = defaultSearchCandidateMultiplier
	}

	if normalized.HNSWEFSearch < 1 {
		normalized.HNSWEFSearch = 100
	}

	if normalized.Now.IsZero() {
		normalized.Now = time.Now().UTC()
	}

	if normalized.SemanticWeight <= 0 && normalized.ImportanceWeight <= 0 && normalized.FreshnessWeight <= 0 {
		normalized.SemanticWeight = 1
	}

	return normalized
}

func resolveVariadicSearchOptions(opts []SearchOptions) SearchOptions {
	if len(opts) == 0 {
		return SearchOptions{}
	}

	return opts[0]
}

func resolveSearchPlan(plan []searchPlan) searchPlan {
	if len(plan) == 0 {
		return searchPlan{}
	}

	return plan[0]
}

func freshnessScore(updatedAt, now time.Time, halfLife time.Duration) float64 {
	if updatedAt.IsZero() {
		return 0
	}

	if halfLife <= 0 {
		return 0
	}

	if now.IsZero() {
		now = time.Now().UTC()
	}

	if updatedAt.After(now) {
		return 1
	}

	age := now.Sub(updatedAt)

	return math.Pow(0.5, float64(age)/float64(halfLife))
}

func blendSearchScore(semanticScore, importance, freshness, semanticWeight, importanceWeight, freshnessWeight float64) float64 {
	totalWeight := semanticWeight + importanceWeight + freshnessWeight
	if totalWeight <= 0 {
		return semanticScore
	}

	return ((semanticScore * semanticWeight) + (importance * importanceWeight) + (freshness * freshnessWeight)) / totalWeight
}

func scanMemoryModel(scanner rowScanner) (memoryModel, error) {
	var row memoryModel

	var rawTags []byte

	err := scanner.Scan(
		&row.ID,
		&row.ScopeKey,
		&row.ContentHash,
		&row.RoomID,
		&row.UserID,
		&row.ThreadID,
		&row.Title,
		&row.Summary,
		&row.Body,
		&rawTags,
		&row.Importance,
		&row.SourceKind,
		&row.EmbedModel,
		&row.IndexModel,
		&row.Embedding,
		&row.CreatedAt,
		&row.UpdatedAt,
	)
	if err != nil {
		return row, fmt.Errorf("scan memory model row: %w", err)
	}

	tags, err := decodeTags(rawTags)
	if err != nil {
		return row, fmt.Errorf("decode memory model tags: %w", err)
	}

	row.Tags = tags

	return row, nil
}

func scanRecord(scanner rowScanner) (Record, error) {
	var record Record

	var rawTags []byte

	err := scanner.Scan(
		&record.ID,
		&record.ScopeKey,
		&record.ContentHash,
		&record.RoomID,
		&record.UserID,
		&record.ThreadID,
		&record.Title,
		&record.Summary,
		&record.Body,
		&rawTags,
		&record.Importance,
		&record.SourceKind,
		&record.EmbedModel,
		&record.IndexModel,
		&record.CreatedAt,
		&record.UpdatedAt,
	)
	if err != nil {
		return record, fmt.Errorf("scan record row: %w", err)
	}

	tags, err := decodeTags(rawTags)
	if err != nil {
		return record, fmt.Errorf("decode record tags: %w", err)
	}

	record.Tags = tags

	return record, nil
}

func decodeTags(raw []byte) ([]string, error) {
	if len(raw) == 0 || string(raw) == "null" {
		return nil, nil
	}

	var tags []string
	if err := json.Unmarshal(raw, &tags); err != nil {
		return nil, fmt.Errorf("decode tags json: %w", err)
	}

	return tags, nil
}

func encodeTags(tags []string) (string, error) {
	if tags == nil {
		return "null", nil
	}

	data, err := json.Marshal(tags)
	if err != nil {
		return "", fmt.Errorf("encode tags json: %w", err)
	}

	return string(data), nil
}

func numberedPlaceholders(startAt, count int) []string {
	placeholders := make([]string, 0, count)

	for i := range count {
		placeholders = append(placeholders, fmt.Sprintf("$%d", startAt+i))
	}

	return placeholders
}

func memoryInsertColumns() []string {
	return []string{
		"id",
		"scope_key",
		"content_hash",
		"room_id",
		"user_id",
		"thread_id",
		"title",
		"summary",
		"body",
		"tags",
		"importance",
		"source_kind",
		"embed_model",
		"index_model",
		"embedding",
		"created_at",
		"updated_at",
	}
}

func memoryInsertValues(row *memoryModel) ([]any, error) {
	tags, err := encodeTags(row.Tags)
	if err != nil {
		return nil, fmt.Errorf("encode tags for insert: %w", err)
	}

	return []any{
		row.ID,
		row.ScopeKey,
		row.ContentHash,
		row.RoomID,
		row.UserID,
		row.ThreadID,
		row.Title,
		row.Summary,
		row.Body,
		tags,
		row.Importance,
		row.SourceKind,
		row.EmbedModel,
		row.IndexModel,
		row.Embedding,
		row.CreatedAt,
		row.UpdatedAt,
	}, nil
}

func insertMemoryModels(ctx context.Context, tx *sql.Tx, rows []memoryModel) error {
	if len(rows) == 0 {
		return nil
	}

	columns := memoryInsertColumns()
	args := make([]any, 0, len(rows)*len(columns))
	valueGroups := make([]string, 0, len(rows))
	placeholder := 1

	for i := range rows {
		values, err := memoryInsertValues(&rows[i])
		if err != nil {
			return fmt.Errorf("build insert values: %w", err)
		}

		group := make([]string, 0, len(values))
		for index, value := range values {
			column := columns[index]
			placeholderSQL := fmt.Sprintf("$%d", placeholder)

			if column == "tags" {
				placeholderSQL += "::jsonb"
			}

			group = append(group, placeholderSQL)
			args = append(args, value)
			placeholder++
		}

		valueGroups = append(valueGroups, "("+strings.Join(group, ", ")+")")
	}

	//nolint:gosec // Query is composed from package-owned column lists and generated placeholders only.
	query := fmt.Sprintf(
		"INSERT INTO %s (%s) VALUES %s ON CONFLICT (scope_key, content_hash) DO UPDATE SET %s",
		memoryTableName,
		strings.Join(columns, ", "),
		strings.Join(valueGroups, ", "),
		upsertAssignmentClause(),
	)

	if _, err := tx.ExecContext(ctx, query, args...); err != nil {
		return fmt.Errorf("exec insert memory models: %w", err)
	}

	return nil
}

func rollbackTx(tx *sql.Tx) {
	if tx == nil {
		return
	}

	_ = tx.Rollback() //nolint:errcheck // Rollback after commit returns ErrTxDone; safe to ignore in deferred cleanup.
}
