package bot

import (
	"context"
	"database/sql"
	"os"
	"sync"
	"testing"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib"
)

func testDB(t *testing.T) *sql.DB {
	t.Helper()

	dsn := os.Getenv("TEST_DATABASE_URL")
	if dsn == "" {
		t.Skip("TEST_DATABASE_URL not set, skipping integration test")
	}

	db, err := sql.Open("pgx", dsn)
	if err != nil {
		t.Fatalf("open db: %v", err)
	}

	t.Cleanup(func() {
		cleanupCtx := context.WithoutCancel(t.Context())
		if _, err := db.ExecContext(cleanupCtx, "DROP TABLE IF EXISTS image_quota_usage"); err != nil {
			t.Errorf("drop table: %v", err)
		}

		if err := db.Close(); err != nil {
			t.Errorf("close db: %v", err)
		}
	})

	return db
}

//nolint:gocyclo // 순차 reserve 계약을 한 테스트에서 확인한다.
func TestPostgresQuotaRepo_ReserveAndGet(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	if err := MigrateQuotaSchema(ctx, db); err != nil {
		t.Fatalf("migrate: %v", err)
	}

	repo := NewPostgresQuotaRepo(db)

	today := kstToday(time.Now())

	usage, err := repo.GetUsage(ctx, "user1", today)
	if err != nil {
		t.Fatalf("get usage: %v", err)
	}

	if usage != 0 {
		t.Errorf("usage = %d, want 0", usage)
	}

	first, err := repo.Reserve(ctx, "user1", today, 5)
	if err != nil {
		t.Fatalf("Reserve() error = %v", err)
	}

	if !first.Allowed || first.Used != 1 {
		t.Fatalf("first reserve = %#v, want allowed used=1", first)
	}

	second, err := repo.Reserve(ctx, "user1", today, 5)
	if err != nil {
		t.Fatalf("Reserve() error = %v", err)
	}

	if !second.Allowed || second.Used != 2 {
		t.Fatalf("second reserve = %#v, want allowed used=2", second)
	}

	usage, err = repo.GetUsage(ctx, "user1", today)
	if err != nil {
		t.Fatalf("get usage: %v", err)
	}

	if usage != 2 {
		t.Errorf("usage = %d, want 2", usage)
	}

	third, err := repo.Reserve(ctx, "user1", today, 2)
	if err != nil {
		t.Fatalf("Reserve() error = %v", err)
	}

	if third.Allowed || third.Used != 2 {
		t.Fatalf("third reserve = %#v, want denied used=2", third)
	}
}

func TestPostgresQuotaRepo_ReserveIsAtomic(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	if err := MigrateQuotaSchema(ctx, db); err != nil {
		t.Fatalf("migrate: %v", err)
	}

	repo := NewPostgresQuotaRepo(db)

	const (
		limit      = 5
		totalCalls = 8
	)

	today := kstToday(time.Now())
	results := make(chan QuotaReserveResult, totalCalls)
	errs := make(chan error, totalCalls)

	var wg sync.WaitGroup

	for range totalCalls {
		wg.Go(func() {
			reserve, reserveErr := repo.Reserve(ctx, "user-atomic", today, limit)
			if reserveErr != nil {
				errs <- reserveErr
				return
			}

			results <- reserve
		})
	}

	wg.Wait()
	close(results)
	close(errs)

	for reserveErr := range errs {
		t.Fatalf("Reserve() error = %v", reserveErr)
	}

	allowed := 0

	for result := range results {
		if result.Allowed {
			allowed++
		}
	}

	if allowed != limit {
		t.Fatalf("allowed = %d, want %d", allowed, limit)
	}

	usage, err := repo.GetUsage(ctx, "user-atomic", today)
	if err != nil {
		t.Fatalf("GetUsage() error = %v", err)
	}

	if usage != limit {
		t.Fatalf("usage = %d, want %d", usage, limit)
	}
}
