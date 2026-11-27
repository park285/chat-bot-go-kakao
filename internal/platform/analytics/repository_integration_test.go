package analytics

import (
	"context"
	"slices"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestAggregationPersistenceCoverageAndRetentionIntegration(t *testing.T) {
	db := statedbtest.Open(t)
	now := time.Now().UTC()
	repo := NewRepository(db, nil)

	if err := repo.Start(); err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() {
		cleanupCtx, cancel := context.WithTimeout(context.WithoutCancel(t.Context()), time.Second)
		defer cancel()

		if err := repo.CloseContext(cleanupCtx); err != nil {
			t.Error(err)
		}
	})

	repo.now = func() time.Time { return now }

	assertEmptyRepository(t, repo)

	first := seedObservations(t, repo, now)
	restarted := NewRepository(db, nil)

	restarted.now = repo.now

	value, err := restarted.Read(t.Context(), "24h")
	if err != nil {
		t.Fatal(err)
	}

	assertSnapshot(t, value)
	assertConcurrentReads(t, restarted)
	assertRetention(t, repo, first, now)
}

func TestPruneDeletesOneOldestBatch(t *testing.T) {
	db := statedbtest.Open(t)
	old := seedPruneObservations(t, db)
	repo := NewRepository(db, nil)

	if err := repo.Prune(t.Context()); err != nil {
		t.Fatal(err)
	}

	assertPruneRemaining(t, db, old[1000:])

	if err := repo.Prune(t.Context()); err != nil {
		t.Fatal(err)
	}

	assertPruneRemaining(t, db, nil)
}

func seedPruneObservations(t *testing.T, db *statedb.DB) []string {
	t.Helper()

	now := time.Now()

	statedbtest.Exec(t, db, `WITH RECURSIVE seeded(n) AS (SELECT 1 UNION ALL SELECT n + 1 FROM seeded WHERE n < 1500)
INSERT INTO admin_ai_observations (
    id, provider, model, operation, started_at, duration_ms, outcome, usage_reported,
    input_tokens, output_tokens, cached_input_tokens, cache_write_tokens, reasoning_output_tokens,
    estimated_cost_nanousd, cost_complete, price_version, search_requests
)
SELECT printf('00000000-0000-4000-8000-%012d', n), 'p', 'm', 'o', ?1 + n * 1000, 1, 'succeeded', 0, 0, 0, 0, 0, 0, NULL, 0, 'v', 0
FROM seeded`, now.Add(-32*24*time.Hour).UnixMilli())

	for i, at := range []time.Time{now.Add(-29 * 24 * time.Hour), now.Add(-time.Hour), now} {
		statedbtest.Exec(t, db, `INSERT INTO admin_ai_observations (
    id, provider, model, operation, started_at, duration_ms, outcome, usage_reported,
    input_tokens, output_tokens, cached_input_tokens, cache_write_tokens, reasoning_output_tokens,
    estimated_cost_nanousd, cost_complete, price_version, search_requests
) VALUES (printf('00000000-0000-4000-9000-%012d', ?1), 'p', 'm', 'o', ?2, 1, 'succeeded', 0, 0, 0, 0, 0, 0, NULL, 0, 'v', 0)`, i, at.UnixMilli())
	}

	old := expiredObservationIDs(t, db)
	if len(old) != 1500 {
		t.Fatalf("seeded expired rows = %d, want 1500", len(old))
	}

	return old
}

func assertPruneRemaining(t *testing.T, db *statedb.DB, wantExpired []string) {
	t.Helper()

	if got := expiredObservationIDs(t, db); !slices.Equal(got, wantExpired) {
		t.Fatalf("remaining expired rows = %d, want %d (first got %v)", len(got), len(wantExpired), got[:min(len(got), 3)])
	}

	var recent int

	if err := db.Reader().QueryRowContext(t.Context(),
		"SELECT count(*) FROM admin_ai_observations WHERE started_at >= ?1", time.Now().Add(-observationRetention).UnixMilli()).Scan(&recent); err != nil || recent != 3 {
		t.Fatalf("retained recent rows = %d, %v; want 3", recent, err)
	}
}

func expiredObservationIDs(t *testing.T, db *statedb.DB) []string {
	t.Helper()

	rows, err := db.Reader().QueryContext(t.Context(),
		"SELECT id FROM admin_ai_observations WHERE started_at < ?1 ORDER BY started_at, id", time.Now().Add(-observationRetention).UnixMilli())
	if err != nil {
		t.Fatal(err)
	}
	defer rows.Close()

	var ids []string

	for rows.Next() {
		var id string

		if err := rows.Scan(&id); err != nil {
			t.Fatal(err)
		}

		ids = append(ids, id)
	}

	if err := rows.Err(); err != nil {
		t.Fatal(err)
	}

	return ids
}

