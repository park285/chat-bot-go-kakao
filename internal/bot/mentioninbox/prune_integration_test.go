package mentioninbox_test

import (
	"context"
	"log/slog"
	"strconv"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestStateRepositoryPruneExpiresAndDeletesBoundedTerminalData(t *testing.T) {
	db := newMentionInboxTestDB(t)
	repository := mentioninbox.NewStateRepository(db, nil)
	before := time.Date(2026, time.June, 15, 12, 0, 0, 0, time.UTC)
	old := before.Add(-time.Hour)

	seedPruneFixture(t, db, old)

	result, err := repository.Prune(t.Context(), before, 10)
	if err != nil {
		t.Fatalf("Prune() error = %v", err)
	}

	assertPruneResult(t, result)
	assertPrunedFixture(t, db)
}

func TestPruneLoopPrunesOnceAtStart(t *testing.T) {
	db := newMentionInboxTestDB(t)
	seedPruneFixture(t, db, time.Now().UTC().Add(-2*time.Hour))

	finished := make(chan struct{}, 1)

	loop, err := mentioninbox.NewPruneLoop(
		mentioninbox.NewStateRepository(db, nil),
		time.Hour,
		24*time.Hour,
		10,
		slog.New(pruneFinishedHandler{finished: finished}),
	)
	if err != nil {
		t.Fatalf("NewPruneLoop() error = %v", err)
	}

	ctx, cancel := context.WithCancel(t.Context())
	loopDone := make(chan struct{})

	go func() {
		defer close(loopDone)

		loop.Run(ctx)
	}()

	select {
	case <-finished:
	case <-time.After(10 * time.Second):
		t.Fatal("PruneLoop did not prune before its first interval tick")
	}

	cancel()
	<-loopDone

	assertPrunedFixture(t, db)
}

type pruneFinishedHandler struct {
	finished chan<- struct{}
}

func (pruneFinishedHandler) Enabled(context.Context, slog.Level) bool { return true }

func (h pruneFinishedHandler) Handle(_ context.Context, record slog.Record) error {
	if record.Message == "mention_inbox_prune_finished" {
		h.finished <- struct{}{}
	}

	return nil
}

func (h pruneFinishedHandler) WithAttrs([]slog.Attr) slog.Handler { return h }

func (h pruneFinishedHandler) WithGroup(string) slog.Handler { return h }

func seedPruneFixture(t *testing.T, db *statedb.DB, old time.Time) {
	t.Helper()

	at := old.UnixMilli()

	statedbtest.Exec(t, db, `
		INSERT INTO mention_inbox_items (
			room_id, target_user_id, source_message_id, source_thread_scope, sender_user_id,
			sender_name_snapshot, mentioned_at, created_at, updated_at
		) VALUES ('1', 'target', '100', 0, 'sender', '민수', ?1, ?1, ?1)`, at)

	statedbtest.Exec(t, db, `
		INSERT INTO mention_inbox_items (
			room_id, target_user_id, source_message_id, source_thread_scope, sender_user_id,
			sender_name_snapshot, mentioned_at, state, resolution_reason, consumed_at, created_at, updated_at
		) VALUES ('1', 'target', '101', 0, 'sender', '민수', ?1, 'ignored', 'expired', ?1, ?1, ?1)`, at)

	claimID := mentioninbox.ClaimID("1", "target", "200")
	statedbtest.Exec(t, db, `
		INSERT INTO mention_digest_claims (
			id, room_id, target_user_id, return_message_id, reply_thread_id,
			returned_at, state, markdown_body, body_sha256, completed_at, created_at, updated_at
		) VALUES (?1, '1', 'target', '200', '200', ?2, 'delivered', 'body', ?3, ?2, ?2, ?2)`,
		claimID, at, mentioninbox.MarkdownSHA256("body"))

	statedbtest.Exec(t, db, `
		INSERT INTO mention_inbox_items (
			room_id, target_user_id, source_message_id, source_thread_scope, sender_user_id,
			sender_name_snapshot, mentioned_at, state, claim_id, resolution_reason, consumed_at, created_at, updated_at
		) VALUES ('1', 'target', '102', 0, 'sender', '민수', ?1, 'delivered', ?2, 'delivered', ?1, ?1, ?1)`, at, claimID)

	failedClaimID := mentioninbox.ClaimID("1", "target", "201")
	statedbtest.Exec(t, db, `
		INSERT INTO mention_digest_claims (
			id, room_id, target_user_id, return_message_id, reply_thread_id,
			returned_at, state, completed_at, created_at, updated_at
		) VALUES (?1, '1', 'target', '201', '201', ?2, 'failed', ?2, ?2, ?2)`, failedClaimID, at)

	statedbtest.Exec(t, db, `
		INSERT INTO mention_inbox_items (
			room_id, target_user_id, source_message_id, source_thread_scope, sender_user_id,
			sender_name_snapshot, mentioned_at, state, resolution_reason, consumed_at, created_at, updated_at
		) VALUES ('1', 'target', '103', 0, 'sender', '민수', ?1, 'ignored', 'permanent_failure', ?1, ?1, ?1)`, at)
}

func assertPruneResult(t *testing.T, result mentioninbox.PruneResult) {
	t.Helper()

	if result.ExpiredPending != 1 || result.DeletedItems != 3 || result.DeletedClaims != 2 || result.Pending != 0 {
		t.Fatalf("Prune() = %#v, want expired/deleted items/deleted claims/pending 1/3/2/0", result)
	}
}

func assertPrunedFixture(t *testing.T, db *statedb.DB) {
	t.Helper()

	var (
		remainingItems  int
		remainingClaims int
		state           string
		reason          string
	)

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT count(*) FROM mention_inbox_items").Scan(&remainingItems); err != nil {
		t.Fatalf("count remaining items: %v", err)
	}

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT count(*) FROM mention_digest_claims").Scan(&remainingClaims); err != nil {
		t.Fatalf("count remaining claims: %v", err)
	}

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT state, resolution_reason FROM mention_inbox_items WHERE source_message_id = '100'").Scan(&state, &reason); err != nil {
		t.Fatalf("load newly expired item: %v", err)
	}

	if remainingItems != 1 || remainingClaims != 0 || state != mentioninbox.ItemStateIgnored || reason != mentioninbox.ResolutionExpired {
		t.Fatalf("remaining data = items %d claims %d state/reason %q/%q", remainingItems, remainingClaims, state, reason)
	}
}

