package analytics

import (
	"context"
	"strings"
	"sync"
	"testing"
	"time"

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
		o := Start("vertex", "gemini-3.8-flash", "global", "generation")

		o.StartedAt = now.Add(-time.Hour)
		o.Duration = time.Duration(i+1) * time.Millisecond
		o.Outcome = "succeeded"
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

	unknown := Start("openai_compatible", "gpt-image-2", "", "image_edit")

	unknown.StartedAt = now.Add(-2 * time.Hour)
	unknown.Duration = time.Millisecond
	unknown.Outcome = "canceled"
	repo.Record(ctx, unknown)

	request := Start("chatbot", "webhook", "", "request")

	request.StartedAt = now.Add(-time.Minute)
	request.Duration = 2 * time.Second
	request.Outcome = "unknown"
	repo.Record(ctx, request)

	if flushErr := repo.Flush(t.Context()); flushErr != nil {
		t.Fatal(flushErr)
	}

	return first
}
