package webhookinbox

import (
	"errors"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgconn"
)

const (
	invalidResolutionIDs  = "positive bigint IDs"
	invalidResolutionRows = "preconditions"
)

type deadResolutionRejectionCase struct {
	name, setup, want string
	ids, operator     *string
}

func deadResolutionRejectionCases() []deadResolutionRejectionCase {
	return []deadResolutionRejectionCase{
		{name: "missing IDs", operator: new("kapu"), want: invalidResolutionIDs},
		{name: "empty IDs", ids: new(""), operator: new("kapu"), want: invalidResolutionIDs},
		{name: "empty array", ids: new("{}"), operator: new("kapu"), want: invalidResolutionIDs},
		{name: "invalid IDs", ids: new("{1,nope}"), operator: new("kapu"), want: invalidResolutionIDs},
		{name: "null ID", ids: new("{1,NULL}"), operator: new("kapu"), want: invalidResolutionIDs},
		{name: "zero ID", ids: new("{1,0}"), operator: new("kapu"), want: invalidResolutionIDs},
		{name: "negative ID", ids: new("{1,-2}"), operator: new("kapu"), want: invalidResolutionIDs},
		{name: "nested array", ids: new("{{1,2}}"), operator: new("kapu"), want: invalidResolutionIDs},
		{name: "bigint overflow", ids: new("{1,9223372036854775808}"), operator: new("kapu"), want: "out of range"},
		{name: "duplicate IDs", ids: new("{1,2,1}"), operator: new("kapu"), want: "unique"},
		{name: "oversized batch", ids: new("{1,2,3,4,5,6,7,8,9}"), operator: new("kapu"), want: invalidResolutionIDs},
		{name: "missing operator", ids: new(resolutionBatchIDs), want: "operator"},
		{name: "blank operator", ids: new(resolutionBatchIDs), operator: new(" \t\n\r\f\v"), want: "operator"},
		{name: "long operator", ids: new(resolutionBatchIDs), operator: new(strings.Repeat("k", 129)), want: "operator"},
		{name: "missing inbox", ids: new("{1,2,3,4,5,6,7,99}"), operator: new("kapu"), want: "every inbox row"},
		{name: "nondead inbox", setup: `UPDATE iris_webhook_inbox SET status = 'pending', terminal_at = NULL, terminal_reason = NULL WHERE id = 8`, want: invalidResolutionRows},
		{name: "missing outbox", setup: `DELETE FROM question_reply_outbox WHERE canonical_message_id = 'message:resolution-8'`, want: invalidResolutionRows},
		{name: "delivered outbox", setup: `UPDATE question_reply_outbox SET state = 'delivered', delivered_at = now() WHERE canonical_message_id = 'message:resolution-8'`, want: invalidResolutionRows},
		{name: "finalized outbox", setup: `UPDATE question_reply_outbox SET state = 'finalized', delivered_at = now(), terminal_at = now() WHERE canonical_message_id = 'message:resolution-8'`, want: invalidResolutionRows},
		{name: "canceled outbox", setup: `UPDATE question_reply_outbox SET state = 'canceled', terminal_at = now() WHERE canonical_message_id = 'message:resolution-8'`, want: invalidResolutionRows},
		{name: "artifact outbox", setup: `UPDATE question_reply_outbox SET artifact_format = 'html', artifact_file_name = 'reply.html', artifact_content_type = 'text/html', artifact_content = 'content'::bytea WHERE canonical_message_id = 'message:resolution-8'`, want: invalidResolutionRows},
		{name: "null artifact field", setup: `ALTER TABLE question_reply_outbox ALTER COLUMN artifact_format DROP NOT NULL; UPDATE question_reply_outbox SET artifact_format = NULL WHERE canonical_message_id = 'message:resolution-8'`, want: invalidResolutionRows},
		{name: "different operator", setup: `UPDATE chatbot_webhook_inbox_metadata SET resolved_at = now(), resolved_by = 'other', resolution_disposition = 'closed_without_replay' WHERE inbox_id = 3`, want: invalidResolutionRows},
		{name: "resolved staged outbox", setup: `UPDATE chatbot_webhook_inbox_metadata SET resolved_at = now(), resolved_by = 'kapu', resolution_disposition = 'closed_without_replay' WHERE inbox_id = 8`, want: invalidResolutionRows},
		{name: "malformed blocked outbox", setup: `ALTER TABLE question_reply_outbox DROP CONSTRAINT question_reply_outbox_terminal_time_consistent; UPDATE question_reply_outbox SET terminal_at = NULL WHERE canonical_message_id = 'message:resolution-3'`, want: invalidResolutionRows},
		{name: "partial metadata", setup: `ALTER TABLE chatbot_webhook_inbox_metadata DROP CONSTRAINT chatbot_inbox_resolution_consistent; UPDATE chatbot_webhook_inbox_metadata SET resolved_at = now() WHERE inbox_id = 8`, want: invalidResolutionRows},
		{name: "different disposition", setup: `ALTER TABLE chatbot_webhook_inbox_metadata DROP CONSTRAINT chatbot_inbox_resolution_consistent; UPDATE chatbot_webhook_inbox_metadata SET resolved_at = now(), resolved_by = 'kapu', resolution_disposition = 'replayed' WHERE inbox_id = 3`, want: invalidResolutionRows},
	}
}

