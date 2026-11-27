package session

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const (
	sessionIndexMaxEntries = 200
	catalogTestRoom        = "room"
	catalogTestUser        = "user"
)

func mustNewSessionID(t *testing.T) string {
	t.Helper()

	id, err := NewSessionID()
	if err != nil {
		t.Fatal(err)
	}

	return id
}

func TestCatalogKeepsSelectedSessionAtCapacityAndDoesNotChangeItsScore(t *testing.T) {
	_, db := setupMetadataRepo(t)
	catalog := NewStateSessionCatalog(db, time.Hour)
	statedbtest.Exec(t, db, `WITH RECURSIVE n(v) AS (SELECT 1 UNION ALL SELECT v + 1 FROM n WHERE v < 205)
INSERT INTO session_metadata(room_id,user_id,session_id,seq,created_at,updated_at) SELECT 'room','user',printf('%026d', v),v,0,0 FROM n`)
	statedbtest.Exec(t, db, `INSERT INTO session_catalog_index(room_id,user_id,session_id,score) SELECT room_id,user_id,session_id,seq FROM session_metadata WHERE seq <> 1`)

	selected := fmt.Sprintf("%026d", 1)
	if err := catalog.setActiveSessionAt(t.Context(), catalogTestRoom, catalogTestUser, selected, time.Unix(1, 0)); err != nil {
		t.Fatal(err)
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, selected); err != nil {
		t.Fatal(err)
	}

	refs, err := catalog.ListSessions(t.Context(), catalogTestRoom, catalogTestUser, 1000)
	if err != nil || len(refs) != sessionIndexMaxEntries {
		t.Fatalf("index size: %d, %v", len(refs), err)
	}

	for i, ref := range refs[:len(refs)-1] {
		if ref.SessionID != fmt.Sprintf("%026d", 205-i) || ref.LastActivity.Unix() != int64(205-i) {
			t.Fatalf("incorrect rank %d: %+v", i, ref)
		}
	}

	if last := refs[len(refs)-1]; last.SessionID != selected || last.LastActivity.Unix() != 1 {
		t.Fatalf("selected member or original score changed: %+v", last)
	}

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != selected {
		t.Fatalf("active after cap repair: %q %v", active, err)
	}

	if refs, err := catalog.ListSessions(t.Context(), catalogTestRoom, catalogTestUser, 1); err != nil || len(refs) != 1 || refs[0].SessionID != fmt.Sprintf("%026d", 205) {
		t.Fatalf("first rank: %+v, %v", refs, err)
	}
}

func TestCatalogOwnerFenceDeletionAndRetry(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	catalog := NewStateSessionCatalog(db, time.Hour)
	ids := []string{mustNewSessionID(t), mustNewSessionID(t)}

	for i, id := range ids {
		if err := repo.Upsert(t.Context(), &SessionMetadata{RoomID: catalogTestRoom, UserID: catalogTestUser, SessionID: id, Seq: i + 1}); err != nil {
			t.Fatal(err)
		}

		if _, err := catalog.CreateSession(t.Context(), catalogTestRoom, catalogTestUser, id); err != nil {
			t.Fatal(err)
		}
	}

	statedbtest.Exec(t, db, `INSERT INTO session_context_parts(session_id,part) VALUES (?1,'applied_exchanges')`, ids[0])

	if err := catalog.DeleteSession(t.Context(), catalogTestRoom, catalogTestUser, ids[0]); err == nil {
		t.Fatal("unprepared deletion succeeded")
	}

	statedbtest.Exec(t, db, `INSERT INTO session_deletion_tombstones(session_id,state,deleted_at) VALUES (?1,'deleting',0)`, ids[0])

	if err := catalog.DeleteSession(t.Context(), "wrong-room", catalogTestUser, ids[0]); err == nil {
		t.Fatal("foreign deletion succeeded")
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, "foreign", ids[0]); !errors.Is(err, errPublicationBlocked) {
		t.Fatalf("foreign publication: %v", err)
	}

	for range 2 {
		if err := catalog.DeleteSession(t.Context(), catalogTestRoom, catalogTestUser, ids[0]); err != nil {
			t.Fatal(err)
		}
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, ids[0]); !errors.Is(err, errPublicationBlocked) {
		t.Fatalf("tombstone allowed republication: %v", err)
	}

	if err := catalog.PinSession(t.Context(), ids[0]); !errors.Is(err, errPublicationBlocked) {
		t.Fatalf("tombstone allowed pin: %v", err)
	}

	assertCatalogDeletionCleanup(t, repo, catalog, ids)
}

