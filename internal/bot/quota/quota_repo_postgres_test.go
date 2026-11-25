package quota

import (
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func testDB(t *testing.T) *pgxpool.Pool {
	t.Helper()

	dsn := dbtest.RequireDSN(t)
	pool := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("apply db migrations: %v", err)
	}

	return pool
}

func reserveTestUsage(t *testing.T, db *pgxpool.Pool, userID string, date time.Time, limit int) ReserveResult {
	t.Helper()

	result, err := tryReserveTestUsage(t, db, userID, date, limit)
	if err != nil {
		t.Fatalf("reserve usage (limit=%d): %v", limit, err)
	}

	return result
}

func tryReserveTestUsage(t *testing.T, db *pgxpool.Pool, userID string, date time.Time, limit int) (ReserveResult, error) {
	t.Helper()

	var result ReserveResult

	err := pgxdb.QueryRow(t.Context(), db, reserveUsageSQL, userID, date, limit).Scan(&result.Allowed, &result.Used)

	return result, err
}

func TestPostgresRepo_ReserveAndGet(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	repo := NewPostgresRepo(db)

	today := bottypes.KSTDate(time.Now())

	usage, err := repo.GetUsage(ctx, "user1", today)
	if err != nil {
		t.Fatalf("get usage: %v", err)
	}

	if usage != 0 {
		t.Errorf("usage = %d, want 0", usage)
	}

	first := reserveTestUsage(t, db, "user1", today, 5)
	if !first.Allowed || first.Used != 1 {
		t.Fatalf("first reserve = %#v, want allowed used=1", first)
	}

	second := reserveTestUsage(t, db, "user1", today, 5)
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

	third := reserveTestUsage(t, db, "user1", today, 2)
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

	today := bottypes.KSTDate(time.Now())
	results := make(chan ReserveResult, totalCalls)
	errs := make(chan error, totalCalls)

	var wg sync.WaitGroup

	for range totalCalls {
		wg.Go(func() {
			reserve, reserveErr := tryReserveTestUsage(t, db, "user-atomic", today, limit)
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
	today := bottypes.KSTDate(time.Now())

	for _, limit := range []int{0, -1} {
		result := reserveTestUsage(t, db, "user-zero-limit", today, limit)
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
