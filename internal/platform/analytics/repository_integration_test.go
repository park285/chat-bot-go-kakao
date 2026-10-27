package analytics

import (
	"context"
	"maps"
	"slices"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestAggregationPersistenceCoverageAndRetentionIntegration(t *testing.T) {
	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), pool); err != nil {
		t.Fatal(err)
	}

	now := time.Now().UTC()
	repo := NewRepository(pool, nil)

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

	// DDL 성공 뒤 ledger 기록 전에 중단된 경우에도 기존 관측을 보존하며 다시 적용합니다.
	deleted, err := pool.Exec(t.Context(), "DELETE FROM schema_migrations WHERE filename = $1", "0040_admin_ai_observations.sql")
	if err != nil || deleted.RowsAffected() != 1 {
		t.Fatalf("prepare migration replay: rows=%d, error=%v", deleted.RowsAffected(), err)
	}

	if replayErr := dbmigrate.Apply(t.Context(), pool); replayErr != nil {
		t.Fatal(replayErr)
	}

	// 새 Repository도 DB 이력을 사용하며 프로세스 카운터로 과거 데이터를 합성하지 않습니다.
	restarted := NewRepository(pool, nil)

	restarted.now = repo.now

	value, err := restarted.Read(t.Context(), "24h")
	if err != nil {
		t.Fatal(err)
	}

	assertSnapshot(t, value)
	assertConcurrentReads(t, restarted)
	assertRetention(t, repo, first, now)
}

// Prune은 planner가 잠금 subquery를 nested-loop 안쪽에서 재스캔하더라도 한 번에
// 가장 오래된 1000행만 지우고, 다른 트랜잭션이 잠근 행과 30일 이내 행은 남겨야 합니다.
func TestPruneDeletesOneOldestBatchIntegration(t *testing.T) {
	const plannerOff = "off"

	cases := []struct {
		name    string
		planner map[string]string
	}{
		{name: "default planner"},
		{name: "nested loop rescan", planner: map[string]string{
			"enable_hashjoin":  plannerOff,
			"enable_mergejoin": plannerOff,
			"enable_hashagg":   plannerOff,
			"enable_material":  plannerOff,
			"enable_sort":      plannerOff,
		}},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			pool, tempDSN := dbtest.NewTempDBWithDSN(t, dbtest.RequireDSN(t), t.Name())
			if err := dbmigrate.Apply(t.Context(), pool); err != nil {
				t.Fatal(err)
			}

			old := seedPruneObservations(t, pool)

			// 가장 오래된 행을 다른 트랜잭션이 잠가 SKIP LOCKED 대상이 되게 합니다.
			locker, err := pool.Begin(t.Context())
			if err != nil {
				t.Fatal(err)
			}

			defer func() {
				if rollbackErr := pgxdb.Rollback(t.Context(), locker); rollbackErr != nil {
					t.Errorf("rollback locking transaction: %v", rollbackErr)
				}
			}()

			if _, err = locker.Exec(t.Context(), "SELECT 1 FROM admin_ai_observations WHERE id = $1 FOR UPDATE", old[0]); err != nil {
				t.Fatal(err)
			}

			repo := NewRepository(prunePool(t, tempDSN, tc.planner), nil)
			if err = repo.Prune(t.Context()); err != nil {
				t.Fatal(err)
			}

			want := append([]string{old[0]}, old[1001:]...)
			assertPruneRemaining(t, pool, want)

			if err = pgxdb.Rollback(t.Context(), locker); err != nil {
				t.Fatal(err)
			}

			// 잠금이 풀린 행은 다음 배치에서 순서대로 정리됩니다.
			if err = repo.Prune(t.Context()); err != nil {
				t.Fatal(err)
			}

			assertPruneRemaining(t, pool, nil)
		})
	}
}

// seedPruneObservations는 오래된 순으로 물리 저장된 1500개의 만료 행과 3개의 보존 행을 넣고
// 만료 행 id를 (started_at, id) 순서로 반환합니다.
func seedPruneObservations(t *testing.T, pool *pgxpool.Pool) []string {
	t.Helper()

	if _, err := pool.Exec(t.Context(), `
INSERT INTO admin_ai_observations (
    id, provider, model, operation, started_at, duration_ms, outcome, usage_reported,
    input_tokens, output_tokens, cached_input_tokens, cache_write_tokens, reasoning_output_tokens,
    estimated_cost_nanousd, cost_complete, price_version, search_requests
)
SELECT gen_random_uuid(), 'p', 'm', 'o', started_at, 1, 'succeeded', false, 0, 0, 0, 0, 0, NULL, false, 'v', 0
FROM (
    SELECT now() - interval '32 days' + g * interval '1 second' AS started_at FROM generate_series(1, 1500) AS g
    UNION ALL
    SELECT now() - interval '29 days'
    UNION ALL
    SELECT now() - interval '1 hour'
    UNION ALL
    SELECT now()
) AS seeded
ORDER BY started_at`); err != nil {
		t.Fatal(err)
	}

	if _, err := pool.Exec(t.Context(), "ANALYZE admin_ai_observations"); err != nil {
		t.Fatal(err)
	}

	old := expiredObservationIDs(t, pool)
	if len(old) != 1500 {
		t.Fatalf("seeded expired rows = %d, want 1500", len(old))
	}

	return old
}

func prunePool(t *testing.T, dsn string, planner map[string]string) *pgxpool.Pool {
	t.Helper()

	cfg, err := pgxpool.ParseConfig(dsn)
	if err != nil {
		t.Fatalf("pgxpool.ParseConfig() error = %v", err)
	}

	// 계획 GUC는 이 테스트 pool의 연결에만 적용됩니다.
	maps.Copy(cfg.ConnConfig.RuntimeParams, planner)

	pool, err := pgxpool.NewWithConfig(t.Context(), cfg)
	if err != nil {
		t.Fatalf("pgxpool.NewWithConfig() error = %v", err)
	}

	t.Cleanup(pool.Close)

	return pool
}

func assertPruneRemaining(t *testing.T, pool *pgxpool.Pool, wantExpired []string) {
	t.Helper()

	if got := expiredObservationIDs(t, pool); !slices.Equal(got, wantExpired) {
		t.Fatalf("remaining expired rows = %d, want %d (first got %v)", len(got), len(wantExpired), got[:min(len(got), 3)])
	}

	var recent int

	if err := pool.QueryRow(t.Context(),
		"SELECT count(*) FROM admin_ai_observations WHERE started_at >= now() - interval '30 days'").Scan(&recent); err != nil || recent != 3 {
		t.Fatalf("retained recent rows = %d, %v; want 3", recent, err)
	}
}

func expiredObservationIDs(t *testing.T, pool *pgxpool.Pool) []string {
	t.Helper()

	rows, err := pool.Query(t.Context(),
		"SELECT id::text FROM admin_ai_observations WHERE started_at < now() - interval '30 days' ORDER BY started_at, id")
	if err != nil {
		t.Fatal(err)
	}

	ids, err := pgx.CollectRows(rows, pgx.RowTo[string])
	if err != nil {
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

	pool := repo.pool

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

	if err := pool.QueryRow(t.Context(), "SELECT count(*) FROM admin_ai_observations").Scan(&count); err != nil || count != 22 {
		t.Fatalf("retention count: %d, %v", count, err)
	}

	if _, err := pool.Exec(t.Context(), "ALTER TABLE admin_ai_observations DROP COLUMN search_requests"); err != nil {
		t.Fatal(err)
	}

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

	// 동일 observation의 재실행은 합산하지 않고 취소된 작업도 별도 기록 시간을 사용합니다.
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