func assertCatalogDeletionCleanup(t *testing.T, repo *StateMetadataRepo, catalog *StateSessionCatalog, ids []string) {
	t.Helper()

	if remaining := countRows(t, repo.db, `SELECT count(*) FROM session_context_parts WHERE session_id=?1`, ids[0]); remaining != 0 {
		t.Fatalf("deleted session context count: %d", remaining)
	}

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != ids[1] {
		t.Fatalf("deleting another session changed active: %q, %v", active, err)
	}

	if err := repo.Delete(t.Context(), ids[1]); err != nil {
		t.Fatal(err)
	}

	if refs, err := catalog.ListSessions(t.Context(), catalogTestRoom, catalogTestUser, 10); err != nil || len(refs) != 0 {
		t.Fatalf("orphaned catalog members: %v, %v", refs, err)
	}

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != "" {
		t.Fatalf("dangling active pointer: %q, %v", active, err)
	}
}

func TestCatalogExpiryIsEffectiveBeforeBoundedPruning(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	catalog := NewStateSessionCatalog(db, time.Hour)
	id := mustNewSessionID(t)

	if err := repo.Upsert(t.Context(), &SessionMetadata{SessionID: id, RoomID: catalogTestRoom, UserID: catalogTestUser, Seq: 1, Pinned: true}); err != nil {
		t.Fatal(err)
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, id); err != nil {
		t.Fatal(err)
	}

	expired := time.Now().UnixMilli()
	statedbtest.Exec(t, db, `UPDATE session_catalog_index SET expires_at=?1`, expired)
	statedbtest.Exec(t, db, `UPDATE session_catalog_active SET expires_at=?1`, expired)
	statedbtest.Exec(t, db, `UPDATE session_metadata SET pin_expires_at=?1`, expired)

	if refs, err := catalog.ListSessions(t.Context(), catalogTestRoom, catalogTestUser, 10); err != nil || len(refs) != 0 {
		t.Fatalf("expired index visible: %v, %v", refs, err)
	}

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != "" {
		t.Fatalf("expired pointer visible: %q, %v", active, err)
	}

	if count, err := repo.CountPinned(t.Context(), catalogTestRoom, catalogTestUser); err != nil || count != 0 {
		t.Fatalf("expired pin consumed a slot: %d, %v", count, err)
	}

	for _, want := range []int64{1, 1, 1, 0} {
		err := statedb.Write(t.Context(), db, func(tx *statedb.Tx) error {
			n, err := PruneExpired(t.Context(), tx, 1)
			if err == nil && n != want {
				return fmt.Errorf("pruned %d, want %d", n, want)
			}

			return err
		})
		if err != nil {
			t.Fatal(err)
		}
	}
}

func TestCatalogMutationWaitsForHeldStateWriter(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	catalog := NewStateSessionCatalog(db, time.Hour)
	id := mustNewSessionID(t)

	if err := repo.Upsert(t.Context(), &SessionMetadata{SessionID: id, RoomID: catalogTestRoom, UserID: catalogTestUser, Seq: 1}); err != nil {
		t.Fatal(err)
	}

	release, err := statedbtest.HoldWriter(t.Context(), t, db)
	if err != nil {
		t.Fatal(err)
	}

	for _, attempt := range []func(context.Context) error{
		func(ctx context.Context) error {
			return catalog.SetActiveSession(ctx, catalogTestRoom, catalogTestUser, id)
		},
		func(ctx context.Context) error { return catalog.PinSession(ctx, id) },
		func(ctx context.Context) error { return catalog.UnpinSession(ctx, id) },
		func(ctx context.Context) error {
			return catalog.DeleteSession(ctx, catalogTestRoom, catalogTestUser, id)
		},
		func(ctx context.Context) error {
			return catalog.LoadSession(ctx, ThreadBinding{RoomID: catalogTestRoom, UserID: catalogTestUser, ThreadID: "thread", SessionID: id})
		},
	} {
		ctx, cancel := context.WithTimeout(t.Context(), 100*time.Millisecond)
		err := attempt(ctx)

		cancel()

		if !errors.Is(err, context.DeadlineExceeded) {
			t.Fatalf("mutation behind a held state writer = %v, want deadline exceeded", err)
		}
	}

	release()

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != "" {
		t.Fatalf("canceled publication set active: %q, %v", active, err)
	}

	if _, err := repo.ResolveThread(t.Context(), catalogTestRoom, catalogTestUser, "thread"); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("canceled load bound the thread: %v", err)
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, id); err != nil {
		t.Fatalf("canceled deletion left tombstone: %v", err)
	}
}

