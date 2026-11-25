package dbmigrate_test

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestExactThreadMetadataReplacesLegacyImplicitAlias(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)
	ctx := t.Context()

	if err := dbmigrate.Apply(ctx, pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(ctx, `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		VALUES ('session-legacy', 'room-replace', 'user-replace', 1);
		SELECT bind_session_thread('room-replace', 'user-replace', 'thread-replace', 'session-legacy');
		INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq)
		VALUES ('session-exact', 'room-replace', 'user-replace', 'thread-replace', 2);
	`); err != nil {
		t.Fatalf("replace implicit alias with exact metadata: %v", err)
	}

	var implicitCount int

	if err := db.QueryRow(ctx, `
		SELECT count(*)
		FROM session_thread_bindings
		WHERE room_id = 'room-replace'
		  AND user_id = 'user-replace'
		  AND thread_id = 'thread-replace'
	`).Scan(&implicitCount); err != nil {
		t.Fatalf("count replaced implicit alias: %v", err)
	}

	if implicitCount != 0 {
		t.Fatalf("implicit aliases after exact metadata insert = %d, want 0", implicitCount)
	}
}

func TestExplicitBindingReplacesImplicitAliasForAnotherSession(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)
	ctx := t.Context()

	if err := dbmigrate.Apply(ctx, pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(ctx, `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		VALUES ('session-implicit', 'room-replace', 'user-replace', 1),
		       ('session-explicit', 'room-replace', 'user-replace', 2);
		SELECT bind_session_thread('room-replace', 'user-replace', 'thread-replace', 'session-implicit');
	`); err != nil {
		t.Fatalf("seed implicit alias: %v", err)
	}

	var created bool

	if err := db.QueryRow(ctx, `SELECT bind_explicit_session_thread($1, $2, $3, $4)`,
		"room-replace", "user-replace", "thread-replace", "session-explicit",
	).Scan(&created); err != nil {
		t.Fatalf("replace implicit alias: %v", err)
	}

	if !created {
		t.Fatal("bind_explicit_session_thread() = false, want true for implicit replacement")
	}

	var sessionID, bindingKind string

	if err := db.QueryRow(ctx, `
		SELECT session_id, binding_kind
		FROM session_thread_bindings
		WHERE room_id = 'room-replace'
		  AND user_id = 'user-replace'
		  AND thread_id = 'thread-replace'
	`).Scan(&sessionID, &bindingKind); err != nil {
		t.Fatalf("read replaced binding: %v", err)
	}

	if sessionID != "session-explicit" || bindingKind != "explicit_load" {
		t.Fatalf("replaced binding = session:%q kind:%q, want session-explicit/explicit_load", sessionID, bindingKind)
	}
}
