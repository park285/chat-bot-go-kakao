package dbmigrate_test

import (
	"database/sql"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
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

	if _, err := db.ExecContext(ctx, readMigrationSQL(t, "0032_session_binding_provenance.sql")); err != nil {
		t.Fatalf("reapply 0032 migration: %v", err)
	}

	if err := dbmigrate.VerifyRequiredSchema(ctx, db); err != nil {
		t.Fatalf("VerifyRequiredSchema() after repair error = %v", err)
	}
}

func TestSessionThreadBindingMigrationBackfillsRetainedOutbox(t *testing.T) {
	db := setupThreadBindingBackfillDatabase(t)

	if _, err := db.ExecContext(t.Context(), readMigrationSQL(t, "0030_session_thread_bindings.sql")); err != nil {
		t.Fatalf("apply 0030 migration: %v", err)
	}

	assertBackfilledThreadSession(t, db, "thread-backfill", "session-backfill")
	assertBackfilledThreadSession(t, db, "thread-ambiguous", "session-backfill")
	assertNoBackfilledThread(t, db, "thread-exact")
	assertNoBackfilledThread(t, db, "thread-tomb")

	var boundAtMatchesOutbox bool

	if err := db.QueryRowContext(t.Context(), `
		SELECT binding.created_at = outbox.created_at
		FROM session_thread_bindings AS binding
		JOIN question_reply_outbox AS outbox
		  ON outbox.canonical_message_id = 'message:backfill'
		WHERE binding.room_id = 'room-backfill'
		  AND binding.user_id = 'user-backfill'
		  AND binding.thread_id = 'thread-backfill'
	`).Scan(&boundAtMatchesOutbox); err != nil {
		t.Fatalf("read backfilled bound_at: %v", err)
	}

	if !boundAtMatchesOutbox {
		t.Fatal("backfilled binding created_at does not match outbox first-seen created_at")
	}
}

func TestSessionThreadBindingMigrationReapplyPreservesLiveBindings(t *testing.T) {
	db := setupThreadBindingBackfillDatabase(t)
	ctx := t.Context()

	if _, err := db.ExecContext(ctx, readMigrationSQL(t, "0030_session_thread_bindings.sql")); err != nil {
		t.Fatalf("apply 0030 migration: %v", err)
	}

	if _, err := db.ExecContext(ctx, `
		DELETE FROM session_thread_bindings
		WHERE room_id = 'room-backfill' AND user_id = 'user-backfill' AND thread_id = 'thread-backfill';
		INSERT INTO session_thread_bindings (room_id, user_id, thread_id, session_id)
		VALUES ('room-backfill', 'user-backfill', 'thread-backfill', 'session-stale');
	`); err != nil {
		t.Fatalf("simulate diverged live binding: %v", err)
	}

	if _, err := db.ExecContext(ctx, readMigrationSQL(t, "0030_session_thread_bindings.sql")); err != nil {
		t.Fatalf("reapply 0030 migration over diverged binding: %v", err)
	}

	assertBackfilledThreadSession(t, db, "thread-backfill", "session-stale")
}

func TestSessionThreadBindingMigrationBackfillKeepsNewestPerOwnerCap(t *testing.T) {
	db := setupThreadBindingBackfillDatabase(t)
	ctx := t.Context()

	if _, err := db.ExecContext(ctx, `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		VALUES ('session-cap', 'room-cap', 'user-cap', 1);
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text,
			input_tokens, output_tokens, total_tokens, cached_input_tokens,
			reasoning_output_tokens, model, active_session_id, state, created_at
		)
		SELECT 'message:cap-' || lpad(gs::text, 3, '0'), 'user-cap', 'room-cap',
		       'thread-cap-' || lpad(gs::text, 3, '0'), 2,
		       'request-cap-' || lpad(gs::text, 3, '0'), 'retained answer', '',
		       0, 0, 0, 0, 0, '', 'session-cap', 'staged',
		       now() - make_interval(mins => 300 - gs)
		FROM generate_series(0, 209) AS gs;
	`); err != nil {
		t.Fatalf("seed over-cap retained outbox: %v", err)
	}

	if _, err := db.ExecContext(ctx, readMigrationSQL(t, "0030_session_thread_bindings.sql")); err != nil {
		t.Fatalf("apply 0030 migration with over-cap owner: %v", err)
	}

	var bindingCount int

	if err := db.QueryRowContext(ctx, `
		SELECT count(thread_id)
		FROM session_thread_bindings
		WHERE room_id = 'room-cap' AND user_id = 'user-cap'
	`).Scan(&bindingCount); err != nil {
		t.Fatalf("count cap owner bindings: %v", err)
	}

	if bindingCount != 200 {
		t.Fatalf("cap owner binding count = %d, want 200", bindingCount)
	}

	for _, threadID := range []string{"thread-cap-000", "thread-cap-009"} {
		var evictedCount int

		if err := db.QueryRowContext(ctx, `
			SELECT count(thread_id)
			FROM session_thread_bindings
			WHERE room_id = 'room-cap' AND user_id = 'user-cap' AND thread_id = $1
		`, threadID).Scan(&evictedCount); err != nil {
			t.Fatalf("count evicted thread %s: %v", threadID, err)
		}

		if evictedCount != 0 {
			t.Fatalf("oldest thread %s survived over-cap backfill", threadID)
		}
	}

	for _, threadID := range []string{"thread-cap-010", "thread-cap-209"} {
		var sessionID string

		if err := db.QueryRowContext(ctx, `
			SELECT session_id
			FROM session_thread_bindings
			WHERE room_id = 'room-cap' AND user_id = 'user-cap' AND thread_id = $1
		`, threadID).Scan(&sessionID); err != nil {
			t.Fatalf("read surviving thread %s: %v", threadID, err)
		}

		if sessionID != "session-cap" {
			t.Fatalf("surviving thread %s session = %q, want session-cap", threadID, sessionID)
		}
	}
}

