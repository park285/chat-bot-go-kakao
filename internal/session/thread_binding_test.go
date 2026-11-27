package session

import (
	"errors"
	"fmt"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestStateMetadataRepoThreadResolutionPrefersExactMetadataThenBinding(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("resolve")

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

	statedbtest.Exec(t, db, seedBindingSQL, owner.roomID, owner.userID, exact.ThreadID, root.SessionID)

	exactResolution, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, exact.ThreadID)
	if err != nil {
		t.Fatalf("ResolveThread(exact) error = %v", err)
	}

	if exactResolution.Metadata.SessionID != exact.SessionID || exactResolution.Source != ThreadResolutionExactMetadata {
		t.Fatalf("exact resolution = %#v, want exact session %q", exactResolution, exact.SessionID)
	}
}

func TestStateMetadataRepoThreadBindingIsImmutable(t *testing.T) {
	repo, _ := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("immutable")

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

	resolved, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, binding.ThreadID)
	if err != nil || resolved.Metadata.SessionID != first.SessionID {
		t.Fatalf("ResolveThread after conflict = %+v, %v", resolved, err)
	}
}

func TestStateMetadataRepoThreadBindingOwnerIsolationAndCascade(t *testing.T) {
	repo, _ := setupMetadataRepo(t)
	ctx := t.Context()
	firstOwner := newThreadBindingOwner("isolation-a")
	secondOwner := newThreadBindingOwner("isolation-b")

	secondOwner.roomID = firstOwner.roomID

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
			t.Fatalf("BindThread(%s) error = %v", fixture.owner.userID, err)
		}

		resolved, err := repo.ResolveThread(ctx, fixture.owner.roomID, fixture.owner.userID, "same-thread")
		if err != nil || resolved.Metadata.SessionID != fixture.sid {
			t.Fatalf("ResolveThread(%s) = %#v, %v", fixture.owner.userID, resolved, err)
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

func TestStateMetadataRepoThreadBindingCapacityEvictsOldestBinding(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("capacity")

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

	bindingCount := countRows(t, db, `SELECT count(*) FROM session_thread_bindings WHERE room_id = ?1 AND user_id = ?2`, owner.roomID, owner.userID)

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

func TestStateMetadataRepoConcurrentDuplicateThreadBindingCreatesOneRow(t *testing.T) {
	repo, _ := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("concurrent-binding")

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

func TestStateMetadataRepoConcurrentExactThreadInsertAllowsOneOwner(t *testing.T) {
	repo, _ := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("concurrent-exact")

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

func TestStateMetadataRepoThreadBindingRejectsDeletingOwner(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("deleting")

	metadata := owner.metadata("session", "", 1)
	if err := repo.Upsert(ctx, &metadata); err != nil {
		t.Fatalf("Upsert(metadata) error = %v", err)
	}

	statedbtest.Exec(t, db, `INSERT INTO session_deletion_tombstones (session_id, state, deleted_at) VALUES (?1, 'deleting', 0)`, metadata.SessionID)

	if _, err := repo.BindThread(ctx, owner.binding("thread-deleting", metadata.SessionID)); !errors.Is(err, ErrThreadBindingOwnerUnavailable) {
		t.Fatalf("BindThread(deleting owner) error = %v, want %v", err, ErrThreadBindingOwnerUnavailable)
	}
}

func TestThreadBindingErrorsKeepTheirSQLState(t *testing.T) {
	for err, code := range map[error]string{
		ErrThreadBindingConflict:         threadBindingConflictSQLState,
		ErrThreadBindingOwnerUnavailable: threadBindingOwnerSQLState,
	} {
		wrapped := fmt.Errorf("wrapped: %w", err)
		if !IsThreadBindingPermanentError(wrapped) || ThreadBindingSQLState(wrapped) != code {
			t.Fatalf("%v: permanent=%v state=%q, want permanent %s", err, IsThreadBindingPermanentError(wrapped), ThreadBindingSQLState(wrapped), code)
		}
	}

	if IsThreadBindingPermanentError(errors.New("busy")) || ThreadBindingSQLState(errors.New("plain failure")) != "" {
		t.Fatal("plain failure classified as a thread binding outcome")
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

const seedBindingSQL = `INSERT INTO session_thread_bindings (room_id, user_id, thread_id, session_id, created_at)
VALUES (?1, ?2, ?3, ?4, 0)`
