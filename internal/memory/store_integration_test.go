package memory

import (
	"context"
	"database/sql"
	"fmt"
	"os"
	"strings"
	"testing"
	"time"
)

type integrationStoreEnv struct {
	store    *Store
	scopeKey string
}

func TestStoreSearchIntegration(t *testing.T) {
	ctx := t.Context()
	env := newIntegrationStore(t, "integration-scope")

	now := time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC)
	older := now.Add(-60 * 24 * time.Hour)
	newer := now.Add(-24 * time.Hour)

	seedSearchRecords(ctx, t, env.store, env.scopeKey, older, newer)

	results, err := env.store.Search(ctx, env.scopeKey, unitVector(1, 0), SearchOptions{
		Limit:               2,
		MinScore:            0.2,
		SemanticWeight:      0.6,
		ImportanceWeight:    0.2,
		FreshnessWeight:     0.2,
		FreshnessHalfLife:   30 * 24 * time.Hour,
		CandidateMultiplier: 10,
		HNSWEFSearch:        120,
		HNSWIterativeScan:   searchStrategyStrictOrder,
		Now:                 now,
	})
	if err != nil {
		t.Fatalf("Search() error = %v", err)
	}

	assertSearchResults(t, results)
}

func TestStoreUpsertTagsIntegration(t *testing.T) {
	ctx := t.Context()
	env := newIntegrationStore(t, "integration-tags")

	input := UpsertInput{
		ScopeKey:   env.scopeKey,
		RoomID:     "room-1",
		UserID:     "user-1",
		ThreadID:   "thread-1",
		Title:      "user preference",
		Summary:    "language preference",
		Body:       "answers should be in Korean",
		Tags:       []string{"language", "preference"},
		Importance: 0.4,
		SourceKind: captureTypeChatTurn,
		EmbedModel: testEmbedModel,
		IndexModel: testIndexModel,
		Embedding:  unitVector(1, 0),
		CreatedAt:  time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC),
	}
	if upsertErr := env.store.Upsert(ctx, &input); upsertErr != nil {
		t.Fatalf("Upsert(insert) error = %v", upsertErr)
	}

	input.Tags = []string{"language", "korean"}

	input.Importance = 0.9
	if upsertErr := env.store.Upsert(ctx, &input); upsertErr != nil {
		t.Fatalf("Upsert(conflict update) error = %v", upsertErr)
	}

	listResult, err := env.store.ListByScope(ctx, env.scopeKey, ListOptions{Limit: 10})
	if err != nil {
		t.Fatalf("ListByScope() error = %v", err)
	}

	if len(listResult.Records) != 1 {
		t.Fatalf("len(ListByScope()) = %d, want 1", len(listResult.Records))
	}

	if got, want := listResult.Records[0].Tags, input.Tags; strings.Join(got, ",") != strings.Join(want, ",") {
		t.Fatalf("ListByScope()[0].Tags = %#v, want %#v", got, want)
	}

	if got, want := listResult.Records[0].Importance, input.Importance; got != want {
		t.Fatalf("ListByScope()[0].Importance = %v, want %v", got, want)
	}
}

func newIntegrationStore(t *testing.T, scopePrefix string) integrationStoreEnv {
	t.Helper()

	databaseURL := strings.TrimSpace(os.Getenv("TEST_DATABASE_URL"))
	if databaseURL == "" {
		t.Skip("TEST_DATABASE_URL is not set")
	}

	store, err := NewStore(t.Context(), databaseURL, annEmbeddingDim, StoreOptions{
		BootstrapEnabled: true,
	}, nil)
	if err != nil {
		t.Fatalf("NewStore() error = %v", err)
	}

	t.Cleanup(store.Close)

	scopeKey := fmt.Sprintf("%s-%d", scopePrefix, time.Now().UnixNano())

	t.Cleanup(func() {
		if store.db != nil {
			// t.Context()는 cleanup 시점에 이미 취소되므로 Background를 쓴다.
			//nolint:usetesting // cleanup 시점 t.Context()는 이미 취소되어 DELETE가 실패한다.
			if _, err := store.db.ExecContext(context.Background(), "DELETE FROM "+memoryTableName+" WHERE scope_key = $1", scopeKey); err != nil {
				t.Errorf("cleanup scope rows: %v", err)
			}
		}
	})

	return integrationStoreEnv{store: store, scopeKey: scopeKey}
}

