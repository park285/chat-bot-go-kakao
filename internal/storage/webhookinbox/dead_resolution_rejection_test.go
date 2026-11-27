package webhookinbox

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const (
	invalidResolutionIDs  = "positive IDs"
	invalidResolutionRows = "preconditions"
)

func TestResolveWebhookInboxDeadRejectsUnsafeInputWithoutChanges(t *testing.T) {
	t.Parallel()

	_, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)

	before := readDeadResolutionRows(t, db)

	for _, test := range []struct {
		name, operator, want string
		ids                  []int64
	}{
		{name: "missing IDs", operator: deadResolutionOperator, want: invalidResolutionIDs},
		{name: "zero ID", ids: []int64{1, 0}, operator: deadResolutionOperator, want: invalidResolutionIDs},
		{name: "negative ID", ids: []int64{1, -2}, operator: deadResolutionOperator, want: invalidResolutionIDs},
		{name: "duplicate IDs", ids: []int64{1, 2, 1}, operator: deadResolutionOperator, want: "unique"},
		{name: "oversized batch", ids: []int64{1, 2, 3, 4, 5, 6, 7, 8, 9}, operator: deadResolutionOperator, want: invalidResolutionIDs},
		{name: "missing operator", ids: deadResolutionBatch(), want: "operator"},
		{name: "blank operator", ids: deadResolutionBatch(), operator: " \t\n\r\f\v", want: "operator"},
		{name: "long operator", ids: deadResolutionBatch(), operator: strings.Repeat("k", 129), want: "operator"},
		{name: "missing inbox", ids: []int64{1, 2, 3, 4, 5, 6, 7, 99}, operator: deadResolutionOperator, want: "every inbox row"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			if _, err := ResolveDead(t.Context(), db, test.ids, test.operator); err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("ResolveDead() error = %v, want %s", err, test.want)
			}

			if before != readDeadResolutionRows(t, db) {
				t.Fatal("rejected batch changed rows")
			}
		})
	}
}

func TestResolveWebhookInboxDeadRejectsUnsafeRowsWithoutChanges(t *testing.T) {
	t.Parallel()

	for _, test := range []struct{ name, setup string }{
		{name: "nondead inbox", setup: `UPDATE iris_webhook_inbox SET status = 'pending', terminal_at = NULL, terminal_reason = NULL WHERE id = 8`},
		{name: "missing outbox", setup: `DELETE FROM question_reply_outbox WHERE canonical_message_id = 'message:resolution-8'`},
		{name: "delivered outbox", setup: `UPDATE question_reply_outbox SET state = 'delivered', delivered_at = 1 WHERE canonical_message_id = 'message:resolution-8'`},
		{name: "finalized outbox", setup: `UPDATE question_reply_outbox SET state = 'finalized', delivered_at = 1, terminal_at = 1 WHERE canonical_message_id = 'message:resolution-8'`},
		{name: "canceled outbox", setup: `UPDATE question_reply_outbox SET state = 'canceled', terminal_at = 1 WHERE canonical_message_id = 'message:resolution-8'`},
		{name: "artifact outbox", setup: `UPDATE question_reply_outbox SET artifact_format = 'html', artifact_file_name = 'reply.html', artifact_content_type = 'text/html', artifact_content = CAST('content' AS BLOB) WHERE canonical_message_id = 'message:resolution-8'`},
		{name: "different operator", setup: `UPDATE chatbot_webhook_inbox_metadata SET resolved_at = 1, resolved_by = 'other', resolution_disposition = 'closed_without_replay' WHERE inbox_id = 3`},
		{name: "resolved staged outbox", setup: `UPDATE chatbot_webhook_inbox_metadata SET resolved_at = 1, resolved_by = 'kapu', resolution_disposition = 'closed_without_replay' WHERE inbox_id = 8`},
		{name: "malformed blocked outbox", setup: uncheckedSetup(`UPDATE question_reply_outbox SET terminal_at = NULL WHERE canonical_message_id = 'message:resolution-3'`)},
		{name: "partial metadata", setup: uncheckedSetup(`UPDATE chatbot_webhook_inbox_metadata SET resolved_at = 1 WHERE inbox_id = 8`)},
		{name: "different disposition", setup: uncheckedSetup(`UPDATE chatbot_webhook_inbox_metadata SET resolved_at = 1, resolved_by = 'kapu', resolution_disposition = 'replayed' WHERE inbox_id = 3`)},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			assertResolutionFailsWithoutChanges(t, test.setup, invalidResolutionRows)
		})
	}
}

func TestResolveWebhookInboxDeadRollsBackChangesOnCountOrPostconditionFailure(t *testing.T) {
	t.Parallel()

	for _, test := range []struct{ name, setup, want string }{
		{
			name: "outbox count mismatch",
			setup: `CREATE TRIGGER test_resolution BEFORE UPDATE ON question_reply_outbox
				WHEN NEW.canonical_message_id = 'message:resolution-8' BEGIN SELECT RAISE(IGNORE); END`,
			want: "outbox update count mismatch",
		},
		{
			name: "inbox count mismatch after outbox update",
			setup: `CREATE TRIGGER test_resolution BEFORE UPDATE ON chatbot_webhook_inbox_metadata
				WHEN NEW.inbox_id = 8 BEGIN SELECT RAISE(IGNORE); END`,
			want: "inbox update count mismatch",
		},
		{
			name: "outbox evidence changed",
			setup: `CREATE TRIGGER test_resolution AFTER UPDATE OF state ON question_reply_outbox
				BEGIN UPDATE question_reply_outbox SET reply_text = 'unexpected replacement'
				WHERE canonical_message_id = NEW.canonical_message_id; END`,
			want: "postconditions failed",
		},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			assertResolutionFailsWithoutChanges(t, test.setup, test.want)
		})
	}
}

func assertResolutionFailsWithoutChanges(t *testing.T, setup, want string) {
	t.Helper()

	_, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)
	statedbtest.Exec(t, db, setup)

	before := readDeadResolutionRows(t, db)

	if _, err := ResolveDead(t.Context(), db, deadResolutionBatch(), deadResolutionOperator); err == nil || !strings.Contains(err.Error(), want) {
		t.Fatalf("ResolveDead() error = %v, want %s", err, want)
	}

	if before != readDeadResolutionRows(t, db) {
		t.Fatal("failed resolution left partial inbox/outbox updates")
	}
}

func uncheckedSetup(statement string) string {
	return "PRAGMA ignore_check_constraints = ON; " + statement + "; PRAGMA ignore_check_constraints = OFF"
}
