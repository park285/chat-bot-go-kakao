package webhookinbox

import (
	"context"
	"log/slog"
	"os"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

const resolutionBatchIDs = "{1,2,3,4,5,6,7,8}"

func TestResolveWebhookInboxDeadPreservesEvidenceAndIsIdempotent(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)

	beforeEvidence := readDeadResolutionEvidence(t, db)
	beforeBlocked := readDeadResolutionBlockedRow(t, db)
	tx := beginDeadResolution(t, db)
	setDeadResolutionInputs(t, tx, new("{8,7,6,5,4,3,2,1}"), new(" \tkapu\n"))
	execDeadResolutionSetup(t, tx, readDeadResolutionSQL(t))

	if err := tx.Commit(t.Context()); err != nil {
		t.Fatal(err)
	}

	if beforeEvidence != readDeadResolutionEvidence(t, db) {
		t.Fatal("resolution changed inbox evidence, reply contents, identity or unrelated rows")
	}

	if beforeBlocked != readDeadResolutionBlockedRow(t, db) {
		t.Fatal("resolution changed an already blocked outbox row")
	}

	var resolved, blocked int

	if err := db.QueryRow(t.Context(), `SELECT count(*) FROM iris_webhook_inbox JOIN chatbot_webhook_inbox_metadata ON inbox_id = id
		WHERE id BETWEEN 1 AND 8 AND status = 'manual_review' AND resolved_at IS NOT NULL
		AND resolved_by = 'kapu' AND resolution_disposition = 'closed_without_replay'`).Scan(&resolved); err != nil {
		t.Fatal(err)
	}

	if err := db.QueryRow(t.Context(), `SELECT count(*) FROM question_reply_outbox
		WHERE canonical_message_id <> 'message:resolution-9' AND state = 'blocked'
		AND terminal_at IS NOT NULL AND delivered_at IS NULL`).Scan(&blocked); err != nil {
		t.Fatal(err)
	}

	if resolved != 8 || blocked != 8 {
		t.Fatalf("resolution counts = %d/%d, want 8 resolved and 8 blocked", resolved, blocked)
	}

	assertResolvedBacklogSnapshots(t, repo)

	beforeRepeat := readDeadResolutionRows(t, db)

	tx = beginDeadResolution(t, db)
	setDeadResolutionInputs(t, tx, new(resolutionBatchIDs), new("kapu"))
	execDeadResolutionSetup(t, tx, readDeadResolutionSQL(t))

	if err := tx.Commit(t.Context()); err != nil {
		t.Fatal(err)
	}

	if beforeRepeat != readDeadResolutionRows(t, db) {
		t.Fatal("same-operator resolution rewrote row versions or audit metadata")
	}
}

func TestResolveWebhookInboxDeadPreservesCompletedAtRetention(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)
	execDeadResolutionSetup(t, db, `UPDATE iris_webhook_inbox SET terminal_at = now() - interval '8 days' WHERE id IN (1,2)`)

	tx := beginDeadResolution(t, db)
	setDeadResolutionInputs(t, tx, new(resolutionBatchIDs), new("kapu"))
	execDeadResolutionSetup(t, tx, readDeadResolutionSQL(t))

	if err := tx.Commit(t.Context()); err != nil {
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

func seedDeadResolutionRows(t *testing.T, db *pgxpool.Pool) {
	t.Helper()

	execDeadResolutionSetup(t, db, `
		INSERT INTO iris_webhook_inbox (scope, id, message_id, ordering_key, payload, status, attempts, terminal_at, terminal_reason)
		SELECT 'chatbotgo', value, 'message:resolution-' || value, 'room', '{}', 'manual_review', 6,
		       now() - interval '2 hours', 'synthetic permanent failure'
		FROM generate_series(1,9) AS value;
 INSERT INTO chatbot_webhook_inbox_metadata (inbox_id, last_error)
 SELECT id, terminal_reason FROM iris_webhook_inbox;
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope, client_request_id,
			reply_text, storage_text, input_tokens, output_tokens, total_tokens,
			cached_input_tokens, reasoning_output_tokens, model, state, terminal_at
		)
		SELECT 'message:resolution-' || value, 'user', 'room', '', 0, 'request-' || value,
		       'synthetic retained reply ' || value, 'synthetic storage', 10, 20, 30, 0, 0, 'test-model',
		       CASE WHEN value = 3 THEN 'blocked' ELSE 'staged' END,
		       CASE WHEN value = 3 THEN now() - interval '1 hour' ELSE NULL END
		FROM generate_series(1,9) AS value`)
}

func readDeadResolutionSQL(t *testing.T) string {
	t.Helper()

	raw, err := os.ReadFile("../../../scripts/db/maintenance/resolve-webhook-inbox-dead.sql")
	if err != nil {
		t.Fatal(err)
	}

	return string(raw)
}

type resolutionExecer interface {
	Exec(context.Context, string, ...any) (pgconn.CommandTag, error)
}

func execDeadResolutionSetup(t *testing.T, db resolutionExecer, query string) {
	t.Helper()

	if _, err := db.Exec(t.Context(), query); err != nil {
		t.Fatalf("execute resolution test statement: %v", err)
	}
}

func beginDeadResolution(t *testing.T, db *pgxpool.Pool) pgx.Tx {
	t.Helper()

	tx, err := db.Begin(t.Context())
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { rollbackDeadResolution(t, tx) })

	return tx
}