func setupThreadBindingBackfillDatabase(t *testing.T) *sql.DB {
	t.Helper()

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
		VALUES ('session-backfill', 'room-backfill', 'user-backfill', 1),
		       ('session-stale', 'room-backfill', 'user-backfill', 2),
		       ('session-tomb', 'room-backfill', 'user-backfill', 4);
		INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq)
		VALUES ('session-exact', 'room-backfill', 'user-backfill', 'thread-exact', 3);
		INSERT INTO session_deletion_tombstones (session_id, state)
		VALUES ('session-tomb', 'deleted');
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text,
			input_tokens, output_tokens, total_tokens, cached_input_tokens,
			reasoning_output_tokens, model, active_session_id, state, created_at
		) VALUES
		(
			'message:backfill', 'user-backfill', 'room-backfill', 'thread-backfill', 2,
			'request-backfill', 'retained answer', '',
			0, 0, 0, 0, 0, '', 'session-backfill', 'staged', now() - interval '4 minutes'
		),
		(
			'message:exact-stale', 'user-backfill', 'room-backfill', 'thread-exact', 2,
			'request-exact-stale', 'stale exact answer', '',
			0, 0, 0, 0, 0, '', 'session-stale', 'staged', now() - interval '3 minutes'
		),
		(
			'message:ambiguous-first', 'user-backfill', 'room-backfill', 'thread-ambiguous', 2,
			'request-ambiguous-first', 'first retained answer', '',
			0, 0, 0, 0, 0, '', 'session-backfill', 'staged', now() - interval '2 minutes'
		),
		(
			'message:ambiguous-later', 'user-backfill', 'room-backfill', 'thread-ambiguous', 2,
			'request-ambiguous-later', 'later retained answer', '',
			0, 0, 0, 0, 0, '', 'session-stale', 'staged', now() - interval '1 minute'
		),
		(
			'message:tomb', 'user-backfill', 'room-backfill', 'thread-tomb', 2,
			'request-tomb', 'tombstoned answer', '',
			0, 0, 0, 0, 0, '', 'session-tomb', 'staged', now() - interval '90 seconds'
		);
	`); err != nil {
		t.Fatalf("seed retained outbox: %v", err)
	}

	return db
}

func assertBackfilledThreadSession(t *testing.T, db *sql.DB, threadID, wantSessionID string) {
	t.Helper()

	var sessionID string

	if err := db.QueryRowContext(t.Context(), `
		SELECT session_id
		FROM session_thread_bindings
		WHERE room_id = 'room-backfill'
		  AND user_id = 'user-backfill'
		  AND thread_id = $1
	`, threadID).Scan(&sessionID); err != nil {
		t.Fatalf("read backfilled binding for %s: %v", threadID, err)
	}

	if sessionID != wantSessionID {
		t.Fatalf("backfilled session for %s = %q, want %q", threadID, sessionID, wantSessionID)
	}
}

func assertNoBackfilledThread(t *testing.T, db *sql.DB, threadID string) {
	t.Helper()

	var bindingCount int

	if err := db.QueryRowContext(t.Context(), `
		SELECT count(thread_id)
		FROM session_thread_bindings
		WHERE room_id = 'room-backfill'
		  AND user_id = 'user-backfill'
		  AND thread_id = $1
	`, threadID).Scan(&bindingCount); err != nil {
		t.Fatalf("count bindings for %s: %v", threadID, err)
	}

	if bindingCount != 0 {
		t.Fatalf("binding count for %s = %d, want 0", threadID, bindingCount)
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
