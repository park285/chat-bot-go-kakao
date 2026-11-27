package memoryv2

import (
	"errors"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func TestContextWriteFailureReturnsNoContentAndDoesNotConsumeReceipt(t *testing.T) {
	r := newTestRepository(t)
	ctx := t.Context()
	p := AppendParams{SID: testSID, RoomID: appendTestRoomID, UserID: appendTestUserID, IdempotencyKey: "PRIVATE-MARKER", TTLSeconds: 60}

	p.UserTurn.Content = "PRIVATE-CONTENT"

	execTestSQL(t, r, "CREATE TRIGGER reject_activity BEFORE INSERT ON session_catalog_index BEGIN SELECT RAISE(ABORT, 'reject activity'); END")

	if err := r.AppendExchange(ctx, p); err == nil || strings.Contains(err.Error(), testSID) || strings.Contains(err.Error(), "PRIVATE-") {
		t.Fatalf("unexpected public failure: %v", err)
	}

	got := mustLoadSnapshot(t, r, testSID, "rolled back")
	if len(got.Recent) != 0 || got.RecentMeta.TurnSeq != 0 {
		t.Fatal("failed catalog write committed a partial exchange")
	}

	execTestSQL(t, r, "DROP TRIGGER reject_activity")

	if err := NewRepository(r.db, nil, 0).AppendExchange(ctx, p); err != nil {
		t.Fatal(err)
	}

	if got := mustLoadSnapshot(t, r, testSID, "retry"); len(got.Recent) != 2 {
		t.Fatal("retry lost exchange")
	}
}

func TestAppendReportsUnknownOutcomeWhenCommitFailsAndRetryAppliesOnce(t *testing.T) {
	r := newTestRepository(t)
	execTestSQL(t, r, `CREATE TABLE commit_probe_parent (id INTEGER PRIMARY KEY)`)
	execTestSQL(t, r, `CREATE TABLE commit_probe (parent_id INTEGER REFERENCES commit_probe_parent (id) DEFERRABLE INITIALLY DEFERRED)`)
	execTestSQL(t, r, `CREATE TRIGGER commit_probe_on_append AFTER INSERT ON session_context_items WHEN NEW.part = 'recent'
BEGIN
	INSERT INTO commit_probe (parent_id) VALUES (1);
END`)

	p := AppendParams{SID: testSID, RoomID: appendTestRoomID, UserID: appendTestUserID, TTLSeconds: 120, IdempotencyKey: "commit-fails"}
	if err := r.AppendExchange(t.Context(), p); !errors.Is(err, statedb.ErrCommitUnknown) {
		t.Fatalf("AppendExchange() with a failing COMMIT = %v, want commit outcome unknown", err)
	}

	failed := mustLoadSnapshot(t, r, testSID, "failed commit")
	assertRecentLen(t, &failed, 0)

	execTestSQL(t, r, `DROP TRIGGER commit_probe_on_append`)

	for range 2 {
		if err := r.AppendExchange(t.Context(), p); err != nil {
			t.Fatal(err)
		}
	}

	after := mustLoadSnapshot(t, r, testSID, "retry")
	assertRecentLen(t, &after, 2)
}
