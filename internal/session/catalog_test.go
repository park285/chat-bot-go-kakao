package session

import (
	"os"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestCreateSessionGeneratesULIDAndAddsToIndex(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()

	ref, err := catalog.CreateSession(ctx, "room", "user", "thread")
	if err != nil {
		t.Fatalf("CreateSession() error = %v", err)
	}

	if !ValidateSessionID(ref.SessionID) {
		t.Fatalf("CreateSession() sessionID = %q, want valid ULID", ref.SessionID)
	}

	if ref.LastActivity.IsZero() {
		t.Fatal("CreateSession() LastActivity is zero")
	}

	index, err := client.Do(ctx, client.B().Zrange().Key(memoryv2.SessionIndexKey("room", "user")).Min("0").Max("-1").Withscores().Build()).AsZScores()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 {
		t.Fatalf("len(index) = %d, want 1", len(index))
	}

	if index[0].Member != ref.SessionID {
		t.Fatalf("index[0].Member = %q, want %q", index[0].Member, ref.SessionID)
	}

	active, err := catalog.GetActiveSession(ctx, "room", "user")
	if err != nil {
		t.Fatalf("GetActiveSession() error = %v", err)
	}

	if active != ref.SessionID {
		t.Fatalf("GetActiveSession() = %q, want %q", active, ref.SessionID)
	}
}

func TestCatalogDeleteActiveSessionLuaRemoved(t *testing.T) {
	t.Parallel()

	source, err := os.ReadFile("catalog.go")
	if err != nil {
		t.Fatalf("ReadFile(catalog.go) error = %v", err)
	}

	for _, forbidden := range []string{"luaDeleteActiveSessionIfSame", "redis.call('GET'", "redis.call('DEL'"} {
		if strings.Contains(string(source), forbidden) {
			t.Fatalf("catalog.go still contains active-session delete lua fragment %q", forbidden)
		}
	}
}

func TestDeleteSessionRemovesFromIndexAndClearsKeys(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	seedSessionIndex(ctx, t, client, "room", "user", sessionID, time.Now().UTC())
	seedStringKey(t, ctx, client, sessionKey(sessionID, "", ""), "turns")
	seedStringKey(t, ctx, client, testPinnedSessionKey(sessionID), "1")

	if err := catalog.DeleteSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("DeleteSession() error = %v", err)
	}

	assertKeyMissing(t, ctx, client, sessionKey(sessionID, "", ""))
	assertKeyMissing(t, ctx, client, testPinnedSessionKey(sessionID))

	index, err := client.Do(ctx, client.B().Zrange().Key(memoryv2.SessionIndexKey("room", "user")).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 0 {
		t.Fatalf("len(index) = %d, want 0", len(index))
	}
}

func TestDeleteSessionClearsActivePointerWhenMatching(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	seedSessionIndex(ctx, t, client, "room", "user", sessionID, time.Now().UTC())
	seedStringKey(t, ctx, client, memoryv2.ActiveSessionKey("room", "user"), sessionID)

	if err := catalog.DeleteSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("DeleteSession() error = %v", err)
	}

	active, err := catalog.GetActiveSession(ctx, "room", "user")
	if err != nil {
		t.Fatalf("GetActiveSession() error = %v", err)
	}

	if active != "" {
		t.Fatalf("GetActiveSession() = %q, want empty", active)
	}
}

func TestDeleteSessionRemovesMemoryV2BundleKeys(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	seedSessionIndex(ctx, t, client, "room", "user", sessionID, time.Now().UTC())
	seedManagedSessionBundle(ctx, t, client, sessionID, 30)
	seedStringKey(t, ctx, client, testPinnedSessionKey(sessionID), "1")

	if err := catalog.DeleteSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("DeleteSession() error = %v", err)
	}

	for _, key := range append([]string{sessionKey(sessionID, "", ""), testPinnedSessionKey(sessionID)}, memoryv2.SessionBundleKeys(sessionID)...) {
		assertKeyMissing(t, ctx, client, key)
	}
}

func TestListSessionsReturnsMostRecentFirst(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	oldestID := mustNewSessionID(t)
	middleID := mustNewSessionID(t)
	latestID := mustNewSessionID(t)
	now := time.Now().UTC().Truncate(time.Second)

	seedSessionIndex(ctx, t, client, "room", "user", oldestID, now.Add(-2*time.Minute))
	seedSessionIndex(ctx, t, client, "room", "user", middleID, now.Add(-time.Minute))
	seedSessionIndex(ctx, t, client, "room", "user", latestID, now)

	refs, err := catalog.ListSessions(ctx, "room", "user", 10)
	if err != nil {
		t.Fatalf("ListSessions() error = %v", err)
	}

	if len(refs) != 3 {
		t.Fatalf("len(refs) = %d, want 3", len(refs))
	}

	if refs[0].SessionID != latestID || refs[1].SessionID != middleID || refs[2].SessionID != oldestID {
		t.Fatalf("ListSessions() ids = %#v, want [%q %q %q]", refs, latestID, middleID, oldestID)
	}

	if !refs[0].LastActivity.Equal(now) || !refs[1].LastActivity.Equal(now.Add(-time.Minute)) || !refs[2].LastActivity.Equal(now.Add(-2*time.Minute)) {
		t.Fatalf("ListSessions() timestamps = %#v, want seeded timestamps", refs)
	}
}

