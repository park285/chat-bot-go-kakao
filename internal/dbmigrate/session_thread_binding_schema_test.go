package dbmigrate_test

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

func TestSessionThreadBindingMigrationRepairsOwnedSchemaObjects(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())
	ctx := t.Context()

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.ExecContext(ctx, `
		DROP TRIGGER question_reply_outbox_thread_binding ON question_reply_outbox;
		ALTER TABLE session_thread_bindings DROP CONSTRAINT session_thread_bindings_owner_fkey;
	`); err != nil {
		t.Fatalf("damage binding schema: %v", err)
	}

	if err := dbmigrate.VerifyRequiredSchema(ctx, db); err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want drift failure")
	}

	if _, err := db.ExecContext(ctx, readMigrationSQL(t, "0030_session_thread_bindings.sql")); err != nil {
		t.Fatalf("reapply 0030 migration: %v", err)
	}

	if err := dbmigrate.VerifyRequiredSchema(ctx, db); err != nil {
		t.Fatalf("VerifyRequiredSchema() after repair error = %v", err)
	}
}

func TestSessionThreadBindingMigrationBackfillsRetainedOutbox(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())
	ctx := t.Context()

	for _, name := range migrationNamesBeforeThreadBinding(t) {
		raw, err := migrations.FS.ReadFile(name)
		if err != nil {
			t.Fatalf("read migration %s: %v", name, err)
		}

		if _, err := db.ExecContext(ctx, string(raw)); err != nil {
			t.Fatalf("apply migration %s: %v", name, err)
		}
	}

	if _, err := db.ExecContext(ctx, `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		VALUES ('session-backfill', 'room-backfill', 'user-backfill', 1);
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text,
			input_tokens, output_tokens, total_tokens, cached_input_tokens,
			reasoning_output_tokens, model, active_session_id, state
		) VALUES (
			'message:backfill', 'user-backfill', 'room-backfill', 'thread-backfill', 2,
			'request-backfill', 'retained answer', '',
			0, 0, 0, 0, 0, '', 'session-backfill', 'staged'
		);
	`); err != nil {
		t.Fatalf("seed retained outbox: %v", err)
	}

	if _, err := db.ExecContext(ctx, readMigrationSQL(t, "0030_session_thread_bindings.sql")); err != nil {
		t.Fatalf("apply 0030 migration: %v", err)
	}

	var sessionID string

	if err := db.QueryRowContext(ctx, `
		SELECT session_id
		FROM session_thread_bindings
		WHERE room_id = 'room-backfill'
		  AND user_id = 'user-backfill'
		  AND thread_id = 'thread-backfill'
	`).Scan(&sessionID); err != nil {
		t.Fatalf("read backfilled binding: %v", err)
	}

	if sessionID != "session-backfill" {
		t.Fatalf("backfilled session = %q, want session-backfill", sessionID)
	}
}

func migrationNamesBeforeThreadBinding(t *testing.T) []string {
	t.Helper()

	names, err := dbmigrate.Manifest()
	if err != nil {
		t.Fatalf("Manifest() error = %v", err)
	}

	for index, name := range names {
		if name == "0030_session_thread_bindings.sql" {
			return names[:index]
		}
	}

	t.Fatal("0030_session_thread_bindings.sql missing from manifest")

	return nil
}
