package memoryv2

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func partTTL(t *testing.T, r *Repository, sid, part string) time.Duration {
	t.Helper()

	var ms *int64

	if err := r.db.Reader().QueryRowContext(t.Context(), "SELECT expires_at-?3 FROM session_context_parts WHERE session_id=?1 AND part=?2", sid, part, time.Now().UnixMilli()).Scan(&ms); err != nil {
		t.Fatal(err)
	}

	if ms == nil {
		return -1
	}

	return time.Duration(*ms) * time.Millisecond
}

func TestContextRetentionWithCompactionPinAndExpiry(t *testing.T) {
	repo := newTestRepository(t)
	ctx := t.Context()
	sid := testSID
	p := AppendParams{SID: sid, RoomID: appendTestRoomID, UserID: appendTestUserID, IdempotencyKey: "first", UserTurn: memtypes.Turn{Content: "one"}, AssistTurn: memtypes.Turn{Content: "two"}, TTLSeconds: 120}

	repo.recentEmergencyCeiling = 1

	if err := repo.AppendExchange(ctx, p); err != nil {
		t.Fatal(err)
	}

	before := mustLoadSnapshot(t, repo, sid, "initial")
	if !before.RecentMeta.OverflowFlag {
		t.Fatal("missing overflow flag")
	}

	cp := commitParamsForRecentPrefix(t, mustMarshalState(t, &memtypes.CanonicalState{SchemaVersion: 1}), "hash", &before, 1)
	mustCommitCompaction(t, repo, &cp, "compacted")
	execTestSQL(t, repo, "UPDATE session_context_parts SET expires_at=?2 WHERE session_id=?1", sid, msFromNow(5*time.Second))

	p.IdempotencyKey = "second"
	if err := repo.AppendExchange(ctx, p); err != nil {
		t.Fatal(err)
	}

	for _, part := range []string{"state", "meta", "recent", "recent_meta", "segments", "applied_exchanges"} {
		if ttl := partTTL(t, repo, sid, part); ttl < time.Minute || ttl > 120*time.Second {
			t.Fatalf("%s TTL=%v", part, ttl)
		}
	}

	execTestSQL(t, repo, "UPDATE session_metadata SET pinned=1 WHERE session_id=?1", sid)
	execTestSQL(t, repo, "UPDATE session_context_parts SET expires_at=NULL WHERE session_id=?1", sid)

	p.IdempotencyKey = "third"
	if err := repo.AppendExchange(ctx, p); err != nil {
		t.Fatal(err)
	}

	if ttl := partTTL(t, repo, sid, "applied_exchanges"); ttl != -1 {
		t.Fatal("pinned markers acquired an expiry")
	}

	execTestSQL(t, repo, "UPDATE session_metadata SET pinned=0 WHERE session_id=?1", sid)
	execTestSQL(t, repo, "UPDATE session_context_parts SET expires_at=?2 WHERE session_id=?1", sid, msFromNow(-time.Second))

	if got := mustLoadSnapshot(t, repo, sid, "expired"); len(got.Recent) != 0 || got.StateMeta.SummaryVersion != 0 {
		t.Fatal("expired context visible")
	}

	assertPrunesTwoExpiredParts(t, repo)

	if err := repo.AppendExchange(ctx, p); err != nil {
		t.Fatal(err)
	}

	got := mustLoadSnapshot(t, repo, sid, "fresh")
	if len(got.Recent) != 2 || got.RecentMeta.ExchangeSeq != 1 {
		t.Fatal("expired context resurrected")
	}
}

func assertPrunesTwoExpiredParts(t *testing.T, repo *Repository) {
	t.Helper()

	if err := statedb.Write(t.Context(), repo.db, func(tx *statedb.Tx) error {
		n, err := PruneExpired(t.Context(), tx, 2)
		if n != 2 {
			t.Errorf("pruned %d, want 2", n)
		}

		return err
	}); err != nil {
		t.Fatal(err)
	}
}