func assertSnapshot(t *testing.T, value Snapshot) {
	t.Helper()

	if value.Calls.Count != 21 || value.Calls.Failed != 1 || value.Calls.Canceled != 1 || value.Calls.UsageReported != 20 || value.Calls.InputTokens != 20000 || value.Requests.Count != 1 || value.Requests.Unknown != 1 || len(value.Series) != 2 || value.Coverage != "recorded_calls" {
		t.Fatalf("aggregate: %+v", value)
	}

	if value.Calls.P95MS == nil || *value.Calls.P95MS != 19 || value.Calls.AverageMS == nil {
		t.Fatalf("distribution: %+v", value.Calls)
	}

	if len(value.Groups) != 2 || value.Calls.EstimatedCostUSD == nil || value.Calls.CostComplete != 20 {
		t.Fatalf("cost coverage: %+v", value.Calls)
	}
}

func assertConcurrentReads(t *testing.T, restarted *Repository) {
	t.Helper()

	var wg sync.WaitGroup

	for range 4 {
		wg.Go(func() {
			if _, err := restarted.Read(t.Context(), "7d"); err != nil {
				t.Error(err)
			}
		})
	}

	wg.Wait()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	if _, err := restarted.Read(ctx, "24h"); err == nil {
		t.Fatal("canceled read succeeded")
	}
}

func assertRetention(t *testing.T, repo *Repository, first Observation, now time.Time) {
	t.Helper()

	db := repo.db

	old := first

	old.ID = Start("a", "a", "", "a").ID
	old.StartedAt = now.Add(-31 * 24 * time.Hour)
	repo.Record(t.Context(), old)

	if err := repo.Flush(t.Context()); err != nil {
		t.Fatal(err)
	}

	if err := repo.Prune(t.Context()); err != nil {
		t.Fatal(err)
	}

	var count int

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT count(*) FROM admin_ai_observations").Scan(&count); err != nil || count != 22 {
		t.Fatalf("retention count: %d, %v", count, err)
	}

	statedbtest.Exec(t, db, "ALTER TABLE admin_ai_observations RENAME COLUMN search_requests TO retired_search_requests")

	if _, err := repo.Read(t.Context(), "24h"); err == nil || !strings.Contains(err.Error(), "read admin analytics") {
		t.Fatal("invalid schema became empty success", err)
	}
}

func assertEmptyRepository(t *testing.T, repo *Repository) {
	t.Helper()

	empty, err := repo.Read(t.Context(), "24h")

	if err != nil || empty.Calls.Count != 0 || empty.AvailableSince != nil || len(empty.Series) != 0 || empty.Calls.P95MS != nil {
		t.Fatalf("empty: %+v, %v", empty, err)
	}
}

func seedObservations(t *testing.T, repo *Repository, now time.Time) Observation {
	t.Helper()

	var first Observation

	for i := range 20 {
		o := Start(ProviderVertex, "gemini-3.8-flash", "global", testGenerationOperation)

		o.StartedAt = now.Add(-time.Hour)
		o.Duration = time.Duration(i+1) * time.Millisecond
		o.Outcome = testSucceededOutcome
		o.Usage = Usage{Reported: true, Input: 1000, Output: 100, CachedInput: 200, ReasoningOutput: 20}

		if i == 0 {
			o.Outcome = "failed"
			first = o
		}

		repo.Record(t.Context(), o)
	}

	ctx, cancel := context.WithCancel(t.Context())
	cancel()
	repo.Record(ctx, first)

	unknown := Start(ProviderAnthropicCompatible, "gpt-image-2", "", "image_edit")

	unknown.StartedAt = now.Add(-2 * time.Hour)
	unknown.Duration = time.Millisecond
	unknown.Outcome = "canceled"
	repo.Record(ctx, unknown)

	request := Start(ProviderChatbot, "webhook", "", "request")

	request.StartedAt = now.Add(-time.Minute)
	request.Duration = 2 * time.Second
	request.Outcome = "unknown"
	repo.Record(ctx, request)

	if flushErr := repo.Flush(t.Context()); flushErr != nil {
		t.Fatal(flushErr)
	}

	return first
}
