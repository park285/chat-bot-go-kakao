package dbmigrate_test

import (
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

func TestSessionBindingProvenanceMigrationSeparatesImplicitAndExplicitAliases(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)
	ctx := t.Context()

	beforeProvenance, afterProvenance := splitManifestAtBindingProvenance(t)

	for _, name := range beforeProvenance {
		raw, err := migrations.FS.ReadFile(name)
		if err != nil {
			t.Fatalf("read migration %s: %v", name, err)
		}

		if _, err := db.Exec(ctx, string(raw)); err != nil {
			t.Fatalf("apply migration %s: %v", name, err)
		}
	}

	if _, err := db.Exec(ctx, `
		INSERT INTO session_metadata (session_id, room_id, user_id, seq)
		VALUES ('session-provenance', 'room-provenance', 'user-provenance', 1)
	`); err != nil {
		t.Fatalf("seed provenance session: %v", err)
	}

	if _, err := db.Exec(ctx, `SELECT bind_session_thread($1, $2, $3, $4)`,
		"room-provenance", "user-provenance", "thread-provenance", "session-provenance",
	); err != nil {
		t.Fatalf("seed pre-0032 binding: %v", err)
	}

	if _, err := db.Exec(ctx, readMigrationSQL(t, "0032_session_binding_provenance.sql")); err != nil {
		t.Fatalf("apply 0032 migration: %v", err)
	}

	assertThreadBindingKind(t, db, "thread-provenance", "implicit_reply")

	var promoted bool

	if err := db.QueryRow(ctx, `SELECT bind_explicit_session_thread($1, $2, $3, $4)`,
		"room-provenance", "user-provenance", "thread-provenance", "session-provenance",
	).Scan(&promoted); err != nil {
		t.Fatalf("promote explicit alias: %v", err)
	}

	if !promoted {
		t.Fatal("bind_explicit_session_thread() = false, want true for implicit promotion")
	}

	assertThreadBindingKind(t, db, "thread-provenance", "explicit_load")

	if _, err := db.Exec(ctx, readMigrationSQL(t, "0032_session_binding_provenance.sql")); err != nil {
		t.Fatalf("reapply 0032 migration: %v", err)
	}

	for _, name := range afterProvenance {
		if name == inboxCutoverMigration {
			baselineBeforeInboxCutover(t, db)
		}

		if _, err := db.Exec(ctx, readMigrationSQL(t, name)); err != nil {
			t.Fatalf("apply migration %s: %v", name, err)
		}
	}

	if err := dbmigrate.VerifyRequiredSchema(ctx, pool); err != nil {
		t.Fatalf("VerifyRequiredSchema() after 0032 reapply error = %v", err)
	}
}

func TestExactThreadMetadataReplacesLegacyImplicitAlias(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)
	ctx := t.Context()

	if err := dbmigrate.Apply(ctx, pool); err != nil {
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

	if err := dbmigrate.Apply(ctx, pool); err != nil {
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

func assertThreadBindingKind(t *testing.T, db *pgxpool.Pool, threadID, want string) {
	t.Helper()

	var got string

	if err := db.QueryRow(t.Context(), `
		SELECT binding_kind
		FROM session_thread_bindings
		WHERE room_id = 'room-provenance'
		  AND user_id = 'user-provenance'
		  AND thread_id = $1
	`, threadID).Scan(&got); err != nil {
		t.Fatalf("read binding kind for %s: %v", threadID, err)
	}

	if got != want {
		t.Fatalf("binding kind for %s = %q, want %q", threadID, got, want)
	}
}

func splitManifestAtBindingProvenance(t *testing.T) ([]string, []string) {
	t.Helper()

	names, err := dbmigrate.Manifest()
	if err != nil {
		t.Fatalf("Manifest() error = %v", err)
	}

	for index, name := range names {
		if name == "0032_session_binding_provenance.sql" {
			return names[:index], names[index+1:]
		}
	}

	t.Fatal("0032_session_binding_provenance.sql missing from manifest")

	return nil, nil
}