func TestAppendTouchCannotReplaceOrReviveActivePointer(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	catalog := NewStateSessionCatalog(db, time.Hour)
	first, second := mustNewSessionID(t), mustNewSessionID(t)

	for i, sid := range []string{first, second} {
		if err := repo.Upsert(t.Context(), &SessionMetadata{SessionID: sid, RoomID: catalogTestRoom, UserID: catalogTestUser, Seq: i + 1}); err != nil {
			t.Fatal(err)
		}
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, first); err != nil {
		t.Fatal(err)
	}

	touch := func(sid string) {
		t.Helper()

		var touched bool

		err := statedb.Write(t.Context(), db, func(tx *statedb.Tx) error {
			allowed, err := memoryv2.TouchSessionCatalog(t.Context(), tx, memoryv2.CatalogTouch{
				RoomID: catalogTestRoom, UserID: catalogTestUser, SessionID: sid, Activity: 123, TTL: 10 * time.Second,
			})

			touched = allowed

			if err != nil {
				return fmt.Errorf("touch catalog: %w", err)
			}

			return nil
		})
		if err != nil || !touched {
			t.Fatalf("append touch: %v, %v", touched, err)
		}
	}
	touch(second)

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != first {
		t.Fatalf("other session displaced active: %q, %v", active, err)
	}

	statedbtest.Exec(t, db, `UPDATE session_catalog_active SET expires_at=?1`, time.Now().UnixMilli())
	touch(first)

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != "" {
		t.Fatalf("append revived an expired pointer: %q, %v", active, err)
	}
}

func TestExplicitLoadRollsBackThreadReplacementOnPointerFailure(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	catalog := NewStateSessionCatalog(db, time.Hour)
	first, next := mustNewSessionID(t), mustNewSessionID(t)

	for i, sid := range []string{first, next} {
		if err := repo.Upsert(t.Context(), &SessionMetadata{RoomID: catalogTestRoom, UserID: catalogTestUser, SessionID: sid, Seq: i + 1}); err != nil {
			t.Fatal(err)
		}
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, first); err != nil {
		t.Fatal(err)
	}

	statedbtest.Exec(t, db, seedBindingSQL, catalogTestRoom, catalogTestUser, "reply", first)
	statedbtest.Exec(t, db, `CREATE TRIGGER reject_next BEFORE UPDATE ON session_catalog_active WHEN NEW.session_id <> '`+first+`'
BEGIN SELECT RAISE(ABORT, 'reject next'); END`)

	binding := ThreadBinding{RoomID: catalogTestRoom, UserID: catalogTestUser, ThreadID: "reply", SessionID: next}
	if err := catalog.LoadSession(t.Context(), binding); err == nil {
		t.Fatal("pointer failure published load")
	}

	for _, want := range []struct {
		sid  string
		kind ThreadResolutionSource
	}{{first, ThreadResolutionImplicitReply}, {next, ThreadResolutionDurableBinding}} {
		if want.sid == next {
			statedbtest.Exec(t, db, `DROP TRIGGER reject_next`)

			if err := catalog.LoadSession(t.Context(), binding); err != nil {
				t.Fatal(err)
			}
		}

		active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser)
		if err != nil || active != want.sid {
			t.Fatalf("active=%q, err=%v", active, err)
		}

		resolved, err := repo.ResolveThread(t.Context(), catalogTestRoom, catalogTestUser, "reply")
		if err != nil || resolved.Metadata.SessionID != want.sid || resolved.Source != want.kind {
			t.Fatalf("binding=%+v, err=%v", resolved, err)
		}
	}
}
