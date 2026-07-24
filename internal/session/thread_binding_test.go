package session

import (
	"context"
	"errors"
	"fmt"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgconn"
)

func TestPGMetadataRepoThreadResolutionPrefersExactMetadataThenBinding(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("resolve")
	cleanupThreadBindingOwner(t, pool, owner)

	exact := owner.metadata("exact", "thread-exact", 1)
	root := owner.metadata("root", "", 2)

	for _, metadata := range []*SessionMetadata{&exact, &root} {
		if err := repo.Upsert(ctx, metadata); err != nil {
			t.Fatalf("Upsert(%s) error = %v", metadata.SessionID, err)
		}
	}

	if _, err := repo.BindThread(ctx, owner.binding("thread-alias", root.SessionID)); err != nil {
		t.Fatalf("BindThread(alias) error = %v", err)
	}

	alias, resolveErr := repo.ResolveThread(ctx, owner.roomID, owner.userID, "thread-alias")
	if resolveErr != nil {
		t.Fatalf("ResolveThread(alias) error = %v", resolveErr)
	}

	if alias.Metadata.SessionID != root.SessionID || alias.Source != ThreadResolutionDurableBinding {
		t.Fatalf("alias resolution = %#v, want durable root %q", alias, root.SessionID)
	}

	if _, err := pool.Exec(ctx, `
		INSERT INTO session_thread_bindings (room_id, user_id, thread_id, session_id)
		VALUES ($1, $2, $3, $4)`,
		owner.roomID, owner.userID, exact.ThreadID, root.SessionID,
	); err != nil {
		t.Fatalf("seed shadowed binding: %v", err)
	}

	exactResolution, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, exact.ThreadID)
	if err != nil {
		t.Fatalf("ResolveThread(exact) error = %v", err)
	}

	if exactResolution.Metadata.SessionID != exact.SessionID || exactResolution.Source != ThreadResolutionExactMetadata {
		t.Fatalf("exact resolution = %#v, want exact session %q", exactResolution, exact.SessionID)
	}
}

func TestPGMetadataRepoThreadBindingIsImmutableAndCompensatable(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("immutable")
	cleanupThreadBindingOwner(t, pool, owner)

	first := owner.metadata("first", "", 1)
	second := owner.metadata("second", "", 2)

	for _, metadata := range []*SessionMetadata{&first, &second} {
		if err := repo.Upsert(ctx, metadata); err != nil {
			t.Fatalf("Upsert(%s) error = %v", metadata.SessionID, err)
		}
	}

	binding := owner.binding("thread-shared", first.SessionID)
	created, err := repo.BindThread(ctx, binding)

	if err != nil || !created {
		t.Fatalf("first BindThread() = %v, %v, want true/nil", created, err)
	}

	created, err = repo.BindThread(ctx, binding)
	if err != nil || created {
		t.Fatalf("duplicate BindThread() = %v, %v, want false/nil", created, err)
	}

	if _, err = repo.BindThread(ctx, owner.binding(binding.ThreadID, second.SessionID)); !errors.Is(err, ErrThreadBindingConflict) {
		t.Fatalf("conflicting BindThread() error = %v, want %v", err, ErrThreadBindingConflict)
	}

	if err := repo.DeleteThreadBinding(ctx, binding); err != nil {
		t.Fatalf("DeleteThreadBinding() error = %v", err)
	}

	if _, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, binding.ThreadID); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("ResolveThread(compensated) error = %v, want not found", err)
	}
}

func TestPGMetadataRepoThreadBindingOwnerIsolationAndCascade(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	firstOwner := newThreadBindingOwner("isolation-a")
	secondOwner := newThreadBindingOwner("isolation-b")

	cleanupThreadBindingOwner(t, pool, firstOwner)
	cleanupThreadBindingOwner(t, pool, secondOwner)

	first := firstOwner.metadata("root", "", 1)
	second := secondOwner.metadata("root", "", 1)

	for _, metadata := range []*SessionMetadata{&first, &second} {
		if err := repo.Upsert(ctx, metadata); err != nil {
			t.Fatalf("Upsert(%s) error = %v", metadata.SessionID, err)
		}
	}

	for _, fixture := range []struct {
		owner threadBindingOwner
		sid   string
	}{{firstOwner, first.SessionID}, {secondOwner, second.SessionID}} {
		if _, err := repo.BindThread(ctx, fixture.owner.binding("same-thread", fixture.sid)); err != nil {
			t.Fatalf("BindThread(%s) error = %v", fixture.owner.roomID, err)
		}

		resolved, err := repo.ResolveThread(ctx, fixture.owner.roomID, fixture.owner.userID, "same-thread")
		if err != nil || resolved.Metadata.SessionID != fixture.sid {
			t.Fatalf("ResolveThread(%s) = %#v, %v", fixture.owner.roomID, resolved, err)
		}
	}

	if err := repo.Delete(ctx, first.SessionID); err != nil {
		t.Fatalf("Delete(first session) error = %v", err)
	}

	if _, err := repo.ResolveThread(ctx, firstOwner.roomID, firstOwner.userID, "same-thread"); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("ResolveThread(after cascade) error = %v, want not found", err)
	}

	if resolved, err := repo.ResolveThread(ctx, secondOwner.roomID, secondOwner.userID, "same-thread"); err != nil || resolved.Metadata.SessionID != second.SessionID {
		t.Fatalf("other owner resolution changed: %#v, %v", resolved, err)
	}
}

