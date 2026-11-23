package session

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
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

func catalogExec(t *testing.T, pool *pgxpool.Pool, query string, args ...any) {
	t.Helper()

	if _, err := pool.Exec(t.Context(), query, args...); err != nil {
		t.Fatal(err)
	}
}

func TestCatalogKeepsSelectedSessionAtCapacityAndDoesNotChangeItsScore(t *testing.T) {
	_, pool := setupMetadataRepo(t)
	catalog := NewPGSessionCatalog(pool, time.Hour)
	catalogExec(t, pool, `INSERT INTO session_metadata(room_id,user_id,session_id,seq) SELECT 'room','user',lpad(n::text,26,'0'),n FROM generate_series(1,205) n`)
	catalogExec(t, pool, `INSERT INTO session_catalog_index(room_id,user_id,session_id,score) SELECT room_id,user_id,session_id,seq FROM session_metadata WHERE seq <> 1`)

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
	repo, pool := setupMetadataRepo(t)
	catalog := NewPGSessionCatalog(pool, time.Hour)
	ids := []string{mustNewSessionID(t), mustNewSessionID(t)}

	for i, id := range ids {
		if err := repo.Upsert(t.Context(), &SessionMetadata{RoomID: catalogTestRoom, UserID: catalogTestUser, SessionID: id, Seq: i + 1}); err != nil {
			t.Fatal(err)
		}

		if _, err := catalog.CreateSession(t.Context(), catalogTestRoom, catalogTestUser, id); err != nil {
			t.Fatal(err)
		}
	}

	catalogExec(t, pool, `INSERT INTO session_context_parts(session_id,part) VALUES ($1,'applied_exchanges')`, ids[0])

	if err := catalog.DeleteSession(t.Context(), catalogTestRoom, catalogTestUser, ids[0]); err == nil {
		t.Fatal("unprepared deletion succeeded")
	}

	catalogExec(t, pool, `INSERT INTO session_deletion_tombstones(session_id,state) VALUES ($1,'deleting')`, ids[0])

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

func assertCatalogDeletionCleanup(t *testing.T, repo *PGMetadataRepo, catalog *PGSessionCatalog, ids []string) {
	t.Helper()

	pool := repo.pool

	var remaining int

	if err := pool.QueryRow(t.Context(), `SELECT count(*) FROM session_context_parts WHERE session_id=$1`, ids[0]).Scan(&remaining); err != nil || remaining != 0 {
		t.Fatalf("deleted session context count: %d, %v", remaining, err)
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
	repo, pool := setupMetadataRepo(t)
	catalog := NewPGSessionCatalog(pool, time.Hour)
	id := mustNewSessionID(t)

	if err := repo.Upsert(t.Context(), &SessionMetadata{SessionID: id, RoomID: catalogTestRoom, UserID: catalogTestUser, Seq: 1, Pinned: true}); err != nil {
		t.Fatal(err)
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, id); err != nil {
		t.Fatal(err)
	}

	catalogExec(t, pool, `UPDATE session_catalog_index SET expires_at=now(); UPDATE session_catalog_active SET expires_at=now(); UPDATE session_metadata SET pin_expires_at=now()`)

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
		err := pgx.BeginFunc(t.Context(), pool, func(tx pgx.Tx) error {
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

func TestCatalogMutationWaitsForDeletionAndContextLock(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	catalog := NewPGSessionCatalog(pool, time.Hour)
	id := mustNewSessionID(t)

	if err := repo.Upsert(t.Context(), &SessionMetadata{SessionID: id, RoomID: catalogTestRoom, UserID: catalogTestUser, Seq: 1}); err != nil {
		t.Fatal(err)
	}

	err := pgx.BeginFunc(t.Context(), pool, func(tx pgx.Tx) error {
		if _, err := tx.Exec(t.Context(), `SELECT pg_advisory_xact_lock(hashtextextended('question-reply-session:' || $1,0))`, id); err != nil {
			return fmt.Errorf("hold deletion lock: %w", err)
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
		} {
			ctx, cancel := context.WithTimeout(t.Context(), 100*time.Millisecond)
			err := attempt(ctx)

			cancel()

			if !errors.Is(err, context.DeadlineExceeded) {
				return fmt.Errorf("expected canceled mutation behind held session lock: %w", err)
			}
		}

		return nil
	})
	if err != nil {
		t.Fatal(err)
	}

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != "" {
		t.Fatalf("canceled publication set active: %q, %v", active, err)
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, id); err != nil {
		t.Fatalf("canceled deletion left tombstone: %v", err)
	}
}

func TestAppendTouchCannotReplaceOrReviveActivePointer(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	catalog := NewPGSessionCatalog(pool, time.Hour)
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

		if err := pool.QueryRow(t.Context(), `SELECT session_catalog_touch('room','user',$1,123,10000)`, sid).Scan(&touched); err != nil || !touched {
			t.Fatalf("append touch: %v, %v", touched, err)
		}
	}
	touch(second)

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != first {
		t.Fatalf("other session displaced active: %q, %v", active, err)
	}

	catalogExec(t, pool, `UPDATE session_catalog_active SET expires_at=now()`)
	touch(first)

	if active, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || active != "" {
		t.Fatalf("append revived an expired pointer: %q, %v", active, err)
	}
}

func TestExplicitLoadRollsBackThreadReplacementOnPointerFailure(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	catalog := NewPGSessionCatalog(pool, time.Hour)
	first, next := mustNewSessionID(t), mustNewSessionID(t)

	for i, sid := range []string{first, next} {
		if err := repo.Upsert(t.Context(), &SessionMetadata{RoomID: catalogTestRoom, UserID: catalogTestUser, SessionID: sid, Seq: i + 1}); err != nil {
			t.Fatal(err)
		}
	}

	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, first); err != nil {
		t.Fatal(err)
	}

	catalogExec(t, pool, `INSERT INTO session_thread_bindings(room_id,user_id,thread_id,session_id) VALUES ('room','user','reply',$1)`, first)
	catalogExec(t, pool, `ALTER TABLE session_catalog_active ADD CONSTRAINT reject_next CHECK (session_id='`+first+`')`)

	binding := ThreadBinding{RoomID: catalogTestRoom, UserID: catalogTestUser, ThreadID: "reply", SessionID: next}
	if err := catalog.LoadSession(t.Context(), binding); err == nil {
		t.Fatal("pointer failure published load")
	}

	for _, want := range []struct {
		sid  string
		kind ThreadResolutionSource
	}{{first, ThreadResolutionImplicitReply}, {next, ThreadResolutionDurableBinding}} {
		if want.sid == next {
			catalogExec(t, pool, `ALTER TABLE session_catalog_active DROP CONSTRAINT reject_next`)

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
