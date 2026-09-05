package session

import (
	"errors"
	"testing"
)

func TestPGMetadataRepoThreadResolutionUsesImplicitReplyThenPrefersExplicit(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("binding-provenance")
	cleanupThreadBindingOwner(t, pool, owner)

	root := owner.metadata("root", "", 1)
	if err := repo.Upsert(ctx, &root); err != nil {
		t.Fatalf("Upsert(root) error = %v", err)
	}

	binding := owner.binding("thread-implicit", root.SessionID)
	if _, err := pool.Exec(ctx, `
		INSERT INTO session_thread_bindings (room_id, user_id, thread_id, session_id)
		VALUES ($1, $2, $3, $4)`,
		binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID,
	); err != nil {
		t.Fatalf("seed implicit binding: %v", err)
	}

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

func TestSessionMetadataLegacyThreadUpdateKeepsOriginAndRestoresViaImplicitAlias(t *testing.T) {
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
	if err != nil || resolved.Metadata.SessionID != metadata.SessionID || resolved.Source != ThreadResolutionImplicitReply {
		t.Fatalf("legacy implicit alias resolution = %#v, %v, want implicit session %q", resolved, err, metadata.SessionID)
	}

	exact, err := repo.ResolveThread(ctx, owner.roomID, owner.userID, "origin-thread")
	if err != nil || exact.Metadata.SessionID != metadata.SessionID || exact.Source != ThreadResolutionExactMetadata {
		t.Fatalf("origin exact resolution = %#v, %v, want exact session %q", exact, err, metadata.SessionID)
	}
}

func TestPGMetadataRepoThreadResolutionDoesNotCrossUserOwner(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()
	owner := newThreadBindingOwner("cross-user")
	cleanupThreadBindingOwner(t, pool, owner)

	root := owner.metadata("root", "origin-thread", 1)
	if err := repo.Upsert(ctx, &root); err != nil {
		t.Fatalf("Upsert(root) error = %v", err)
	}

	binding := owner.binding("reply-thread", root.SessionID)
	if _, err := pool.Exec(ctx, `
		INSERT INTO session_thread_bindings (room_id, user_id, thread_id, session_id)
		VALUES ($1, $2, $3, $4)`,
		binding.RoomID, binding.UserID, binding.ThreadID, binding.SessionID,
	); err != nil {
		t.Fatalf("seed implicit binding: %v", err)
	}

	if _, err := repo.ResolveThread(ctx, owner.roomID, owner.userID+"-other", binding.ThreadID); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("ResolveThread(other user) error = %v, want not found", err)
	}
}
