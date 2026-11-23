package memoryv2

import (
	"testing"
	"time"

	"github.com/jackc/pgx/v5"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func partTTL(t *testing.T, r *Repository, sid, part string) time.Duration {
	t.Helper()

	var ms *int64

	if err := r.pool.QueryRow(t.Context(), "SELECT floor(extract(epoch FROM (expires_at-clock_timestamp()))*1000)::bigint FROM session_context_parts WHERE session_id=$1 AND part=$2", sid, part).Scan(&ms); err != nil {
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
	execTestSQL(t, repo, "UPDATE session_context_parts SET expires_at=statement_timestamp()+interval '5 seconds' WHERE session_id=$1", sid)

	p.IdempotencyKey = "second"
	if err := repo.AppendExchange(ctx, p); err != nil {
		t.Fatal(err)
	}

	for _, part := range []string{"state", "meta", "recent", "recent_meta", "segments", "applied_exchanges"} {
		if ttl := partTTL(t, repo, sid, part); ttl < time.Minute || ttl > 120*time.Second {
			t.Fatalf("%s TTL=%v", part, ttl)
		}
	}

	execTestSQL(t, repo, "UPDATE session_metadata SET pinned=true WHERE session_id=$1", sid)
	execTestSQL(t, repo, "UPDATE session_context_parts SET expires_at=NULL WHERE session_id=$1", sid)

	p.IdempotencyKey = "third"
	if err := repo.AppendExchange(ctx, p); err != nil {
		t.Fatal(err)
	}

	if ttl := partTTL(t, repo, sid, "applied_exchanges"); ttl != -1 {
		t.Fatal("pinned markers acquired an expiry")
	}

	execTestSQL(t, repo, "UPDATE session_metadata SET pinned=false WHERE session_id=$1", sid)
	execTestSQL(t, repo, "UPDATE session_context_parts SET expires_at=statement_timestamp()-interval '1 second' WHERE session_id=$1", sid)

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

	if err := pgx.BeginFunc(t.Context(), repo.pool, func(tx pgx.Tx) error {
		n, err := PruneExpired(t.Context(), tx, 2)
		if n != 2 {
			t.Errorf("pruned %d, want 2", n)
		}

		return err
	}); err != nil {
		t.Fatal(err)
	}
}
