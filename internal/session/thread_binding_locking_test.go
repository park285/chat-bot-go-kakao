package session

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
)

func TestLegacyMetadataThreadUpdateDoesNotWaitOnBindingOwnerLock(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	owner := newThreadBindingOwner("legacy-lock")
	cleanupThreadBindingOwner(t, pool, owner)

	metadata := owner.metadata("session", "origin-thread", 1)
	if err := repo.Upsert(t.Context(), &metadata); err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}

	lockConn, err := pool.Acquire(t.Context())
	if err != nil {
		t.Fatalf("Acquire() error = %v", err)
	}

	t.Cleanup(lockConn.Release)

	lockTx, err := lockConn.Begin(t.Context())
	if err != nil {
		t.Fatalf("Begin() error = %v", err)
	}

	t.Cleanup(func() {
		if err := lockTx.Rollback(context.WithoutCancel(t.Context())); err != nil && !errors.Is(err, pgx.ErrTxClosed) {
			t.Errorf("Rollback() error = %v", err)
		}
	})

	if _, err := lockTx.Exec(t.Context(), `
		SELECT pg_advisory_xact_lock(
			hashtextextended('session-thread-owner:' || $1 || chr(31) || $2, 0)
		)
	`, owner.roomID, owner.userID); err != nil {
		t.Fatalf("acquire owner lock: %v", err)
	}

	updateCtx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	_, updateErr := pool.Exec(updateCtx, `
		UPDATE session_metadata
		SET thread_id = 'legacy-alias'
		WHERE session_id = $1
	`, metadata.SessionID)

	pgErr, ok := errors.AsType[*pgconn.PgError](updateErr)
	if !ok || pgErr.Code != "55P03" {
		t.Fatalf("legacy update error = %v, want lock_not_available", updateErr)
	}
}
