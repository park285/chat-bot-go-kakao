package quota

import (
	"fmt"
	"sync"
	"testing"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func testDB(t *testing.T) *statedb.DB {
	t.Helper()

	return statedbtest.Open(t)
}

func reserveTestUsage(t *testing.T, db *statedb.DB, userID string, date time.Time, limit int) ReserveResult {
	t.Helper()

	result, err := tryReserveTestUsage(t, db, userID, date, limit)
	if err != nil {
		t.Fatalf("reserve usage (limit=%d): %v", limit, err)
	}

	return result
}

func tryReserveTestUsage(t *testing.T, db *statedb.DB, userID string, date time.Time, limit int) (ReserveResult, error) {
	t.Helper()

	var result ReserveResult

	err := statedb.Write(t.Context(), db, func(tx *statedb.Tx) error {
		var reserveErr error

		result, reserveErr = reserveUsage(t.Context(), tx, userID, quotaDate(date), limit)

		return reserveErr
	})
	if err != nil {
		return result, fmt.Errorf("reserve test usage: %w", err)
	}

	return result, nil
}

func TestStateRepo_ReserveAndGet(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	repo := NewStateRepo(db)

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

func TestStateRepo_ReserveIsAtomic(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	repo := NewStateRepo(db)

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

func TestStateRepo_ReserveZeroLimitDenied(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	repo := NewStateRepo(db)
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

func TestReserveUsageDeniesWithoutWriting(t *testing.T) {
	db := testDB(t)
	today := bottypes.KSTDate(time.Now())

	reserveTestUsage(t, db, "user-deny", today, 1)
	statedbtest.Exec(t, db, `CREATE TRIGGER reject_quota_rewrite BEFORE UPDATE ON image_quota_usage
BEGIN
    SELECT RAISE(ABORT, 'quota row rewritten on deny');
END`)

	denied := reserveTestUsage(t, db, "user-deny", today, 1)
	if denied.Allowed || denied.Used != 1 {
		t.Fatalf("denied reserve = %#v, want denied used=1", denied)
	}
}
