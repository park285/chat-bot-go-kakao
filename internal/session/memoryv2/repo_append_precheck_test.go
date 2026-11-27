package memoryv2

import (
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestAppendRejectsOrphanRecentAndMissingOwner(t *testing.T) {
	r := newTestRepository(t)
	ctx := t.Context()
	p := AppendParams{SID: testSID, RoomID: appendTestRoomID, UserID: appendTestUserID, TTLSeconds: 120, IdempotencyKey: "test"}

	p.UserID = "other"

	if err := r.AppendExchange(ctx, p); !errors.Is(err, errContextOwner) {
		t.Fatalf("wrong owner: %v", err)
	}

	p.UserID = appendTestUserID

	execTestSQL(t, r, "INSERT INTO session_context_parts(session_id,part,expires_at) VALUES(?1,'recent',?2)", testSID, msFromNow(time.Minute))
	execTestSQL(t, r, "INSERT INTO session_context_items(session_id,part,item_key,ordinal,body) VALUES(?1,'recent','1',1,?2)", testSID, mustMarshalTurn(t, memtypes.Turn{TurnID: 1}))

	before := partTTL(t, r, testSID, "recent")
	if err := r.AppendExchange(ctx, p); !errors.Is(err, errUnsupportedSessionMemorySnapshot) {
		t.Fatalf("orphan append: %v", err)
	}

	if _, err := r.Load(ctx, testSID); !errors.Is(err, errUnsupportedSessionMemorySnapshot) {
		t.Fatalf("orphan load: %v", err)
	}

	if after := partTTL(t, r, testSID, "recent"); after > before {
		t.Fatal("failed append extended orphan TTL")
	}

	execTestSQL(t, r, "INSERT INTO session_deletion_tombstones(session_id,deleted_at) VALUES(?1,0)", testSID)

	if err := r.AppendExchange(ctx, p); !errors.Is(err, errContextOwner) {
		t.Fatalf("tombstone: %v", err)
	}
}

func TestExpiryOfRecentOnlyCannotPublishPhantomTurns(t *testing.T) {
	r := newTestRepository(t)
	p := AppendParams{SID: testSID, RoomID: appendTestRoomID, UserID: appendTestUserID, TTLSeconds: 60, IdempotencyKey: "original"}

	if err := r.AppendExchange(t.Context(), p); err != nil {
		t.Fatal(err)
	}

	execTestSQL(t, r, `UPDATE session_context_parts SET expires_at=?2 WHERE session_id=?1 AND part='recent'`, testSID, msFromNow(0))

	if _, err := r.Load(t.Context(), testSID); !errors.Is(err, errUnsupportedSessionMemorySnapshot) {
		t.Fatalf("load after partial expiry: %v", err)
	}

	p.IdempotencyKey = "second"
	if err := r.AppendExchange(t.Context(), p); !errors.Is(err, errUnsupportedSessionMemorySnapshot) {
		t.Fatalf("append after partial expiry: %v", err)
	}

	var receipts int

	if err := r.db.Reader().QueryRowContext(t.Context(), `SELECT count(*) FROM session_context_items WHERE part='applied_exchanges' AND item_key=?1`, p.IdempotencyKey).Scan(&receipts); err != nil || receipts != 0 {
		t.Fatalf("receipt rows=%d, err=%v", receipts, err)
	}
}