func TestListSessionsRespectsLimit(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	now := time.Now().UTC().Truncate(time.Second)

	for i := range 3 {
		seedSessionIndex(ctx, t, client, "room", "user", mustNewSessionID(t), now.Add(time.Duration(i)*time.Minute))
	}

	refs, err := catalog.ListSessions(ctx, "room", "user", 2)
	if err != nil {
		t.Fatalf("ListSessions() error = %v", err)
	}

	if len(refs) != 2 {
		t.Fatalf("len(refs) = %d, want 2", len(refs))
	}
}

func TestGetActiveSessionReturnsEmptyWhenMissing(t *testing.T) {
	t.Parallel()

	catalog, _, _ := newTestCatalog(t)

	active, err := catalog.GetActiveSession(t.Context(), "room", "user")
	if err != nil {
		t.Fatalf("GetActiveSession() error = %v", err)
	}

	if active != "" {
		t.Fatalf("GetActiveSession() = %q, want empty", active)
	}
}

func TestSetAndGetActiveSession(t *testing.T) {
	t.Parallel()

	catalog, server, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	if err := catalog.SetActiveSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("SetActiveSession() error = %v", err)
	}

	active, err := catalog.GetActiveSession(ctx, "room", "user")
	if err != nil {
		t.Fatalf("GetActiveSession() error = %v", err)
	}

	if active != sessionID {
		t.Fatalf("GetActiveSession() = %q, want %q", active, sessionID)
	}

	ttl := server.TTL(memoryv2.ActiveSessionKey("room", "user"))
	if ttl <= 0 {
		t.Fatalf("TTL(active) = %v, want > 0", ttl)
	}

	stored, err := client.Do(ctx, client.B().Get().Key(memoryv2.ActiveSessionKey("room", "user")).Build()).ToString()
	if err != nil {
		t.Fatalf("Get(active key) error = %v", err)
	}

	if stored != sessionID {
		t.Fatalf("stored active value = %q, want %q", stored, sessionID)
	}
}

func TestClearActiveSession(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()

	seedStringKey(t, ctx, client, memoryv2.ActiveSessionKey("room", "user"), mustNewSessionID(t))

	if err := catalog.ClearActiveSession(ctx, "room", "user"); err != nil {
		t.Fatalf("ClearActiveSession() error = %v", err)
	}

	active, err := catalog.GetActiveSession(ctx, "room", "user")
	if err != nil {
		t.Fatalf("GetActiveSession() error = %v", err)
	}

	if active != "" {
		t.Fatalf("GetActiveSession() = %q, want empty", active)
	}
}

func TestPinSessionPersistsMemoryV2BundleTTL(t *testing.T) {
	t.Parallel()

	catalog, server, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	seedManagedSessionBundle(ctx, t, client, sessionID, 30)

	if err := catalog.PinSession(ctx, sessionID); err != nil {
		t.Fatalf("PinSession() error = %v", err)
	}

	for _, key := range append([]string{sessionKey(sessionID, "", "")}, memoryv2.SessionBundleKeys(sessionID)...) {
		if ttl := server.TTL(key); ttl > 0 {
			t.Fatalf("TTL(%s) = %v, want persisted bundle key without ttl", key, ttl)
		}
	}
}

func TestUnpinSessionReappliesTTLToMemoryV2Bundle(t *testing.T) {
	t.Parallel()

	catalog, server, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	seedManagedSessionBundle(ctx, t, client, sessionID, 0)
	seedStringKey(t, ctx, client, testPinnedSessionKey(sessionID), "1")

	if err := catalog.UnpinSession(ctx, sessionID); err != nil {
		t.Fatalf("UnpinSession() error = %v", err)
	}

	assertKeyMissing(t, ctx, client, testPinnedSessionKey(sessionID))

	for _, key := range append([]string{sessionKey(sessionID, "", "")}, memoryv2.SessionBundleKeys(sessionID)...) {
		if ttl := server.TTL(key); ttl <= 0 {
			t.Fatalf("TTL(%s) = %v, want positive ttl after unpin", key, ttl)
		}
	}
}

func TestMigrateLegacySessionRenamesKey(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	legacyKey := sessionKey("room", "thread", "user")

	seedLegacySessionKey(t, ctx, client, legacyKey, 60)

	ref, err := catalog.MigrateLegacySession(ctx, "room", "thread", "user")
	if err != nil {
		t.Fatalf("MigrateLegacySession() error = %v", err)
	}

	if !ValidateSessionID(ref.SessionID) {
		t.Fatalf("MigrateLegacySession() sessionID = %q, want valid ULID", ref.SessionID)
	}

	assertKeyMissing(t, ctx, client, legacyKey)
	assertMigratedRecentKey(t, ctx, client, ref.SessionID)
	assertIndexedActiveSession(t, ctx, catalog, client, "room", "user", ref.SessionID)
	assertMigratedManagedRecent(t, ctx, client, ref.SessionID)
}

func TestMigrateLegacySessionFallsBackToCreate(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()

	ref, err := catalog.MigrateLegacySession(ctx, "room", "thread", "user")
	if err != nil {
		t.Fatalf("MigrateLegacySession() error = %v", err)
	}

	if !ValidateSessionID(ref.SessionID) {
		t.Fatalf("MigrateLegacySession() sessionID = %q, want valid ULID", ref.SessionID)
	}

	index, err := client.Do(ctx, client.B().Zrange().Key(memoryv2.SessionIndexKey("room", "user")).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 || index[0] != ref.SessionID {
		t.Fatalf("index = %#v, want [%q]", index, ref.SessionID)
	}
}