func TestResolveWebhookInboxDeadRejectsUnsafeBatchWithoutChanges(t *testing.T) {
	_, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)

	query := readDeadResolutionSQL(t)
	before := readDeadResolutionRows(t, db)

	for _, test := range deadResolutionRejectionCases() {
		t.Run(test.name, func(t *testing.T) {
			tx := beginDeadResolution(t, db)
			ids, operator := test.ids, test.operator

			if test.setup != "" {
				execDeadResolutionSetup(t, tx, test.setup)

				ids, operator = new(resolutionBatchIDs), new("kapu")
			}

			setDeadResolutionInputs(t, tx, ids, operator)

			if _, err := tx.Exec(t.Context(), query); err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("resolve error = %v, want %s", err, test.want)
			}

			rollbackDeadResolution(t, tx)

			if before != readDeadResolutionRows(t, db) {
				t.Fatal("rejected batch changed rows or row versions")
			}
		})
	}
}

func TestResolveWebhookInboxDeadRollsBackChangesOnCountOrPostconditionFailure(t *testing.T) {
	_, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)

	before := readDeadResolutionRows(t, db)
	query := readDeadResolutionSQL(t)

	for _, test := range []struct {
		name, setup, want string
	}{
		{
			name: "outbox count mismatch",
			setup: `CREATE FUNCTION test_resolution_trigger() RETURNS trigger LANGUAGE plpgsql AS $fn$
				BEGIN IF NEW.canonical_message_id = 'message:resolution-8' THEN RETURN NULL; END IF; RETURN NEW; END $fn$;
				CREATE TRIGGER test_resolution BEFORE UPDATE ON question_reply_outbox FOR EACH ROW EXECUTE FUNCTION test_resolution_trigger()`,
			want: "outbox update count mismatch",
		},
		{
			name: "inbox count mismatch after outbox update",
			setup: `CREATE FUNCTION test_resolution_trigger() RETURNS trigger LANGUAGE plpgsql AS $fn$
				BEGIN IF NEW.inbox_id = 8 THEN RETURN NULL; END IF; RETURN NEW; END $fn$;
				CREATE TRIGGER test_resolution BEFORE UPDATE ON chatbot_webhook_inbox_metadata FOR EACH ROW EXECUTE FUNCTION test_resolution_trigger()`,
			want: "inbox update count mismatch",
		},
		{
			name: "outbox evidence changed",
			setup: `CREATE FUNCTION test_resolution_trigger() RETURNS trigger LANGUAGE plpgsql AS $fn$
				BEGIN NEW.reply_text := 'unexpected replacement'; RETURN NEW; END $fn$;
				CREATE TRIGGER test_resolution BEFORE UPDATE ON question_reply_outbox FOR EACH ROW EXECUTE FUNCTION test_resolution_trigger()`,
			want: "postconditions failed",
		},
	} {
		t.Run(test.name, func(t *testing.T) {
			tx := beginDeadResolution(t, db)
			execDeadResolutionSetup(t, tx, test.setup)
			setDeadResolutionInputs(t, tx, new(resolutionBatchIDs), new("kapu"))

			if _, err := tx.Exec(t.Context(), query); err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("resolve error = %v, want %s", err, test.want)
			}

			rollbackDeadResolution(t, tx)

			if before != readDeadResolutionRows(t, db) {
				t.Fatal("failed resolution left partial inbox/outbox updates")
			}
		})
	}
}

func TestResolveWebhookInboxDeadLocksEveryInboxAndOutboxRow(t *testing.T) {
	_, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)

	before := readDeadResolutionRows(t, db)
	query := readDeadResolutionSQL(t)

	for _, test := range []struct{ name, lock string }{
		{name: "inbox", lock: `SELECT id FROM iris_webhook_inbox WHERE id = 8 FOR UPDATE`},
		{name: "outbox", lock: `SELECT canonical_message_id FROM question_reply_outbox WHERE canonical_message_id = 'message:resolution-8' FOR UPDATE`},
	} {
		t.Run(test.name, func(t *testing.T) {
			holder := beginDeadResolution(t, db)
			execDeadResolutionSetup(t, holder, test.lock)

			tx := beginDeadResolution(t, db)
			setDeadResolutionInputs(t, tx, new(resolutionBatchIDs), new("kapu"))
			execDeadResolutionSetup(t, tx, `SET LOCAL lock_timeout = '100ms'`)

			_, err := tx.Exec(t.Context(), query)

			pgErr, ok := errors.AsType[*pgconn.PgError](err)
			if !ok || pgErr.Code != "55P03" {
				t.Fatalf("resolve blocked by %s error = %v, want lock_not_available", test.name, err)
			}

			rollbackDeadResolution(t, tx)
			rollbackDeadResolution(t, holder)

			if before != readDeadResolutionRows(t, db) {
				t.Fatal("lock timeout left partial resolution updates")
			}
		})
	}
}

func TestResolveWebhookInboxDeadExplicitRollbackPreservesRows(t *testing.T) {
	t.Parallel()

	_, db := newTestRepository(t)
	seedDeadResolutionRows(t, db)

	before := readDeadResolutionRows(t, db)
	tx := beginDeadResolution(t, db)
	setDeadResolutionInputs(t, tx, new(resolutionBatchIDs), new("kapu"))
	execDeadResolutionSetup(t, tx, readDeadResolutionSQL(t))
	rollbackDeadResolution(t, tx)

	if before != readDeadResolutionRows(t, db) {
		t.Fatal("explicit rollback retained resolution changes")
	}
}