func TestPGMetadataRepoThreadBindingCapacityEvictsOldestBinding(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("capacity")
	cleanupThreadBindingOwner(t, pool, owner)

	root := owner.metadata("root", "", 1)
	if err := repo.Upsert(ctx, &root); err != nil {
		t.Fatalf("Upsert(root) error = %v", err)
	}

	for index := range sessionIndexMaxEntries {
		if _, err := repo.BindThread(ctx, owner.binding(fmt.Sprintf("thread-%03d", index), root.SessionID)); err != nil {
			t.Fatalf("BindThread(%d) error = %v", index, err)
		}
	}

	if created, err := repo.BindThread(ctx, owner.binding("thread-over-cap", root.SessionID)); err != nil || !created {
		t.Fatalf("over-cap BindThread() = %v, %v, want true/nil", created, err)
	}

	var bindingCount int

	if err := pool.QueryRow(ctx, `SELECT count(*) FROM session_thread_bindings WHERE room_id = $1 AND user_id = $2`,
		owner.roomID, owner.userID,
	).Scan(&bindingCount); err != nil {
		t.Fatalf("count bindings: %v", err)
	}

	if bindingCount != sessionIndexMaxEntries {
		t.Fatalf("binding count = %d, want %d", bindingCount, sessionIndexMaxEntries)
	}

	if _, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, "thread-000"); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("evicted thread resolution error = %v, want %v", err, ErrMetadataNotFound)
	}

	if resolved, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, "thread-over-cap"); err != nil || resolved.Metadata.SessionID != root.SessionID {
		t.Fatalf("over-cap thread resolution = %#v, %v", resolved, err)
	}

	if err := repo.Delete(ctx, root.SessionID); err != nil {
		t.Fatalf("Delete(root) error = %v", err)
	}

	replacement := owner.metadata("replacement", "", 2)
	if err := repo.Upsert(ctx, &replacement); err != nil {
		t.Fatalf("Upsert(replacement) error = %v", err)
	}

	if created, err := repo.BindThread(ctx, owner.binding("thread-after-cascade", replacement.SessionID)); err != nil || !created {
		t.Fatalf("BindThread(after cascade) = %v, %v, want true/nil", created, err)
	}
}

func TestPGMetadataRepoConcurrentDuplicateThreadBindingCreatesOneRow(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("concurrent-binding")
	cleanupThreadBindingOwner(t, pool, owner)

	root := owner.metadata("root", "", 1)
	if err := repo.Upsert(ctx, &root); err != nil {
		t.Fatalf("Upsert(root) error = %v", err)
	}

	const workers = 16

	var createdCount atomic.Int32

	errorsByWorker := make(chan error, workers)

	var wait sync.WaitGroup

	for range workers {
		wait.Go(func() {
			created, err := repo.BindThread(ctx, owner.binding("thread-concurrent", root.SessionID))
			if err != nil {
				errorsByWorker <- err

				return
			}

			if created {
				createdCount.Add(1)
			}
		})
	}

	wait.Wait()
	close(errorsByWorker)

	for err := range errorsByWorker {
		t.Fatalf("concurrent BindThread() error = %v", err)
	}

	if createdCount.Load() != 1 {
		t.Fatalf("created rows = %d, want 1", createdCount.Load())
	}
}

func TestPGMetadataRepoConcurrentExactThreadInsertAllowsOneOwner(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("concurrent-exact")
	cleanupThreadBindingOwner(t, pool, owner)

	results := make(chan error, 2)

	var wait sync.WaitGroup

	for index := range 2 {
		wait.Go(func() {
			metadata := owner.metadata(fmt.Sprintf("exact-%d", index), "same-exact-thread", index+1)
			results <- repo.Upsert(ctx, &metadata)
		})
	}

	wait.Wait()
	close(results)

	successes, conflicts := 0, 0

	for err := range results {
		switch {
		case err == nil:
			successes++
		case IsThreadBindingPermanentError(err):
			conflicts++
		default:
			t.Fatalf("concurrent exact Upsert() error = %v", err)
		}
	}

	if successes != 1 || conflicts != 1 {
		t.Fatalf("concurrent exact results success=%d conflict=%d, want 1/1", successes, conflicts)
	}
}

