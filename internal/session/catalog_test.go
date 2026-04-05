package session

import (
	"context"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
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
		t.Fatalf("CreateSession() LastActivity is zero")
	}

	index, err := client.Do(ctx, client.B().Zrange().Key(sessionIndexKey("room", "user")).Min("0").Max("-1").Withscores().Build()).AsZScores()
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

func TestDeleteSessionRemovesFromIndexAndClearsKeys(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	seedSessionIndex(t, ctx, client, "room", "user", sessionID, time.Now().UTC())
	seedStringKey(t, ctx, client, sessionKey(sessionID, "", ""), "turns")
	seedStringKey(t, ctx, client, summaryCacheKey(sessionID), "summary")
	seedStringKey(t, ctx, client, revisionKey(sessionID), "1")
	seedStringKey(t, ctx, client, testPinnedSessionKey(sessionID), "1")
	seedStringKey(t, ctx, client, compressionLockKey(sessionID), "lock")

	if err := catalog.DeleteSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("DeleteSession() error = %v", err)
	}

	assertKeyMissing(t, ctx, client, sessionKey(sessionID, "", ""))
	assertKeyMissing(t, ctx, client, summaryCacheKey(sessionID))
	assertKeyMissing(t, ctx, client, revisionKey(sessionID))
	assertKeyMissing(t, ctx, client, testPinnedSessionKey(sessionID))
	assertKeyMissing(t, ctx, client, compressionLockKey(sessionID))

	index, err := client.Do(ctx, client.B().Zrange().Key(sessionIndexKey("room", "user")).Min("0").Max("-1").Build()).AsStrSlice()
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

	seedSessionIndex(t, ctx, client, "room", "user", sessionID, time.Now().UTC())
	seedStringKey(t, ctx, client, activeSessionKey("room", "user"), sessionID)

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

func TestListSessionsReturnsMostRecentFirst(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	oldestID := mustNewSessionID(t)
	middleID := mustNewSessionID(t)
	latestID := mustNewSessionID(t)
	now := time.Now().UTC().Truncate(time.Second)

	seedSessionIndex(t, ctx, client, "room", "user", oldestID, now.Add(-2*time.Minute))
	seedSessionIndex(t, ctx, client, "room", "user", middleID, now.Add(-time.Minute))
	seedSessionIndex(t, ctx, client, "room", "user", latestID, now)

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
		seedSessionIndex(t, ctx, client, "room", "user", mustNewSessionID(t), now.Add(time.Duration(i)*time.Minute))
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

	ttl := server.TTL(activeSessionKey("room", "user"))
	if ttl <= 0 {
		t.Fatalf("TTL(active) = %v, want > 0", ttl)
	}

	stored, err := client.Do(ctx, client.B().Get().Key(activeSessionKey("room", "user")).Build()).ToString()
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

	seedStringKey(t, ctx, client, activeSessionKey("room", "user"), mustNewSessionID(t))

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

func TestMigrateLegacySessionRenamesKey(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	legacyKey := sessionKey("room", "thread", "user")

	if err := client.Do(ctx, client.B().Rpush().Key(legacyKey).Element(`{"role":"user","content":"hi"}`).Build()).Error(); err != nil {
		t.Fatalf("Rpush(legacy) error = %v", err)
	}

	if err := client.Do(ctx, client.B().Expire().Key(legacyKey).Seconds(60).Build()).Error(); err != nil {
		t.Fatalf("Expire(legacy) error = %v", err)
	}

	ref, err := catalog.MigrateLegacySession(ctx, "room", "thread", "user")
	if err != nil {
		t.Fatalf("MigrateLegacySession() error = %v", err)
	}

	if !ValidateSessionID(ref.SessionID) {
		t.Fatalf("MigrateLegacySession() sessionID = %q, want valid ULID", ref.SessionID)
	}

	assertKeyMissing(t, ctx, client, legacyKey)

	values, err := client.Do(ctx, client.B().Lrange().Key(sessionKey(ref.SessionID, "", "")).Start(0).Stop(-1).Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Lrange(migrated) error = %v", err)
	}

	if len(values) != 1 {
		t.Fatalf("len(values) = %d, want 1", len(values))
	}

	index, err := client.Do(ctx, client.B().Zrange().Key(sessionIndexKey("room", "user")).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 || index[0] != ref.SessionID {
		t.Fatalf("index = %#v, want [%q]", index, ref.SessionID)
	}

	active, err := catalog.GetActiveSession(ctx, "room", "user")
	if err != nil {
		t.Fatalf("GetActiveSession() error = %v", err)
	}

	if active != ref.SessionID {
		t.Fatalf("GetActiveSession() = %q, want %q", active, ref.SessionID)
	}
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

	index, err := client.Do(ctx, client.B().Zrange().Key(sessionIndexKey("room", "user")).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 || index[0] != ref.SessionID {
		t.Fatalf("index = %#v, want [%q]", index, ref.SessionID)
	}
}

func TestGhostPruneRemovesOrphanedMembers(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	keepID := mustNewSessionID(t)
	pruneA := mustNewSessionID(t)
	pruneB := mustNewSessionID(t)
	now := time.Now().UTC()

	seedSessionIndex(t, ctx, client, "room", "user", keepID, now)
	seedSessionIndex(t, ctx, client, "room", "user", pruneA, now)
	seedSessionIndex(t, ctx, client, "room", "user", pruneB, now)

	pruned, err := catalog.GhostPrune(ctx, "room", "user", map[string]struct{}{keepID: {}})
	if err != nil {
		t.Fatalf("GhostPrune() error = %v", err)
	}

	if pruned != 2 {
		t.Fatalf("GhostPrune() = %d, want 2", pruned)
	}

	index, err := client.Do(ctx, client.B().Zrange().Key(sessionIndexKey("room", "user")).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 || index[0] != keepID {
		t.Fatalf("index = %#v, want [%q]", index, keepID)
	}
}

func newTestCatalog(t *testing.T) (*ValkeySessionCatalog, *miniredis.Miniredis, valkey.Client) {
	t.Helper()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	return NewValkeySessionCatalog(client, time.Minute), server, client
}

func mustNewSessionID(t *testing.T) string {
	t.Helper()

	id, err := NewSessionID()
	if err != nil {
		t.Fatalf("NewSessionID() error = %v", err)
	}

	return id
}

func seedSessionIndex(t *testing.T, ctx context.Context, client valkey.Client, roomID, userID, sessionID string, ts time.Time) {
	t.Helper()

	if err := client.Do(ctx, client.B().Zadd().Key(sessionIndexKey(roomID, userID)).ScoreMember().ScoreMember(float64(ts.Unix()), sessionID).Build()).Error(); err != nil {
		t.Fatalf("Zadd(index) error = %v", err)
	}
}

func seedStringKey(t *testing.T, ctx context.Context, client valkey.Client, key, value string) {
	t.Helper()

	if err := client.Do(ctx, client.B().Set().Key(key).Value(value).Build()).Error(); err != nil {
		t.Fatalf("Set(%s) error = %v", key, err)
	}
}

func assertKeyMissing(t *testing.T, ctx context.Context, client valkey.Client, key string) {
	t.Helper()

	exists, err := client.Do(ctx, client.B().Exists().Key(key).Build()).AsInt64()
	if err != nil {
		t.Fatalf("Exists(%s) error = %v", key, err)
	}

	if exists != 0 {
		t.Fatalf("Exists(%s) = %d, want 0", key, exists)
	}
}

func testPinnedSessionKey(sessionID string) string {
	return "chatbot:session-pinned:{" + sessionID + "}"
}
