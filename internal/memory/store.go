package memory

import (
	"context"
	"crypto/sha256"
	"database/sql"
	"encoding/hex"
	"errors"
	"fmt"
	"log/slog"
	"math"
	"sort"
	"strings"
	"time"

	"github.com/google/uuid"
	"github.com/pgvector/pgvector-go"
	"gorm.io/driver/postgres"
	"gorm.io/gorm"
	"gorm.io/gorm/clause"
	gormlogger "gorm.io/gorm/logger"
)

const (
	annEmbeddingDim               = 1536
	defaultSemanticDedupThreshold = 0.95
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
	ID          string          `gorm:"primaryKey;size:36"`
	ScopeKey    string          `gorm:"size:255;index;uniqueIndex:uq_scope_hash,priority:1"`
	ContentHash string          `gorm:"size:64;uniqueIndex:uq_scope_hash,priority:2"`
	RoomID      string          `gorm:"size:128;index"`
	UserID      string          `gorm:"size:128;index"`
	ThreadID    string          `gorm:"size:128"`
	Title       string          `gorm:"type:text"`
	Summary     string          `gorm:"type:text"`
	Body        string          `gorm:"type:text"`
	Tags        []string        `gorm:"serializer:json;type:jsonb"`
	Importance  float64         `gorm:"not null;default:0"`
	SourceKind  string          `gorm:"size:64"`
	EmbedModel  string          `gorm:"size:128"`
	IndexModel  string          `gorm:"size:128"`
	Embedding   pgvector.Vector `gorm:"type:vector(1536);not null"`
	CreatedAt   time.Time       `gorm:"index"`
	UpdatedAt   time.Time
}

func (*memoryModel) TableName() string { return "memory_models" }

type searchRow struct {
	ID            string    `gorm:"column:id"`
	ScopeKey      string    `gorm:"column:scope_key"`
	RoomID        string    `gorm:"column:room_id"`
	UserID        string    `gorm:"column:user_id"`
	ThreadID      string    `gorm:"column:thread_id"`
	Title         string    `gorm:"column:title"`
	Summary       string    `gorm:"column:summary"`
	Body          string    `gorm:"column:body"`
	Tags          []string  `gorm:"column:tags;serializer:json"`
	Importance    float64   `gorm:"column:importance"`
	SourceKind    string    `gorm:"column:source_kind"`
	EmbedModel    string    `gorm:"column:embed_model"`
	IndexModel    string    `gorm:"column:index_model"`
	CreatedAt     time.Time `gorm:"column:created_at"`
	UpdatedAt     time.Time `gorm:"column:updated_at"`
	SemanticScore float64   `gorm:"column:semantic_score"`
	FinalScore    *float64  `gorm:"column:final_score"`
}

type StoreOptions struct {
	BootstrapEnabled bool
	MaxOpenConns     int
	MaxIdleConns     int
	ConnMaxLifetime  time.Duration
	ConnMaxIdleTime  time.Duration
}

