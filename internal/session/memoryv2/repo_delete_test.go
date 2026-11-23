package memoryv2

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/park285/shared-go/postgres/pgxdb"
)

func TestResetKeepsPinAndWaitsForSessionTransaction(t *testing.T) {
	repo := newTestRepository(t)
	ctx := t.Context()
	sid := testSID
	execTestSQL(t, repo, "UPDATE session_metadata SET pinned=true WHERE session_id=$1", sid)
	appendExchangePairs(t, repo, sid, [][2]string{{"first", "answer"}})

	tx, err := repo.pool.Begin(ctx)
	if err != nil {
		t.Fatal(err)
	}

	defer func() {
		if err := pgxdb.Rollback(ctx, tx); err != nil {
			t.Error(err)
		}
	}()

	if _, err := tx.Exec(ctx, "SELECT pg_advisory_xact_lock(hashtextextended('question-reply-session:' || $1,0))", sid); err != nil {
		t.Fatal(err)
	}

	for _, op := range []func(context.Context) error{func(ctx context.Context) error { return repo.DeleteSessionBundle(ctx, sid) }, func(ctx context.Context) error { return repo.RemoveAppliedExchange(ctx, sid, "a") }} {
		wait, cancel := context.WithTimeout(ctx, 100*time.Millisecond)
		err := op(wait)

		cancel()

		if !errors.Is(err, context.DeadlineExceeded) {
			t.Fatalf("lock result: %v", err)
		}
	}

	if err := tx.Commit(ctx); err != nil {
		t.Fatal(err)
	}

	if err := repo.DeleteSessionBundle(ctx, sid); err != nil {
		t.Fatal(err)
	}

	got := mustLoadSnapshot(t, repo, sid, "reset")
	if len(got.Recent) != 0 {
		t.Fatal("reset did not delete context")
	}

	appendExchangePairs(t, repo, sid, [][2]string{{"new", "answer"}})

	if ttl := partTTL(t, repo, sid, "recent"); ttl != -1 {
		t.Fatal("reset removed pin")
	}
}