func TestSessionMetadataLegacyThreadUpdateCreatesAliasWithoutChangingOrigin(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("legacy-update")
	cleanupThreadBindingOwner(t, pool, owner)

	metadata := owner.metadata("session", "origin-thread", 1)
	if err := repo.Upsert(ctx, &metadata); err != nil {
		t.Fatalf("Upsert(metadata) error = %v", err)
	}

	if _, err := pool.Exec(ctx, `UPDATE session_metadata SET thread_id = $1 WHERE session_id = $2`, "alias-thread", metadata.SessionID); err != nil {
		t.Fatalf("legacy metadata update error = %v", err)
	}

	var origin string

	if err := pool.QueryRow(ctx, `SELECT thread_id FROM session_metadata WHERE session_id = $1`, metadata.SessionID).Scan(&origin); err != nil {
		t.Fatalf("read metadata origin: %v", err)
	}

	if origin != "origin-thread" {
		t.Fatalf("metadata origin = %q, want immutable origin-thread", origin)
	}

	resolved, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, "alias-thread")
	if err != nil || resolved.Metadata.SessionID != metadata.SessionID || resolved.Source != ThreadResolutionDurableBinding {
		t.Fatalf("legacy alias resolution = %#v, %v", resolved, err)
	}
}

func TestPGMetadataRepoThreadBindingRejectsDeletingOwner(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("deleting")
	cleanupThreadBindingOwner(t, pool, owner)

	metadata := owner.metadata("session", "", 1)
	if err := repo.Upsert(ctx, &metadata); err != nil {
		t.Fatalf("Upsert(metadata) error = %v", err)
	}

	if _, err := pool.Exec(ctx, `INSERT INTO session_deletion_tombstones (session_id, state) VALUES ($1, 'deleting')`, metadata.SessionID); err != nil {
		t.Fatalf("insert deletion tombstone: %v", err)
	}

	if _, err := repo.BindThread(ctx, owner.binding("thread-deleting", metadata.SessionID)); !errors.Is(err, ErrThreadBindingOwnerUnavailable) {
		t.Fatalf("BindThread(deleting owner) error = %v, want %v", err, ErrThreadBindingOwnerUnavailable)
	}
}

func TestIsThreadBindingPermanentErrorRecognizesDatabaseSQLStates(t *testing.T) {
	for _, code := range []string{threadBindingConflictSQLState, threadBindingOwnerSQLState} {
		if !IsThreadBindingPermanentError(fmt.Errorf("wrapped: %w", &pgconn.PgError{Code: code})) {
			t.Fatalf("SQLSTATE %s was not classified permanent", code)
		}
	}

	if IsThreadBindingPermanentError(&pgconn.PgError{Code: "40001"}) {
		t.Fatal("serialization failure classified permanent")
	}

	if got := ThreadBindingSQLState(fmt.Errorf("wrapped: %w", &pgconn.PgError{Code: threadBindingConflictSQLState})); got != threadBindingConflictSQLState {
		t.Fatalf("ThreadBindingSQLState(pg error) = %q, want %q", got, threadBindingConflictSQLState)
	}

	if got := ThreadBindingSQLState(errors.New("plain failure")); got != "" {
		t.Fatalf("ThreadBindingSQLState(plain error) = %q, want empty", got)
	}
}

type threadBindingOwner struct {
	roomID string
	userID string
	stamp  string
}

func newThreadBindingOwner(name string) threadBindingOwner {
	stamp := time.Now().UTC().Format("20060102150405.000000000")

	return threadBindingOwner{
		roomID: "room-thread-binding-" + name + "-" + stamp,
		userID: "user-thread-binding-" + name,
		stamp:  stamp,
	}
}

func (owner threadBindingOwner) metadata(suffix, threadID string, seq int) SessionMetadata {
	return SessionMetadata{
		SessionID: "session-thread-binding-" + suffix + "-" + owner.stamp,
		RoomID:    owner.roomID, UserID: owner.userID, ThreadID: threadID, Seq: seq,
	}
}

func (owner threadBindingOwner) binding(threadID, sessionID string) ThreadBinding {
	return ThreadBinding{
		RoomID: owner.roomID, UserID: owner.userID, ThreadID: threadID, SessionID: sessionID,
	}
}

func cleanupThreadBindingOwner(t *testing.T, pool interface {
	Exec(context.Context, string, ...any) (pgconn.CommandTag, error)
}, owner threadBindingOwner,
) {
	t.Helper()

	cleanupCtx := context.WithoutCancel(t.Context())
	t.Cleanup(func() {
		_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_deletion_tombstones WHERE session_id IN (
			SELECT session_id FROM session_metadata WHERE room_id = $1 AND user_id = $2
		)`, owner.roomID, owner.userID)
		_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, owner.roomID, owner.userID)
		_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_sequence_counters WHERE room_id = $1 AND user_id = $2`, owner.roomID, owner.userID)
	})
}
