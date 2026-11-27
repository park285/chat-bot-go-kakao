package session

import (
	"errors"
	"testing"

	"github.com/ncruces/go-sqlite3"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestStateMetadataRepoThreadResolutionUsesImplicitReplyThenPrefersExplicit(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("binding-provenance")

	root := owner.metadata("root", "", 1)
	if err := repo.Upsert(ctx, &root); err != nil {
		t.Fatalf("Upsert(root) error = %v", err)
	}

	binding := owner.binding("thread-implicit", root.SessionID)
	statedbtest.Exec(t, db, seedBindingSQL, binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID)

	implicit, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, binding.ThreadID)
	if err != nil || implicit.Metadata.SessionID != root.SessionID || implicit.Source != ThreadResolutionImplicitReply {
		t.Fatalf("ResolveThread(implicit) = %#v, %v, want implicit session %q", implicit, err, root.SessionID)
	}

	created, err := repo.BindThread(ctx, binding)
	if err != nil || !created {
		t.Fatalf("BindThread(explicit upgrade) = %v, %v, want true/nil", created, err)
	}

	resolved, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, binding.ThreadID)
	if err != nil || resolved.Metadata.SessionID != root.SessionID || resolved.Source != ThreadResolutionDurableBinding {
		t.Fatalf("ResolveThread(explicit) = %#v, %v, want durable session %q", resolved, err, root.SessionID)
	}
}

func TestSessionMetadataThreadUpdateIsRejected(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("thread-update")

	metadata := owner.metadata("session", "origin-thread", 1)
	if err := repo.Upsert(ctx, &metadata); err != nil {
		t.Fatalf("Upsert(metadata) error = %v", err)
	}

	_, err := db.Writer().ExecContext(ctx, `UPDATE session_metadata SET thread_id = ?1 WHERE session_id = ?2`, "alias-thread", metadata.SessionID)
	if !errors.Is(err, sqlite3.CONSTRAINT_TRIGGER) {
		t.Fatalf("thread_id update error = %v, want the immutability trigger to reject it", err)
	}

	var origin string

	if err := db.Reader().QueryRowContext(ctx, `SELECT thread_id FROM session_metadata WHERE session_id = ?1`, metadata.SessionID).Scan(&origin); err != nil {
		t.Fatalf("read metadata origin: %v", err)
	}

	if origin != "origin-thread" {
		t.Fatalf("metadata origin = %q, want immutable origin-thread", origin)
	}

	if _, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, "alias-thread"); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("ResolveThread(alias-thread) error = %v, want ErrMetadataNotFound after a rejected update", err)
	}
}

func TestStateMetadataRepoThreadResolutionDoesNotCrossUserOwner(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("cross-user")

	root := owner.metadata("root", "origin-thread", 1)
	if err := repo.Upsert(ctx, &root); err != nil {
		t.Fatalf("Upsert(root) error = %v", err)
	}

	binding := owner.binding("reply-thread", root.SessionID)
	statedbtest.Exec(t, db, seedBindingSQL, binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID)

	if _, err := repo.ResolveThread(ctx, owner.roomID, owner.userID+"-other", binding.ThreadID); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("ResolveThread(other user) error = %v, want not found", err)
	}
}
