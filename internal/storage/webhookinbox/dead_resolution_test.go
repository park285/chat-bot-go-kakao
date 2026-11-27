package webhookinbox

import (
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

//nolint:unqueryvet // whole-row snapshots must observe every column the resolution could rewrite
const (
	deadResolutionOperator         = "kapu"
	deadResolutionInboxSnapshotSQL = `SELECT inbox.*, metadata.* FROM iris_webhook_inbox AS inbox
		JOIN chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id ORDER BY inbox.id`
	deadResolutionOutboxSnapshotSQL = `SELECT * FROM question_reply_outbox ORDER BY canonical_message_id`
)

func deadResolutionBatch() []int64 {
	return []int64{1, 2, 3, 4, 5, 6, 7, 8}
}

func TestResolveWebhookInboxDeadPreservesEvidenceAndIsIdempotent(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)

	beforeEvidence := readDeadResolutionEvidence(t, db)

	statedbtest.Exec(t, db, `CREATE TRIGGER forbid_blocked_rewrite BEFORE UPDATE ON question_reply_outbox
WHEN OLD.canonical_message_id = 'message:resolution-3'
BEGIN
	SELECT RAISE(ABORT, 'already blocked outbox row rewritten');
END`)

	result, err := ResolveDead(t.Context(), db, []int64{8, 7, 6, 5, 4, 3, 2, 1}, " \tkapu\n")
	if err != nil || result != (DeadResolutionResult{TargetRows: 8, NewlyResolvedRows: 8, NewlyBlockedRows: 7}) {
		t.Fatalf("ResolveDead() = %+v, %v; want 8 targets, 8 resolved and 7 newly blocked", result, err)
	}

	if beforeEvidence != readDeadResolutionEvidence(t, db) {
		t.Fatal("resolution changed inbox evidence, reply contents, identity or unrelated rows")
	}

	var resolved, blocked int

	if err = db.Reader().QueryRowContext(t.Context(), `SELECT count(*) FROM iris_webhook_inbox JOIN chatbot_webhook_inbox_metadata ON inbox_id = id
		WHERE id BETWEEN 1 AND 8 AND status = 'manual_review' AND resolved_at IS NOT NULL
		AND resolved_by = 'kapu' AND resolution_disposition = 'closed_without_replay'`).Scan(&resolved); err != nil {
		t.Fatal(err)
	}

	if err = db.Reader().QueryRowContext(t.Context(), `SELECT count(*) FROM question_reply_outbox
		WHERE canonical_message_id <> 'message:resolution-9' AND state = 'blocked'
		AND terminal_at IS NOT NULL AND delivered_at IS NULL`).Scan(&blocked); err != nil {
		t.Fatal(err)
	}

	if resolved != 8 || blocked != 8 {
		t.Fatalf("resolution counts = %d/%d, want 8 resolved and 8 blocked", resolved, blocked)
	}

	assertResolvedBacklogSnapshots(t, repo)

	beforeRepeat := readDeadResolutionRows(t, db)

	forbidDeadResolutionRewrites(t, db)

	result, err = ResolveDead(t.Context(), db, deadResolutionBatch(), deadResolutionOperator)
	if err != nil || result != (DeadResolutionResult{TargetRows: 8}) {
		t.Fatalf("repeat ResolveDead() = %+v, %v; want a no-op over 8 targets", result, err)
	}

	if beforeRepeat != readDeadResolutionRows(t, db) {
		t.Fatal("same-operator resolution rewrote audit metadata")
	}
}

