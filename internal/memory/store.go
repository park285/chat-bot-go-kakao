package memory

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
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

const defaultSearchCandidateMultiplier = 8

func NewStore(_ context.Context, databaseURL string, embeddingDim int, opts StoreOptions, _ any) (*Store, error) {
	if strings.TrimSpace(databaseURL) == "" {
		return nil, fmt.Errorf("database url is required")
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
		return nil, err
	}

	store := &Store{db: db}
	if opts.BootstrapEnabled {
		if err := store.bootstrap(); err != nil {
			return nil, err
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
		_ = sqlDB.Close()
	}
}

func (s *Store) Ping(ctx context.Context) error {
	if s == nil || s.db == nil {
		return fmt.Errorf("memory store unavailable")
	}
	sqlDB, err := s.db.DB()
	if err != nil {
		return fmt.Errorf("gorm db handle: %w", err)
	}
	return sqlDB.PingContext(ctx)
}

func (s *Store) Search(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]SearchResult, error) {
	opts = opts.normalized()
	queryVector := pgvector.NewVector(embedding)
	candidateLimit := max(opts.Limit, opts.Limit*opts.CandidateMultiplier)

	var rows []searchRow
	err := s.db.WithContext(ctx).Transaction(func(tx *gorm.DB) error {
		if opts.HNSWEFSearch > 0 {
			if err := tx.Exec(fmt.Sprintf("SET LOCAL hnsw.ef_search = %d", opts.HNSWEFSearch)).Error; err != nil {
				return fmt.Errorf("set local hnsw.ef_search: %w", err)
			}
		}
		if mode := strings.TrimSpace(opts.HNSWIterativeScan); mode != "" {
			if err := tx.Exec(fmt.Sprintf("SET LOCAL hnsw.iterative_scan = %s", mode)).Error; err != nil {
				return fmt.Errorf("set local hnsw.iterative_scan: %w", err)
			}
		}
		return tx.
			Model(&memoryModel{}).
			Where("scope_key = ?", scopeKey).
			Select(strings.Join([]string{
				"id",
				"scope_key",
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
				"created_at",
				"updated_at",
				"1 - (embedding <=> ?) AS semantic_score",
			}, ", "), queryVector).
			Clauses(clause.OrderBy{
				Expression: clause.Expr{
					SQL:  "embedding <=> ?",
					Vars: []any{queryVector},
				},
			}).
			Limit(candidateLimit).
			Scan(&rows).Error
	})
	if err != nil {
		return nil, fmt.Errorf("gorm vector search semantic memories: %w", err)
	}

	results := make([]SearchResult, 0, len(rows))
	for _, row := range rows {
		if row.SemanticScore < opts.MinScore {
			continue
		}
		freshness := freshnessScore(row.UpdatedAt, opts.Now, opts.FreshnessHalfLife)
		score := blendSearchScore(
			row.SemanticScore,
			row.Importance,
			freshness,
			opts.SemanticWeight,
			opts.ImportanceWeight,
			opts.FreshnessWeight,
		)
		results = append(results, SearchResult{
			Record: row.toRecord(),
			Score:  score,
		})
	}

	sort.SliceStable(results, func(i, j int) bool {
		return results[i].Score > results[j].Score
	})
	if len(results) > opts.Limit {
		results = results[:opts.Limit]
	}
	return results, nil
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
	for _, row := range rows {
		records = append(records, row.toRecord())
	}
	return records, nil
}

func (s *Store) DeleteByID(ctx context.Context, id string) error {
	if strings.TrimSpace(id) == "" {
		return fmt.Errorf("memory id is required")
	}
	if err := s.db.WithContext(ctx).Where("id = ?", strings.TrimSpace(id)).Delete(&memoryModel{}).Error; err != nil {
		return fmt.Errorf("gorm delete semantic memory: %w", err)
	}
	return nil
}

func (s *Store) Upsert(ctx context.Context, input UpsertInput) error {
	now := time.Now().UTC()
	if input.CreatedAt.IsZero() {
		input.CreatedAt = now
	}
	hash := hashContent(input.ScopeKey, input.Title, input.Summary, input.Body)
	vector := pgvector.NewVector(input.Embedding)

	model := memoryModel{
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
		Embedding:   vector,
		CreatedAt:   input.CreatedAt,
		UpdatedAt:   now,
	}

	err := s.db.WithContext(ctx).
		Clauses(clause.OnConflict{
			Columns: []clause.Column{
				{Name: "scope_key"},
				{Name: "content_hash"},
			},
			DoUpdates: clause.Assignments(map[string]any{
				"room_id":     model.RoomID,
				"user_id":     model.UserID,
				"thread_id":   model.ThreadID,
				"title":       model.Title,
				"summary":     model.Summary,
				"body":        model.Body,
				"tags":        model.Tags,
				"importance":  model.Importance,
				"source_kind": model.SourceKind,
				"embed_model": model.EmbedModel,
				"index_model": model.IndexModel,
				"embedding":   model.Embedding,
				"updated_at":  model.UpdatedAt,
			}),
		}).
		Create(&model).Error
	if err != nil {
		return fmt.Errorf("gorm upsert semantic memory: %w", err)
	}
	return nil
}

