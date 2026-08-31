package dbmigrate_test

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

const firstBudgetedMentionMigration = "0036_mention_inbox_terminal_failure.sql"

func TestMentionConstraintMigrationsValidateRepresentativeDatasetWithinStatementBudget(t *testing.T) {
	db := setupBeforeMentionConstraintMigrations(t)
	seedRepresentativeMentionRows(t, db, 20_000)

	ctx, cancel := context.WithTimeoutCause(t.Context(), 4*time.Minute, errors.New("migration statement budget exhausted"))
	defer cancel()

	for _, name := range []string{
		firstBudgetedMentionMigration,
		"0037_mention_inbox_source_context.sql",
	} {
		raw, err := migrations.FS.ReadFile(name)
		if err != nil {
			t.Fatalf("read migration %s: %v", name, err)
		}

		if _, err := db.Exec(ctx, string(raw)); err != nil {
			t.Fatalf("apply migration %s: %v", name, err)
		}
	}

	var unvalidated int

	if err := db.QueryRow(t.Context(), `
		SELECT count(*)
		FROM pg_constraint
		WHERE conrelid IN ('mention_digest_claims'::regclass, 'mention_inbox_items'::regclass)
		  AND conname IN (
			'mention_digest_claims_state_valid',
			'mention_digest_claims_state_consistent',
			'mention_inbox_items_resolution_reason_valid',
			'mention_inbox_items_state_consistent',
			'mention_inbox_items_source_thread_scope_valid',
			'mention_inbox_items_source_thread_context_valid'
		  )
		  AND NOT convalidated`).Scan(&unvalidated); err != nil {
		t.Fatalf("count unvalidated constraints: %v", err)
	}

	if unvalidated != 0 {
		t.Fatalf("unvalidated constraints = %d, want 0", unvalidated)
	}
}

func TestMentionConstraintMigrationFailsWithinLockBudgetWhenBlocked(t *testing.T) {
	db := setupBeforeMentionConstraintMigrations(t)

	raw, err := migrations.FS.ReadFile(firstBudgetedMentionMigration)
	if err != nil {
		t.Fatal(err)
	}

	holder, err := db.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin blocker transaction: %v", err)
	}

	t.Cleanup(func() {
		if rollbackErr := holder.Rollback(context.WithoutCancel(t.Context())); rollbackErr != nil &&
			!errors.Is(rollbackErr, pgx.ErrTxClosed) {
			t.Errorf("rollback blocker transaction: %v", rollbackErr)
		}
	})

	if _, lockErr := holder.Exec(t.Context(), `LOCK TABLE mention_digest_claims IN ACCESS EXCLUSIVE MODE`); lockErr != nil {
		t.Fatalf("lock mention_digest_claims: %v", lockErr)
	}

	conn, err := db.Acquire(t.Context())
	if err != nil {
		t.Fatalf("acquire migration connection: %v", err)
	}
	defer conn.Release()

	if _, timeoutErr := conn.Exec(t.Context(), `SET lock_timeout = '100ms'`); timeoutErr != nil {
		t.Fatalf("set lock timeout: %v", timeoutErr)
	}

	defer func() {
		if _, resetErr := conn.Exec(context.WithoutCancel(t.Context()), `RESET lock_timeout`); resetErr != nil {
			t.Errorf("reset lock timeout: %v", resetErr)
		}
	}()

	started := time.Now()

	_, err = conn.Exec(t.Context(), string(raw))

	elapsed := time.Since(started)

	pgErr, ok := errors.AsType[*pgconn.PgError](err)
	if !ok || pgErr.Code != "55P03" {
		t.Fatalf("blocked migration error = %v, want lock_not_available", err)
	}

	if elapsed >= 2*time.Second {
		t.Fatalf("blocked migration elapsed = %v, want bounded lock failure", elapsed)
	}
}

func setupBeforeMentionConstraintMigrations(t *testing.T) *pgxpool.Pool {
	t.Helper()

	db := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())

	names, err := dbmigrate.Manifest()
	if err != nil {
		t.Fatal(err)
	}

	for _, name := range names {
		if name == firstBudgetedMentionMigration {
			break
		}

		raw, err := migrations.FS.ReadFile(name)
		if err != nil {
			t.Fatalf("read migration %s: %v", name, err)
		}

		if _, err := db.Exec(t.Context(), string(raw)); err != nil {
			t.Fatalf("apply migration %s: %v", name, err)
		}
	}

	return db
}

func seedRepresentativeMentionRows(t *testing.T, db *pgxpool.Pool, count int) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO mention_digest_claims (
			id, room_id, target_user_id, return_message_id, reply_thread_id, returned_at
		)
		SELECT lpad(to_hex(value), 64, '0'), '1', 'target-' || value, value::text, '1', NOW()
		FROM generate_series(1, $1) AS value`, count); err != nil {
		t.Fatalf("seed representative mention claims: %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		INSERT INTO mention_inbox_items (
			room_id, target_user_id, source_message_id, sender_user_id, mentioned_at
		)
		SELECT '1', 'target-' || value, value::text, 'sender', NOW()
		FROM generate_series(1, $1) AS value`, count); err != nil {
		t.Fatalf("seed representative mention items: %v", err)
	}
}
