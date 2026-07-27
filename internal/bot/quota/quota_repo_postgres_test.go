package quota

import (
	"database/sql"
	"sync"
	"testing"
	"time"

	_ "github.com/jackc/pgx/v5/stdlib"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func testDB(t *testing.T) *sql.DB {
	t.Helper()

	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("apply db migrations: %v", err)
	}

	return db
}

func TestPostgresRepo_ReserveAndGet(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	repo := NewPostgresRepo(db)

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

func TestPostgresRepo_ReserveIsAtomic(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	repo := NewPostgresRepo(db)

	const (
		limit      = 5
		totalCalls = 8
	)

	today := kstToday(time.Now())
	results := make(chan ReserveResult, totalCalls)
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

func TestPostgresRepo_ReserveZeroLimitDenied(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	repo := NewPostgresRepo(db)
	today := kstToday(time.Now())

	for _, limit := range []int{0, -1} {
		result, err := repo.Reserve(ctx, "user-zero-limit", today, limit)
		if err != nil {
			t.Fatalf("Reserve(limit=%d) error = %v", limit, err)
		}

		if result.Allowed {
			t.Fatalf("Reserve(limit=%d) = %#v, want denied (insert path must honor limit)", limit, result)
		}
	}

	usage, err := repo.GetUsage(ctx, "user-zero-limit", today)
	if err != nil {
		t.Fatalf("GetUsage() error = %v", err)
	}

	if usage != 0 {
		t.Fatalf("usage = %d, want 0 (no row created for zero limit)", usage)
	}
}

func TestPostgresRepo_ReleaseDecrementsAndFloorsAtZero(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	repo := NewPostgresRepo(db)
	today := kstToday(time.Now())

	for range 2 {
		if _, err := repo.Reserve(ctx, "user-release", today, 5); err != nil {
			t.Fatalf("Reserve() error = %v", err)
		}
	}

	if err := repo.Release(ctx, "user-release", today); err != nil {
		t.Fatalf("Release() error = %v", err)
	}

	usage, err := repo.GetUsage(ctx, "user-release", today)
	if err != nil {
		t.Fatalf("GetUsage() error = %v", err)
	}

	if usage != 1 {
		t.Fatalf("usage after release = %d, want 1", usage)
	}

	for range 3 {
		if releaseErr := repo.Release(ctx, "user-release", today); releaseErr != nil {
			t.Fatalf("Release() error = %v", releaseErr)
		}
	}

	usage, err = repo.GetUsage(ctx, "user-release", today)
	if err != nil {
		t.Fatalf("GetUsage() error = %v", err)
	}

	if usage != 0 {
		t.Fatalf("usage after over-release = %d, want floored at 0", usage)
	}

	if err := repo.Release(ctx, "user-release-missing", today); err != nil {
		t.Fatalf("Release(missing row) error = %v, want nil no-op", err)
	}
}
