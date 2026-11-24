package session

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/jackc/pgx/v5"
	"github.com/valkey-io/valkey-go"
)

func TestCatalogImportPreservesRankPinExpiryAndRetry(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	server := miniredis.RunT(t)
	now := time.Now().UTC().Truncate(time.Millisecond)
	server.SetTime(now)

	src, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(src.Close)

	first := mustNewSessionID(t)
	second := mustNewSessionID(t)

	for i, sid := range []string{first, second} {
		if err := repo.Upsert(t.Context(), &SessionMetadata{RoomID: catalogTestRoom, UserID: catalogTestUser, SessionID: sid, Seq: i + 1, Pinned: i == 0}); err != nil {
			t.Fatal(err)
		}
	}

	index := indexPrefix + "{room}:user"
	active := activePrefix + "{room}:user"
	pin := pinPrefix + "{" + first + "}"

	seedRankedCatalog(t, server, index, active, pin, first, second)

	importCatalog := func(tx pgx.Tx) error {
		n, err := ImportValkey(t.Context(), src, tx)
		if err == nil && n != 4 {
			return errors.New("unexpected imported row count")
		}

		return err
	}

	for range 2 {
		if err := pgx.BeginFunc(t.Context(), pool, importCatalog); err != nil {
			t.Fatal(err)
		}
	}

	catalog := NewPGSessionCatalog(pool, time.Minute)
	assertCatalogImportState(t, catalog, first, second, now)
	assertCatalogSource(t, server, index, active, pin)

	if _, err := server.ZAdd(index, 111, first); err != nil {
		t.Fatal(err)
	}

	if err := pgx.BeginFunc(t.Context(), pool, importCatalog); err == nil || strings.Contains(err.Error(), first) {
		t.Fatalf("changed source rank was accepted or disclosed: %v", err)
	}

	if refs, err := catalog.ListSessions(t.Context(), catalogTestRoom, catalogTestUser, 2); err != nil || len(refs) != 2 || refs[0].SessionID != second {
		t.Fatalf("failed import replaced authoritative rank: %v, %v", refs, err)
	}
}

func seedRankedCatalog(t *testing.T, server *miniredis.Miniredis, index, active, pin, first, second string) {
	t.Helper()

	if _, err := server.ZAdd(index, 10.5, first); err != nil {
		t.Fatal(err)
	}

	if _, err := server.ZAdd(index, 10.75, second); err != nil {
		t.Fatal(err)
	}

	if err := server.Set(active, second); err != nil {
		t.Fatal(err)
	}

	if err := server.Set(pin, "1"); err != nil {
		t.Fatal(err)
	}

	server.SetTTL(active, time.Hour)
	server.SetTTL(pin, 2*time.Hour)
}

func assertCatalogImportState(t *testing.T, catalog *PGSessionCatalog, first, second string, now time.Time) {
	t.Helper()

	if refs, err := catalog.ListSessions(t.Context(), catalogTestRoom, catalogTestUser, 2); err != nil || len(refs) != 2 || refs[0].SessionID != second || refs[1].SessionID != first {
		t.Fatalf("imported ranking: %v,%v", refs, err)
	}

	if pointer, err := catalog.GetActiveSession(t.Context(), catalogTestRoom, catalogTestUser); err != nil || pointer != second {
		t.Fatalf("imported pointer: %q,%v", pointer, err)
	}

	var (
		activeExpiry, pinExpiry time.Time
		persistent              bool
	)

	err := catalog.pool.QueryRow(t.Context(), `SELECT a.expires_at,m.pin_expires_at,i.expires_at IS NULL FROM session_catalog_active a
		JOIN session_catalog_index i USING (room_id,user_id) JOIN session_metadata m ON i.session_id=m.session_id WHERE m.session_id=$1`, first).Scan(&activeExpiry, &pinExpiry, &persistent)

	if err != nil || !persistent || !activeExpiry.Equal(now.Add(time.Hour)) || !pinExpiry.Equal(now.Add(2*time.Hour)) {
		t.Fatalf("imported expiry: %v, %v, persistent=%v, %v", activeExpiry, pinExpiry, persistent, err)
	}
}

func assertCatalogSource(t *testing.T, server *miniredis.Miniredis, index, active, pin string) {
	t.Helper()

	if !server.Exists(active) || server.TTL(active) != time.Hour || server.TTL(pin) != 2*time.Hour || !server.Exists(index) {
		t.Fatal("import altered source keys or expiry")
	}
}

