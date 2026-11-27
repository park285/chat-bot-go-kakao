package memoryv2

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestResetKeepsPinAndWaitsForHeldStateWriter(t *testing.T) {
	repo := newTestRepository(t)
	ctx := t.Context()
	sid := testSID
	execTestSQL(t, repo, "UPDATE session_metadata SET pinned=1 WHERE session_id=?1", sid)
	appendExchangePairs(t, repo, sid, [][2]string{{"first", "answer"}})

	release, err := statedbtest.HoldWriter(t.Context(), t, repo.db)
	if err != nil {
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

	release()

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
