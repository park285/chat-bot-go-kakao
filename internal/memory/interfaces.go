package memory

import "context"

type Writer interface {
	Upsert(ctx context.Context, input *UpsertInput) error
	DeleteByID(ctx context.Context, id string) error
	DeleteByScope(ctx context.Context, scopeKey string) (int64, error)
}

type Reader interface {
	LoadRecords(ctx context.Context, ids []string) ([]Record, error)
	ListByScope(ctx context.Context, scopeKey string, opts ...ListOptions) (ListResult, error)
	FindSimilar(ctx context.Context, scopeKey string, embedding []float32, threshold float64) (*Record, error)
}

type Searcher interface {
	Search(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]SearchResult, error)
	SearchCandidates(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]Hit, error)
}

type Migrator interface {
	MigrateScope(ctx context.Context, fromScope, toScope string) (MigrationResult, error)
}

type PreferenceStore interface {
	IsMemoryEnabled(ctx context.Context, userID string) (bool, error)
	SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error
	GetChatSettings(ctx context.Context, userID string) (ChatSettings, error)
	SetChatSettings(ctx context.Context, userID string, settings ChatSettings) error
}

var (
	_ Writer          = (*Store)(nil)
	_ Reader          = (*Store)(nil)
	_ Searcher        = (*Store)(nil)
	_ Migrator        = (*Store)(nil)
	_ PreferenceStore = (*Store)(nil)
)