func TestResolveWebhookInboxDeadPreservesCompletedAtRetention(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)
	statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET terminal_at = ?1 WHERE id IN (1,2)`, msAgo(8*24*time.Hour))

	if _, err := ResolveDead(t.Context(), db, deadResolutionBatch(), deadResolutionOperator); err != nil {
		t.Fatal(err)
	}

	pruned, err := repo.PruneTerminalBefore(t.Context(), time.Now().Add(-7*24*time.Hour), 100)
	if err != nil || pruned != 2 {
		t.Fatalf("PruneTerminalBefore() = %d, %v; want two old resolved rows pruned by terminal_at", pruned, err)
	}

	assertInboxStatusCount(t, db, "dead", 7)
}

func assertResolvedBacklogSnapshots(t *testing.T, repo *Repository) {
	t.Helper()

	active, err := repo.ReadActiveBacklogSnapshot(t.Context())
	if err != nil {
		t.Fatal(err)
	}

	terminal, err := repo.ReadTerminalBacklogSnapshot(t.Context())
	if err != nil {
		t.Fatal(err)
	}

	if terminal.Dead != 9 || terminal.UnresolvedDead != 1 {
		t.Fatalf("terminal snapshot = %#v, want 9 retained dead and 1 unresolved", terminal)
	}

	if terminal.OldestDeadAge < 2*time.Hour || active.OldestRetryAge != 0 {
		t.Fatalf("snapshots = %#v / %#v, want retained dead age and no dead rows in active backlog", active, terminal)
	}

	runtime := &Runtime{store: repo, logger: slog.Default()}
	runtime.refreshBacklogIfDue(t.Context(), time.Now())
	assertTerminalBacklog(t, runtime, 9, 1, runtime.backlog.OldestDeadAge)

	if runtime.Diagnostics().OldestDeadAge < 2*time.Hour {
		t.Fatal("runtime lost retained dead age after resolution")
	}
}

func seedDeadResolutionRows(t *testing.T, db *statedb.DB) {
	t.Helper()

	now := time.Now()

	statedbtest.Exec(t, db, `
		WITH RECURSIVE series(value) AS (SELECT 1 UNION ALL SELECT value + 1 FROM series WHERE value < 9)
		INSERT INTO iris_webhook_inbox (
			scope, id, message_id, ordering_key, payload, status, attempts, terminal_at, terminal_reason,
			available_at, created_at, updated_at
		)
		SELECT 'chatbotgo', value, 'message:resolution-' || value, 'room', '{}', 'manual_review', 6,
		       ?1, 'synthetic permanent failure', ?2, ?2, ?2
		FROM series`, now.Add(-2*time.Hour).UnixMilli(), now.UnixMilli())
	statedbtest.Exec(t, db, `INSERT INTO chatbot_webhook_inbox_metadata (inbox_id, last_error)
		SELECT id, terminal_reason FROM iris_webhook_inbox`)
	statedbtest.Exec(t, db, `
		WITH RECURSIVE series(value) AS (SELECT 1 UNION ALL SELECT value + 1 FROM series WHERE value < 9)
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope, client_request_id,
			reply_text, storage_text, input_tokens, output_tokens, total_tokens,
			cached_input_tokens, reasoning_output_tokens, model, state, terminal_at, created_at
		)
		SELECT 'message:resolution-' || value, 'user', 'room', '', 0, 'request-' || value,
		       'synthetic retained reply ' || value, 'synthetic storage', 10, 20, 30, 0, 0, 'test-model',
		       CASE WHEN value = 3 THEN 'blocked' ELSE 'staged' END,
		       CASE WHEN value = 3 THEN ?1 END, ?2
		FROM series`, now.Add(-time.Hour).UnixMilli(), now.UnixMilli())
}

func forbidDeadResolutionRewrites(t *testing.T, db *statedb.DB) {
	t.Helper()

	for _, table := range []string{"iris_webhook_inbox", "chatbot_webhook_inbox_metadata", "question_reply_outbox"} {
		statedbtest.Exec(t, db, `CREATE TRIGGER forbid_rewrite_`+table+` BEFORE UPDATE ON `+table+`
BEGIN
	SELECT RAISE(ABORT, 'resolution rewrote `+table+`');
END`)
	}
}

func readDeadResolutionRows(t *testing.T, db *statedb.DB) string {
	t.Helper()

	return querySnapshot(t, db, deadResolutionInboxSnapshotSQL) + querySnapshot(t, db, deadResolutionOutboxSnapshotSQL)
}

func readDeadResolutionEvidence(t *testing.T, db *statedb.DB) string {
	t.Helper()

	inbox := maskedSnapshot(t, db, func(row map[string]any) []string {
		if id, ok := row["id"].(int64); ok && id <= 8 {
			return []string{"resolved_at", "resolved_by", "resolution_disposition"}
		}

		return nil
	}, deadResolutionInboxSnapshotSQL)

	outbox := maskedSnapshot(t, db, func(row map[string]any) []string {
		if row["canonical_message_id"] != "message:resolution-9" {
			return []string{"state", "terminal_at"}
		}

		return nil
	}, deadResolutionOutboxSnapshotSQL)

	return inbox + outbox
}