func (s *Store) MigrateScope(ctx context.Context, fromScope, toScope string) (MigrationResult, error) {
	result := MigrationResult{
		FromScope: strings.TrimSpace(fromScope),
		ToScope:   strings.TrimSpace(toScope),
	}
	if result.FromScope == "" || result.ToScope == "" {
		return result, fmt.Errorf("fromScope and toScope are required")
	}
	if result.FromScope == result.ToScope {
		return result, nil
	}

	var rows []memoryModel
	if err := s.db.WithContext(ctx).Where("scope_key = ?", result.FromScope).Find(&rows).Error; err != nil {
		return result, fmt.Errorf("gorm list legacy semantic memories: %w", err)
	}
	if len(rows) == 0 {
		return result, nil
	}

	tx := s.db.WithContext(ctx).Begin()
	if tx.Error != nil {
		return result, fmt.Errorf("gorm begin memory scope migration: %w", tx.Error)
	}
	defer func() {
		if r := recover(); r != nil {
			_ = tx.Rollback()
			panic(r)
		}
	}()

	now := time.Now().UTC()
	for _, row := range rows {
		row.ID = uuid.NewString()
		row.ScopeKey = result.ToScope
		row.ContentHash = hashContent(result.ToScope, row.Title, row.Summary, row.Body)
		row.UpdatedAt = now
		if err := tx.Clauses(clause.OnConflict{
			Columns: []clause.Column{
				{Name: "scope_key"},
				{Name: "content_hash"},
			},
			DoUpdates: clause.Assignments(map[string]any{
				"room_id":     row.RoomID,
				"user_id":     row.UserID,
				"thread_id":   row.ThreadID,
				"title":       row.Title,
				"summary":     row.Summary,
				"body":        row.Body,
				"tags":        row.Tags,
				"importance":  row.Importance,
				"source_kind": row.SourceKind,
				"embed_model": row.EmbedModel,
				"index_model": row.IndexModel,
				"embedding":   row.Embedding,
				"updated_at":  row.UpdatedAt,
			}),
		}).Create(&row).Error; err != nil {
			_ = tx.Rollback()
			return result, fmt.Errorf("gorm upsert migrated semantic memory: %w", err)
		}
		result.Processed++
	}

	deleteResult := tx.Where("scope_key = ?", result.FromScope).Delete(&memoryModel{})
	if deleteResult.Error != nil {
		_ = tx.Rollback()
		return result, fmt.Errorf("gorm delete legacy semantic memories: %w", deleteResult.Error)
	}
	result.Deleted = deleteResult.RowsAffected

	if err := tx.Commit().Error; err != nil {
		return result, fmt.Errorf("gorm commit memory scope migration: %w", err)
	}
	return result, nil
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

func (m memoryModel) toRecord() Record {
	return Record{
		ID:         m.ID,
		ScopeKey:   m.ScopeKey,
		RoomID:     m.RoomID,
		UserID:     m.UserID,
		ThreadID:   m.ThreadID,
		Title:      m.Title,
		Summary:    m.Summary,
		Body:       m.Body,
		Tags:       m.Tags,
		Importance: m.Importance,
		SourceKind: m.SourceKind,
		EmbedModel: m.EmbedModel,
		IndexModel: m.IndexModel,
		CreatedAt:  m.CreatedAt,
		UpdatedAt:  m.UpdatedAt,
	}
}

func (r searchRow) toRecord() Record {
	return Record{
		ID:         r.ID,
		ScopeKey:   r.ScopeKey,
		RoomID:     r.RoomID,
		UserID:     r.UserID,
		ThreadID:   r.ThreadID,
		Title:      r.Title,
		Summary:    r.Summary,
		Body:       r.Body,
		Tags:       r.Tags,
		Importance: r.Importance,
		SourceKind: r.SourceKind,
		EmbedModel: r.EmbedModel,
		IndexModel: r.IndexModel,
		CreatedAt:  r.CreatedAt,
		UpdatedAt:  r.UpdatedAt,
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

func (o SearchOptions) normalized() SearchOptions {
	if o.Limit < 1 {
		o.Limit = 1
	}
	if o.FreshnessHalfLife <= 0 {
		o.FreshnessHalfLife = 30 * 24 * time.Hour
	}
	if o.CandidateMultiplier < 1 {
		o.CandidateMultiplier = defaultSearchCandidateMultiplier
	}
	if o.HNSWEFSearch < 1 {
		o.HNSWEFSearch = 100
	}
	if o.Now.IsZero() {
		o.Now = time.Now().UTC()
	}
	if o.SemanticWeight <= 0 && o.ImportanceWeight <= 0 && o.FreshnessWeight <= 0 {
		o.SemanticWeight = 1
	}
	return o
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