func TestCatalogImportRejectsOrphanWithoutPublishingPartialCatalog(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	server := miniredis.RunT(t)

	src, clientErr := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if clientErr != nil {
		t.Fatal(clientErr)
	}

	t.Cleanup(src.Close)

	sid := mustNewSessionID(t)
	if err := repo.Upsert(t.Context(), &SessionMetadata{RoomID: catalogTestRoom, UserID: catalogTestUser, SessionID: sid, Seq: 1}); err != nil {
		t.Fatal(err)
	}

	if _, err := server.ZAdd(indexPrefix+"{room}:user", 1, sid); err != nil {
		t.Fatal(err)
	}

	if err := server.Set(activePrefix+"{private-room}:user", sid); err != nil {
		t.Fatal(err)
	}

	clientErr = pgx.BeginFunc(t.Context(), pool, func(tx pgx.Tx) error {
		_, err := ImportValkey(t.Context(), src, tx)

		return err
	})
	if clientErr == nil || strings.Contains(clientErr.Error(), "private-room") || strings.Contains(clientErr.Error(), sid) {
		t.Fatalf("foreign lineage accepted or disclosed: %v", clientErr)
	}

	refs, clientErr := NewPGSessionCatalog(pool, time.Hour).ListSessions(t.Context(), catalogTestRoom, catalogTestUser, 10)
	if clientErr != nil || len(refs) != 0 {
		t.Fatalf("failed import leaked staged members: %v, %v", refs, clientErr)
	}
}

func TestCatalogImportRetainsExpiringIndexWithoutContextAndPersistentPointer(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	server := miniredis.RunT(t)
	now := time.Now().UTC().Truncate(time.Millisecond)
	server.SetTime(now)

	src, clientErr := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if clientErr != nil {
		t.Fatal(clientErr)
	}

	t.Cleanup(src.Close)

	sid := mustNewSessionID(t)
	fresh := mustNewSessionID(t)

	for i, id := range []string{sid, fresh} {
		if err := repo.Upsert(t.Context(), &SessionMetadata{RoomID: catalogTestRoom, UserID: catalogTestUser, SessionID: id, Seq: i + 1}); err != nil {
			t.Fatal(err)
		}
	}

	index := indexPrefix + "{room}:user"
	if _, err := server.ZAdd(index, 20, sid); err != nil {
		t.Fatal(err)
	}

	server.SetTTL(index, time.Hour)

	if err := server.Set(activePrefix+"{room}:user", sid); err != nil {
		t.Fatal(err)
	}

	clientErr = pgx.BeginFunc(t.Context(), pool, func(tx pgx.Tx) error {
		_, err := ImportValkey(t.Context(), src, tx)

		return err
	})
	if clientErr != nil {
		t.Fatal(clientErr)
	}

	var persistent bool

	if err := pool.QueryRow(t.Context(), `SELECT expires_at IS NULL FROM session_catalog_active WHERE session_id=$1`, sid).Scan(&persistent); err != nil || !persistent {
		t.Fatalf("imported persistent pointer: %v, %v", persistent, err)
	}

	catalog := NewPGSessionCatalog(pool, time.Minute)
	if err := catalog.SetActiveSession(t.Context(), catalogTestRoom, catalogTestUser, fresh); err != nil {
		t.Fatal(err)
	}

	var matching int

	if err := pool.QueryRow(t.Context(), `SELECT count(*) FROM session_catalog_index WHERE expires_at=$1`, now.Add(time.Hour)).Scan(&matching); err != nil || matching != 2 {
		t.Fatalf("new member did not inherit exact source index deadline: %d, %v", matching, err)
	}
}

func TestImportRejectsPartialCatalogAndTombstonedPointer(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	server := miniredis.RunT(t)

	src, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(src.Close)

	sid := mustNewSessionID(t)
	if err := repo.Upsert(t.Context(), &SessionMetadata{RoomID: catalogTestRoom, UserID: catalogTestUser, SessionID: sid, Seq: 1}); err != nil {
		t.Fatal(err)
	}

	if _, err := server.ZAdd(indexPrefix+"{room}:user", 1, sid); err != nil {
		t.Fatal(err)
	}

	if err := server.Set(activePrefix+"{room}:user", sid); err != nil {
		t.Fatal(err)
	}

	catalogExec(t, pool, `INSERT INTO session_catalog_index(room_id,user_id,session_id,score) VALUES ('room','user',$1,1)`, sid)

	reject := func() {
		t.Helper()

		err := pgx.BeginFunc(t.Context(), pool, func(tx pgx.Tx) error { _, err := ImportValkey(t.Context(), src, tx); return err })
		if err == nil {
			t.Fatal("unverified catalog accepted")
		}

		var pointers int

		if err := pool.QueryRow(t.Context(), `SELECT count(*) FROM session_catalog_active`).Scan(&pointers); err != nil || pointers != 0 {
			t.Fatalf("pointers=%d, err=%v", pointers, err)
		}
	}
	reject()
	catalogExec(t, pool, `DELETE FROM session_catalog_index`)
	catalogExec(t, pool, `INSERT INTO session_deletion_tombstones(session_id) VALUES ($1)`, sid)
	reject()
}