type Store struct {
	db     *gorm.DB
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

const defaultSearchCandidateMultiplier = 8

func NewStore(_ context.Context, databaseURL string, embeddingDim int, opts StoreOptions, logger *slog.Logger) (*Store, error) {
	if strings.TrimSpace(databaseURL) == "" {
		return nil, errors.New("database url is required")
	}

	if embeddingDim != annEmbeddingDim {
		return nil, fmt.Errorf("db-native vector search currently requires MEMORY_EMBED_DIM=%d, got %d", annEmbeddingDim, embeddingDim)
	}

	db, err := gorm.Open(postgres.Open(databaseURL), &gorm.Config{
		Logger: gormlogger.Default.LogMode(gormlogger.Silent),
	})
	if err != nil {
		return nil, fmt.Errorf("connect postgres with gorm: %w", err)
	}

	if err := configureSQLDB(db, opts); err != nil {
		return nil, fmt.Errorf("configure memory store sql db: %w", err)
	}

	store := &Store{db: db, logger: logger}

	if opts.BootstrapEnabled {
		if err := store.bootstrap(); err != nil {
			return nil, fmt.Errorf("bootstrap memory store: %w", err)
		}
	}

	return store, nil
}

func configureSQLDB(db *gorm.DB, opts StoreOptions) error {
	if db == nil {
		return nil
	}

	sqlDB, err := db.DB()
	if err != nil {
		return fmt.Errorf("gorm db handle: %w", err)
	}

	if opts.MaxOpenConns > 0 {
		sqlDB.SetMaxOpenConns(opts.MaxOpenConns)
	}

	if opts.MaxIdleConns >= 0 {
		sqlDB.SetMaxIdleConns(opts.MaxIdleConns)
	}

	if opts.ConnMaxLifetime > 0 {
		sqlDB.SetConnMaxLifetime(opts.ConnMaxLifetime)
	}

	if opts.ConnMaxIdleTime > 0 {
		sqlDB.SetConnMaxIdleTime(opts.ConnMaxIdleTime)
	}

	return nil
}

func (s *Store) bootstrap() error {
	if s.logger != nil {
		s.logger.Warn("memory_store_bootstrap_enabled",
			slog.String("warning", "AutoMigrate runs on every startup; disable MEMORY_BOOTSTRAP in production and use explicit migrations"),
		)
	}

	if err := s.db.Exec("CREATE EXTENSION IF NOT EXISTS vector").Error; err != nil {
		return fmt.Errorf("enable pgvector extension: %w", err)
	}

	if err := s.db.AutoMigrate(&memoryModel{}); err != nil {
		return fmt.Errorf("auto migrate semantic memories: %w", err)
	}

	// HNSW 인덱스 파라미터 변경 시 DROP INDEX + 재생성 필요.
	if err := s.db.Exec("CREATE INDEX IF NOT EXISTS semantic_memories_embedding_hnsw_idx ON memory_models USING hnsw (embedding vector_cosine_ops) WITH (m = 16, ef_construction = 128)").Error; err != nil {
		return fmt.Errorf("create pgvector hnsw index: %w", err)
	}

	return nil
}

func (s *Store) Close() {
	if s == nil || s.db == nil {
		return
	}

	sqlDB, err := s.db.DB()
	if err == nil {
		_ = sqlDB.Close() //nolint:errcheck // Close errors during shutdown are not actionable for the in-memory store wrapper.
	}
}

func (s *Store) Ping(ctx context.Context) error {
	if s == nil || s.db == nil {
		return errors.New("memory store unavailable")
	}

	sqlDB, err := s.db.DB()
	if err != nil {
		return fmt.Errorf("gorm db handle: %w", err)
	}

	if err := sqlDB.PingContext(ctx); err != nil {
		return fmt.Errorf("ping memory sql db: %w", err)
	}

	return nil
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
		return nil, fmt.Errorf("gorm vector search semantic memories: %w", err)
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

	var rows []memoryModel
	if err := s.db.WithContext(ctx).Where("id IN ?", normalizedIDs).Find(&rows).Error; err != nil {
		return nil, fmt.Errorf("gorm load semantic memories by id: %w", err)
	}

	recordsByID := make(map[string]Record, len(rows))
	for i := range rows {
		recordsByID[rows[i].ID] = rows[i].toRecord()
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

	query := s.db.WithContext(ctx).
		Where("scope_key = ?", strings.TrimSpace(scopeKey)).
		Order("updated_at DESC, id ASC").
		Limit(o.Limit)

	if !o.Cursor.IsZero() {
		query = query.Where(
			"(updated_at < ? OR (updated_at = ? AND id > ?))",
			o.Cursor.UpdatedAt, o.Cursor.UpdatedAt, o.Cursor.ID,
		)
	}

	var rows []memoryModel
	if err := query.Find(&rows).Error; err != nil {
		return ListResult{}, fmt.Errorf("gorm list semantic memories: %w", err)
	}

	records := make([]Record, 0, len(rows))
	for i := range rows {
		records = append(records, rows[i].toRecord())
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

	if err := s.db.WithContext(ctx).Where("id = ?", strings.TrimSpace(id)).Delete(&memoryModel{}).Error; err != nil {
		return fmt.Errorf("gorm delete semantic memory: %w", err)
	}

	return nil
}

// isSemanticDuplicate reports whether a cosine similarity score meets the dedup threshold.
func isSemanticDuplicate(score, threshold float64) bool {
	return score >= threshold
}

// dedupRow holds the minimal fields needed for semantic dedup merging.
type dedupRow struct {
	ID            string  `gorm:"column:id"`
	ContentHash   string  `gorm:"column:content_hash"`
	Importance    float64 `gorm:"column:importance"`
	SemanticScore float64 `gorm:"column:semantic_score"`
}

// findSimilarRow는 트랜잭션 내에서 의미적 유사 레코드를 조회한다.
func findSimilarRow(tx *gorm.DB, scopeKey string, vec pgvector.Vector, threshold float64) (dedupRow, bool) {
	var row dedupRow

	err := tx.Model(&memoryModel{}).
		Where("scope_key = ?", scopeKey).
		Select("id, content_hash, importance, 1 - (embedding <=> ?) AS semantic_score", vec).
		Order("semantic_score DESC").
		Limit(1).
		Scan(&row).Error
	if err != nil || row.ID == "" {
		return row, false
	}

	return row, isSemanticDuplicate(row.SemanticScore, threshold)
}

// FindSimilar returns the most similar existing record in the same scope.
// Returns ErrNoSimilarRecord if no record meets the threshold.
func (s *Store) FindSimilar(ctx context.Context, scopeKey string, embedding []float32, threshold float64) (*Record, error) {
	if threshold <= 0 {
		threshold = defaultSemanticDedupThreshold
	}

	var row dedupRow

	var found bool

	err := s.db.WithContext(ctx).Transaction(func(tx *gorm.DB) error {
		if err := applySearchSessionSettings(tx); err != nil {
			return fmt.Errorf("apply search session settings: %w", err)
		}

		row, found = findSimilarRow(tx, scopeKey, pgvector.NewVector(embedding), threshold)

		return nil
	}, &sql.TxOptions{ReadOnly: true})
	if err != nil {
		return nil, fmt.Errorf("gorm find similar memory: %w", err)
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
func applySemanticDedup(tx *gorm.DB, model *memoryModel, input *UpsertInput) {
	if len(input.Embedding) == 0 {
		return
	}

	// 동일 scope에 cosine >= 0.95인 기존 레코드가 있으면 content_hash를 재사용하여 UPDATE로 동작.
	row, found := findSimilarRow(tx, input.ScopeKey, model.Embedding, defaultSemanticDedupThreshold)
	if !found {
		return
	}

	model.ContentHash = row.ContentHash

	if row.Importance > model.Importance {
		model.Importance = row.Importance
	}
}

func (s *Store) Upsert(ctx context.Context, input *UpsertInput) error {
	resolved := resolveUpsertInput(input)
	model := buildUpsertModel(&resolved)

	err := s.db.WithContext(ctx).Transaction(func(tx *gorm.DB) error {
		applySemanticDedup(tx, &model, &resolved)

		if err := tx.Clauses(clause.OnConflict{
			Columns:   []clause.Column{{Name: "scope_key"}, {Name: "content_hash"}},
			DoUpdates: upsertAssignmentColumns(),
		}).Create(&model).Error; err != nil {
			return fmt.Errorf("gorm upsert semantic memory: %w", err)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("upsert semantic memory transaction: %w", err)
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
		return result, fmt.Errorf("gorm migrate memory scope: %w", err)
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

func runSearchPlan(ctx context.Context, db *gorm.DB, plan ...searchPlan) ([]searchRow, error) {
	resolvedPlan := resolveSearchPlan(plan)

	var rows []searchRow

	err := db.WithContext(ctx).Transaction(func(tx *gorm.DB) error {
		if err := applySearchSessionSettings(tx, resolvedPlan.opts); err != nil {
			return fmt.Errorf("apply search session settings: %w", err)
		}

		return scanSearchRows(tx, resolvedPlan.scopeKey, resolvedPlan.queryVector, resolvedPlan.candidateLimit, &resolvedPlan.opts, &rows)
	}, &sql.TxOptions{ReadOnly: true})
	if err != nil {
		return rows, fmt.Errorf("run search plan transaction: %w", err)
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

func listScopeRows(ctx context.Context, db *gorm.DB, scopeKey string) ([]memoryModel, error) {
	var rows []memoryModel
	if err := db.WithContext(ctx).Where("scope_key = ?", scopeKey).Find(&rows).Error; err != nil {
		return nil, fmt.Errorf("gorm list legacy semantic memories: %w", err)
	}

	return rows, nil
}

func applySearchSessionSettings(tx *gorm.DB, opts ...SearchOptions) error {
	resolvedOpts := resolveVariadicSearchOptions(opts)

	if resolvedOpts.HNSWEFSearch > 0 {
		if err := tx.Exec(fmt.Sprintf("SET LOCAL hnsw.ef_search = %d", clampHNSWEFSearch(resolvedOpts.HNSWEFSearch))).Error; err != nil {
			return fmt.Errorf("set local hnsw.ef_search: %w", err)
		}
	}

	if mode := strings.TrimSpace(resolvedOpts.HNSWIterativeScan); mode != "" {
		if !validHNSWIterativeScanModes[mode] {
			return fmt.Errorf("invalid hnsw.iterative_scan mode: %s", mode)
		}

		if err := tx.Exec(fmt.Sprintf("SET LOCAL hnsw.iterative_scan = %s", mode)).Error; err != nil {
			return fmt.Errorf("set local hnsw.iterative_scan: %w", err)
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

func scanSearchRows(tx *gorm.DB, scopeKey string, queryVector pgvector.Vector, candidateLimit int, opts *SearchOptions, rows *[]searchRow) error {
	resolvedOpts := SearchOptions{}

	if opts != nil {
		resolvedOpts = opts.normalized()
	}

	candidateRows := tx.
		Model(&memoryModel{}).
		Where("scope_key = ?", scopeKey).
		Select(strings.Join([]string{
			"id",
			"importance",
			"updated_at",
			"1 - (embedding <=> ?) AS semantic_score",
		}, ", "), queryVector).
		Clauses(clause.OrderBy{
			Expression: clause.Expr{
				SQL:  "embedding <=> ?",
				Vars: []any{queryVector},
			},
		}).
		Limit(candidateLimit)

	finalScoreProjection := searchFinalScoreProjection(&resolvedOpts)

	return tx.
		Table("(?) AS candidates", candidateRows).
		Select(strings.Join([]string{
			"id",
			"importance",
			"updated_at",
			"semantic_score",
			finalScoreProjection.sql + " AS final_score",
		}, ", "), finalScoreProjection.vars...).
		Where("semantic_score >= ?", resolvedOpts.MinScore).
		Order(clause.Expr{SQL: "final_score DESC, semantic_score DESC, updated_at DESC, id ASC"}).
		Limit(resolvedOpts.Limit).
		Scan(rows).Error
}

func searchFinalScoreProjection(opts *SearchOptions) searchScoreProjection {
	resolvedOpts := SearchOptions{}

	if opts != nil {
		resolvedOpts = opts.normalized()
	}

	totalWeight := resolvedOpts.SemanticWeight + resolvedOpts.ImportanceWeight + resolvedOpts.FreshnessWeight
	if totalWeight <= 0 {
		return searchScoreProjection{sql: "semantic_score"}
	}

	return searchScoreProjection{
		sql: strings.Join([]string{
			"(",
			"(semantic_score * ?)",
			"+ (importance * ?)",
			"+ (",
			"CASE",
			"WHEN ? <= updated_at THEN 1",
			"ELSE POWER(0.5, GREATEST(EXTRACT(EPOCH FROM (? - updated_at)), 0) / ?)",
			"END",
			") * ?",
			") / ?",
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

func executeScopeMigration(ctx context.Context, db *gorm.DB, rows []memoryModel, result MigrationResult, now time.Time) (MigrationResult, error) {
	err := db.WithContext(ctx).Transaction(func(tx *gorm.DB) error {
		processed, migrateErr := migrateScopeRows(tx, rows, result.ToScope, now)
		if migrateErr != nil {
			return fmt.Errorf("migrate scope rows: %w", migrateErr)
		}

		result.Processed = processed

		deleted, deleteErr := deleteScopeRows(tx, result.FromScope)
		if deleteErr != nil {
			return fmt.Errorf("delete source scope rows: %w", deleteErr)
		}

		result.Deleted = deleted

		return nil
	})
	if err != nil {
		return result, fmt.Errorf("execute scope migration transaction: %w", err)
	}

	return result, nil
}

func migrateScopeRows(tx *gorm.DB, rows []memoryModel, toScope string, now time.Time) (int, error) {
	const batchSize = 50

	migrated := make([]memoryModel, 0, len(rows))
	for i := range rows {
		migrated = append(migrated, migratedMemoryModel(&rows[i], toScope, now))
	}

	for start := 0; start < len(migrated); start += batchSize {
		end := min(start+batchSize, len(migrated))
		batch := migrated[start:end]

		if err := tx.Clauses(clause.OnConflict{
			Columns: []clause.Column{
				{Name: "scope_key"},
				{Name: "content_hash"},
			},
			DoUpdates: upsertAssignmentColumns(),
		}).Create(&batch).Error; err != nil {
			return start, fmt.Errorf("gorm batch upsert migrated semantic memories: %w", err)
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

func deleteScopeRows(tx *gorm.DB, scopeKey string) (int64, error) {
	deleteResult := tx.Where("scope_key = ?", scopeKey).Delete(&memoryModel{})
	if deleteResult.Error != nil {
		return 0, fmt.Errorf("gorm delete legacy semantic memories: %w", deleteResult.Error)
	}

	return deleteResult.RowsAffected, nil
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

func upsertAssignmentColumns() clause.Set {
	return clause.AssignmentColumns([]string{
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
	})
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