func seedSearchRecords(ctx context.Context, t *testing.T, store *Store, scopeKey string, older, newer time.Time) {
	t.Helper()

	upsertIntegrationRecord(ctx, t, store, &UpsertInput{
		ScopeKey:   scopeKey,
		RoomID:     "room-1",
		UserID:     "user-1",
		ThreadID:   "thread-1",
		Title:      "recent-important",
		Summary:    "newer and important",
		Body:       "alpha memory",
		Importance: 0.9,
		SourceKind: captureTypeChatTurn,
		EmbedModel: testEmbedModel,
		IndexModel: testIndexModel,
		Embedding:  unitVector(1, 0),
		CreatedAt:  older,
	})
	setUpdatedAt(ctx, t, store.db, scopeKey, "recent-important", newer)

	upsertIntegrationRecord(ctx, t, store, &UpsertInput{
		ScopeKey:   scopeKey,
		RoomID:     "room-1",
		UserID:     "user-1",
		ThreadID:   "thread-1",
		Title:      "older-less-important",
		Summary:    "older and weaker",
		Body:       "beta memory",
		Importance: 0.1,
		SourceKind: captureTypeChatTurn,
		EmbedModel: testEmbedModel,
		IndexModel: testIndexModel,
		// recent-important과 cosine 0.8(< 0.95 dedup threshold)로 구별해
		// applySemanticDedup이 두 레코드를 하나로 합치지 않도록 한다.
		Embedding: unitVector(0.8, 0.6),
		CreatedAt: older,
	})
	setUpdatedAt(ctx, t, store.db, scopeKey, "older-less-important", older)

	upsertIntegrationRecord(ctx, t, store, &UpsertInput{
		ScopeKey:   scopeKey,
		RoomID:     "room-1",
		UserID:     "user-1",
		ThreadID:   "thread-1",
		Title:      "off-topic",
		Summary:    "different direction",
		Body:       "gamma memory",
		Importance: 1,
		SourceKind: captureTypeChatTurn,
		EmbedModel: testEmbedModel,
		IndexModel: testIndexModel,
		Embedding:  unitVector(0, 1),
		CreatedAt:  newer,
	})
}

func upsertIntegrationRecord(ctx context.Context, t *testing.T, store *Store, input *UpsertInput) {
	t.Helper()

	if err := store.Upsert(ctx, input); err != nil {
		t.Fatalf("Upsert(%s) error = %v", input.Title, err)
	}
}

func setUpdatedAt(ctx context.Context, t *testing.T, db *sql.DB, scopeKey, title string, updatedAt time.Time) {
	t.Helper()

	if err := forceUpdatedAt(ctx, db, scopeKey, title, updatedAt); err != nil {
		t.Fatalf("forceUpdatedAt(%s) error = %v", title, err)
	}
}

func assertSearchResults(t *testing.T, results []SearchResult) {
	t.Helper()

	if len(results) != 2 {
		t.Fatalf("len(Search()) = %d, want 2", len(results))
	}

	if results[0].Title != "recent-important" {
		t.Fatalf("Search()[0].Title = %q, want %q", results[0].Title, "recent-important")
	}

	if results[1].Title != "older-less-important" {
		t.Fatalf("Search()[1].Title = %q, want %q", results[1].Title, "older-less-important")
	}

	if results[0].Score <= results[1].Score {
		t.Fatalf("Search() scores = (%v, %v), want descending", results[0].Score, results[1].Score)
	}

	if results[0].UpdatedAt.IsZero() || results[1].UpdatedAt.IsZero() {
		t.Fatalf("Search() updated_at missing = %#v", results)
	}
}

func unitVector(x, y float32) []float32 {
	out := make([]float32, annEmbeddingDim)

	out[0] = x
	out[1] = y

	return out
}

func forceUpdatedAt(ctx context.Context, db *sql.DB, scopeKey, title string, updatedAt time.Time) error {
	_, err := db.ExecContext(
		ctx,
		"UPDATE "+memoryTableName+" SET updated_at = $1 WHERE scope_key = $2 AND title = $3",
		updatedAt,
		scopeKey,
		title,
	)
	if err != nil {
		return fmt.Errorf("update integration record updated_at: %w", err)
	}

	return nil
}
