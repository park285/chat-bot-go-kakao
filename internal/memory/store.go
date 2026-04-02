package memory

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/jackc/pgx/v5/pgconn"
	_ "github.com/jackc/pgx/v5/stdlib" // pgx를 memory store의 database/sql 드라이버로 등록한다.
	"github.com/pgvector/pgvector-go"
)

const (
	annEmbeddingDim               = 1536
	defaultSemanticDedupThreshold = 0.95
	memoryTableName               = "memory_models"
	undefinedTableSQLState        = "42P01"

	defaultSearchCandidateMultiplier = 8
)

// ErrNoSimilarRecord는 FindSimilar에서 유사도 임계값을 충족하는 레코드가 없을 때 반환된다.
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

// ListResult contains paginated records and the cursor for the next page.
type ListResult struct {
	Records []Record
	Next    *ListCursor
}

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