func TestStateRepositoryPruneDrainsBacklogInBoundedBatches(t *testing.T) {
	db := newMentionInboxTestDB(t)
	repository := mentioninbox.NewStateRepository(db, nil)
	before := time.Date(2026, time.June, 15, 12, 0, 0, 0, time.UTC)
	old := before.Add(-time.Hour)

	for index := range 5 {
		statedbtest.Exec(t, db, `
			INSERT INTO mention_inbox_items (
				room_id, target_user_id, source_message_id, source_thread_scope, sender_user_id,
				sender_name_snapshot, mentioned_at, state, resolution_reason, consumed_at, created_at, updated_at
			) VALUES ('1', 'target', ?1, 0, 'sender', '민수', ?2, 'ignored', 'expired', ?2, ?2, ?2)`,
			strconv.Itoa(1000+index), old.UnixMilli())
	}

	result, err := repository.Prune(t.Context(), before, 2)
	if err != nil {
		t.Fatalf("Prune() error = %v", err)
	}

	if result.DeletedItems != 5 {
		t.Fatalf("Prune() deleted items = %d, want all 5 through bounded batches", result.DeletedItems)
	}

	var remaining int

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT count(*) FROM mention_inbox_items").Scan(&remaining); err != nil {
		t.Fatalf("count remaining terminal items: %v", err)
	}

	if remaining != 0 {
		t.Fatalf("remaining terminal items = %d, want 0", remaining)
	}
}
