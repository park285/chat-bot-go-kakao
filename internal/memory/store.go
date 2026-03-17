package memory

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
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

const annEmbeddingDim = 1536

type Hit struct {
	ID    string
	Score float64
}

type Record struct {
	ID         string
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
	CreatedAt  time.Time
	UpdatedAt  time.Time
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
	db *gorm.DB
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

func NewStore(_ context.Context, databaseURL string, embeddingDim int, opts StoreOptions, _ any) (*Store, error) {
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

	store := &Store{db: db}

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
	if err := s.db.Exec("CREATE EXTENSION IF NOT EXISTS vector").Error; err != nil {
		return fmt.Errorf("enable pgvector extension: %w", err)
	}

	if err := s.db.AutoMigrate(&memoryModel{}); err != nil {
		return fmt.Errorf("auto migrate semantic memories: %w", err)
	}

	if err := s.db.Exec("CREATE INDEX IF NOT EXISTS semantic_memories_embedding_hnsw_idx ON memory_models USING hnsw (embedding vector_cosine_ops)").Error; err != nil {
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

func (s *Store) Search(ctx context.Context, scopeKey string, embedding []float32, opts any) ([]SearchResult, error) {
	searchOpts, err := resolveSearchOptions(opts)
	if err != nil {
		return nil, fmt.Errorf("resolve search options: %w", err)
	}

	plan := newSearchPlan(scopeKey, embedding, searchOpts)

	rows, err := runSearchPlan(ctx, s.db, plan)
	if err != nil {
		return nil, fmt.Errorf("gorm vector search semantic memories: %w", err)
	}

	results := buildSearchResults(rows, plan.opts)
	if len(results) == 0 {
		return nil, nil
	}

	records, err := s.LoadRecords(ctx, searchResultIDs(results))
	if err != nil {
		return nil, fmt.Errorf("load searched memory records: %w", err)
	}

	return hydrateSearchResults(results, records), nil
}

func (s *Store) SearchCandidates(ctx context.Context, scopeKey string, embedding []float32, opts any) ([]Hit, error) {
	searchOpts, err := resolveSearchOptions(opts)
	if err != nil {
		return nil, fmt.Errorf("resolve search options: %w", err)
	}

	plan := newSearchPlan(scopeKey, embedding, searchOpts)

	rows, err := runSearchPlan(ctx, s.db, plan)
	if err != nil {
		return nil, fmt.Errorf("gorm vector search semantic memories: %w", err)
	}

	results := buildSearchResults(rows, plan.opts)
	if len(results) == 0 {
		return nil, nil
	}

	hits := make([]Hit, 0, len(results))
	for i := range results {
		hits = append(hits, Hit{ID: results[i].ID, Score: results[i].Score})
	}

	return hits, nil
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

func (s *Store) ListByScope(ctx context.Context, scopeKey string, limit int) ([]Record, error) {
	if limit <= 0 {
		limit = 50
	}

	if limit > 500 {
		limit = 500
	}

	var rows []memoryModel
	if err := s.db.WithContext(ctx).
		Where("scope_key = ?", strings.TrimSpace(scopeKey)).
		Order("updated_at DESC").
		Limit(limit).
		Find(&rows).Error; err != nil {
		return nil, fmt.Errorf("gorm list semantic memories: %w", err)
	}

	records := make([]Record, 0, len(rows))
	for i := range rows {
		records = append(records, rows[i].toRecord())
	}

	return records, nil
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

func (s *Store) Upsert(ctx context.Context, input any) error {
	resolvedInput, err := resolveUpsertInput(input)
	if err != nil {
		return fmt.Errorf("resolve upsert input: %w", err)
	}

	now := time.Now().UTC()

	if resolvedInput.CreatedAt.IsZero() {
		resolvedInput.CreatedAt = now
	}

	hash := hashContent(resolvedInput.ScopeKey, resolvedInput.Title, resolvedInput.Summary, resolvedInput.Body)
	vector := pgvector.NewVector(resolvedInput.Embedding)

	model := memoryModel{
		ID:          uuid.NewString(),
		ScopeKey:    resolvedInput.ScopeKey,
		ContentHash: hash,
		RoomID:      resolvedInput.RoomID,
		UserID:      resolvedInput.UserID,
		ThreadID:    resolvedInput.ThreadID,
		Title:       resolvedInput.Title,
		Summary:     resolvedInput.Summary,
		Body:        resolvedInput.Body,
		Tags:        resolvedInput.Tags,
		Importance:  resolvedInput.Importance,
		SourceKind:  resolvedInput.SourceKind,
		EmbedModel:  resolvedInput.EmbedModel,
		IndexModel:  resolvedInput.IndexModel,
		Embedding:   vector,
		CreatedAt:   resolvedInput.CreatedAt,
		UpdatedAt:   now,
	}

	err = s.db.WithContext(ctx).
		Clauses(clause.OnConflict{
			Columns: []clause.Column{
				{Name: "scope_key"},
				{Name: "content_hash"},
			},
			DoUpdates: upsertAssignmentColumns(),
		}).
		Create(&model).Error
	if err != nil {
		return fmt.Errorf("gorm upsert semantic memory: %w", err)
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
	})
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
		if err := tx.Exec(fmt.Sprintf("SET LOCAL hnsw.ef_search = %d", resolvedOpts.HNSWEFSearch)).Error; err != nil {
			return fmt.Errorf("set local hnsw.ef_search: %w", err)
		}
	}

	if mode := strings.TrimSpace(resolvedOpts.HNSWIterativeScan); mode != "" {
		if err := tx.Exec(fmt.Sprintf("SET LOCAL hnsw.iterative_scan = %s", mode)).Error; err != nil {
			return fmt.Errorf("set local hnsw.iterative_scan: %w", err)
		}
	}

	return nil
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

func scoreSearchRow(row any, opts ...SearchOptions) (float64, bool) {
	resolvedRow, ok := resolveSearchRow(row)
	if !ok {
		return 0, false
	}

	resolvedOpts := resolveVariadicSearchOptions(opts)
	if resolvedRow.SemanticScore < resolvedOpts.MinScore {
		return 0, false
	}

	freshness := freshnessScore(resolvedRow.UpdatedAt, resolvedOpts.Now, resolvedOpts.FreshnessHalfLife)

	return blendSearchScore(
		resolvedRow.SemanticScore,
		resolvedRow.Importance,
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
	processed := 0

	for i := range rows {
		row := migratedMemoryModel(&rows[i], toScope, now)
		if err := tx.Clauses(clause.OnConflict{
			Columns: []clause.Column{
				{Name: "scope_key"},
				{Name: "content_hash"},
			},
			DoUpdates: upsertAssignmentColumns(),
		}).Create(&row).Error; err != nil {
			return processed, fmt.Errorf("gorm upsert migrated semantic memory: %w", err)
		}

		processed++
	}

	return processed, nil
}

func migratedMemoryModel(row any, toScope string, now time.Time) memoryModel {
	resolvedRow, ok := resolveMemoryModel(row)
	if !ok {
		return memoryModel{}
	}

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
	id, scopeKey, roomID, userID, threadID, title, summary, body string,
	tags []string,
	importance float64,
	sourceKind, embedModel, indexModel string,
	createdAt, updatedAt time.Time,
) Record {
	return Record{
		ID:         id,
		ScopeKey:   scopeKey,
		RoomID:     roomID,
		UserID:     userID,
		ThreadID:   threadID,
		Title:      title,
		Summary:    summary,
		Body:       body,
		Tags:       tags,
		Importance: importance,
		SourceKind: sourceKind,
		EmbedModel: embedModel,
		IndexModel: indexModel,
		CreatedAt:  createdAt,
		UpdatedAt:  updatedAt,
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

func resolveSearchOptions(raw any) (SearchOptions, error) {
	switch typed := raw.(type) {
	case nil:
		return SearchOptions{}, nil
	case SearchOptions:
		return typed, nil
	case *SearchOptions:
		if typed == nil {
			return SearchOptions{}, nil
		}

		return *typed, nil
	default:
		return SearchOptions{}, fmt.Errorf("memory search options must be memory.SearchOptions or *memory.SearchOptions, got %T", raw)
	}
}

func resolveVariadicSearchOptions(opts []SearchOptions) SearchOptions {
	if len(opts) == 0 {
		return SearchOptions{}
	}

	return opts[0]
}

func resolveUpsertInput(raw any) (UpsertInput, error) {
	switch typed := raw.(type) {
	case nil:
		return UpsertInput{}, nil
	case UpsertInput:
		return typed, nil
	case *UpsertInput:
		if typed == nil {
			return UpsertInput{}, nil
		}

		return *typed, nil
	default:
		return UpsertInput{}, fmt.Errorf("memory upsert input must be memory.UpsertInput or *memory.UpsertInput, got %T", raw)
	}
}

func resolveSearchPlan(plan []searchPlan) searchPlan {
	if len(plan) == 0 {
		return searchPlan{}
	}

	return plan[0]
}

func resolveSearchRow(row any) (searchRow, bool) {
	switch typed := row.(type) {
	case searchRow:
		return typed, true
	case *searchRow:
		if typed == nil {
			return searchRow{}, false
		}

		return *typed, true
	default:
		return searchRow{}, false
	}
}

func resolveMemoryModel(row any) (memoryModel, bool) {
	switch typed := row.(type) {
	case memoryModel:
		return typed, true
	case *memoryModel:
		if typed == nil {
			return memoryModel{}, false
		}

		return *typed, true
	default:
		return memoryModel{}, false
	}
}

func freshnessScore(createdAt, now time.Time, halfLife time.Duration) float64 {
	if createdAt.IsZero() {
		return 0
	}

	if halfLife <= 0 {
		return 0
	}

	if now.IsZero() {
		now = time.Now().UTC()
	}

	if createdAt.After(now) {
		return 1
	}

	age := now.Sub(createdAt)

	return math.Pow(0.5, float64(age)/float64(halfLife))
}

func blendSearchScore(semanticScore, importance, freshness, semanticWeight, importanceWeight, freshnessWeight float64) float64 {
	totalWeight := semanticWeight + importanceWeight + freshnessWeight
	if totalWeight <= 0 {
		return semanticScore
	}

	return ((semanticScore * semanticWeight) + (importance * importanceWeight) + (freshness * freshnessWeight)) / totalWeight
}