func rollbackDeadResolution(t *testing.T, tx pgx.Tx) {
	t.Helper()

	if err := pgxdb.Rollback(t.Context(), tx); err != nil {
		t.Errorf("rollback resolution transaction: %v", err)
	}
}

func setDeadResolutionInputs(t *testing.T, tx pgx.Tx, ids, operator *string) {
	t.Helper()

	for name, value := range map[string]*string{
		"chatbotgo.dead_resolution_ids": ids, "chatbotgo.dead_resolution_operator": operator,
	} {
		if value == nil {
			continue
		}

		if _, err := tx.Exec(t.Context(), `SELECT set_config($1, $2, true)`, name, *value); err != nil {
			t.Fatal(err)
		}
	}
}

func readDeadResolutionRows(t *testing.T, db dbtest.Querier) [2]string {
	t.Helper()

	var snapshot [2]string

	if err := db.QueryRow(t.Context(), `
		SELECT (SELECT jsonb_agg(to_jsonb(inbox) || to_jsonb(metadata) || jsonb_build_object('version', inbox.xmin::text, 'tuple', inbox.ctid::text, 'metadata_version', metadata.xmin::text, 'metadata_tuple', metadata.ctid::text)
		                        ORDER BY id)::text FROM iris_webhook_inbox AS inbox JOIN chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id),
		       (SELECT jsonb_agg(to_jsonb(outbox) || jsonb_build_object('version', xmin::text, 'tuple', ctid::text)
		                        ORDER BY canonical_message_id)::text FROM question_reply_outbox AS outbox)
	`).Scan(&snapshot[0], &snapshot[1]); err != nil {
		t.Fatal(err)
	}

	return snapshot
}

func readDeadResolutionEvidence(t *testing.T, db dbtest.Querier) [2]string {
	t.Helper()

	var snapshot [2]string

	if err := db.QueryRow(t.Context(), `
		SELECT (SELECT jsonb_agg(CASE WHEN id <= 8
		           THEN (to_jsonb(inbox) || to_jsonb(metadata)) - ARRAY['resolved_at', 'resolved_by', 'resolution_disposition']
		           ELSE to_jsonb(inbox) || to_jsonb(metadata) END ORDER BY id)::text FROM iris_webhook_inbox AS inbox JOIN chatbot_webhook_inbox_metadata AS metadata ON metadata.inbox_id = inbox.id),
		       (SELECT jsonb_agg(CASE WHEN canonical_message_id <> 'message:resolution-9'
		           THEN to_jsonb(outbox) - ARRAY['state', 'terminal_at']
		           ELSE to_jsonb(outbox) END ORDER BY canonical_message_id)::text FROM question_reply_outbox AS outbox)
	`).Scan(&snapshot[0], &snapshot[1]); err != nil {
		t.Fatal(err)
	}

	return snapshot
}

func readDeadResolutionBlockedRow(t *testing.T, db dbtest.Querier) string {
	t.Helper()

	var row string

	if err := db.QueryRow(t.Context(), `SELECT
		(to_jsonb(outbox) || jsonb_build_object('version', xmin::text, 'tuple', ctid::text))::text
		FROM question_reply_outbox AS outbox WHERE canonical_message_id = 'message:resolution-3'`).Scan(&row); err != nil {
		t.Fatal(err)
	}

	return row
}
