//nolint:revive // catalog test helpers keep t before ctx to match local testing helper convention.
package session

import (
	"context"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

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

	seedSessionIndex(ctx, t, client, "room", "user", sessionID, time.Now().UTC())
	seedStringKey(t, ctx, client, sessionKey(sessionID, "", ""), "turns")
	seedStringKey(t, ctx, client, testPinnedSessionKey(sessionID), "1")

	if err := catalog.DeleteSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("DeleteSession() error = %v", err)
	}

	assertKeyMissing(t, ctx, client, sessionKey(sessionID, "", ""))
	assertKeyMissing(t, ctx, client, testPinnedSessionKey(sessionID))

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

	seedSessionIndex(ctx, t, client, "room", "user", sessionID, time.Now().UTC())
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

	seedSessionIndex(ctx, t, client, "room", "user", keepID, now)
	seedSessionIndex(ctx, t, client, "room", "user", pruneA, now)
	seedSessionIndex(ctx, t, client, "room", "user", pruneB, now)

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

func seedSessionIndex(ctx context.Context, t *testing.T, client valkey.Client, roomID, userID, sessionID string, ts time.Time) {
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

func seedLegacySessionKey(t *testing.T, ctx context.Context, client valkey.Client, key string, ttlSeconds int64) {
	t.Helper()

	if err := client.Do(ctx, client.B().Rpush().Key(key).Element(`{"role":"user","content":"hi"}`).Build()).Error(); err != nil {
		t.Fatalf("Rpush(legacy) error = %v", err)
	}

	if err := client.Do(ctx, client.B().Expire().Key(key).Seconds(ttlSeconds).Build()).Error(); err != nil {
		t.Fatalf("Expire(legacy) error = %v", err)
	}
}

func assertMigratedRecentKey(t *testing.T, ctx context.Context, client valkey.Client, sessionID string) {
	t.Helper()

	values, err := client.Do(ctx, client.B().Lrange().Key(memoryv2.RecentKey(sessionID)).Start(0).Stop(-1).Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Lrange(migrated) error = %v", err)
	}

	if len(values) != 1 {
		t.Fatalf("len(values) = %d, want 1", len(values))
	}
}

func assertIndexedActiveSession(t *testing.T, ctx context.Context, catalog *ValkeySessionCatalog, client valkey.Client, roomID, userID, sessionID string) {
	t.Helper()

	index, err := client.Do(ctx, client.B().Zrange().Key(sessionIndexKey(roomID, userID)).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 || index[0] != sessionID {
		t.Fatalf("index = %#v, want [%q]", index, sessionID)
	}

	active, err := catalog.GetActiveSession(ctx, roomID, userID)
	if err != nil {
		t.Fatalf("GetActiveSession() error = %v", err)
	}

	if active != sessionID {
		t.Fatalf("GetActiveSession() = %q, want %q", active, sessionID)
	}
}

func assertMigratedManagedRecent(t *testing.T, ctx context.Context, client valkey.Client, sessionID string) {
	t.Helper()

	repo := memoryv2.NewValkeyRepository(client, memoryv2.RoughEstimator{}, memoryv2.DefaultRecentEmergencyCeiling)

	snapshot, err := repo.LoadOrMigrate(ctx, sessionID)
	if err != nil {
		t.Fatalf("LoadOrMigrate(migrated) error = %v", err)
	}

	if len(snapshot.Recent) != 1 || snapshot.Recent[0].Content != "hi" {
		t.Fatalf("snapshot.Recent = %#v, want migrated legacy turn in managed recent keyspace", snapshot.Recent)
	}
}

func seedManagedSessionBundle(ctx context.Context, t *testing.T, client valkey.Client, sessionID string, ttlSeconds int64) {
	t.Helper()

	if err := client.Do(ctx, client.B().Set().Key(sessionKey(sessionID, "", "")).Value("legacy").Build()).Error(); err != nil {
		t.Fatalf("Set(legacy session) error = %v", err)
	}

	if err := client.Do(ctx, client.B().Rpush().Key(memoryv2.RecentKey(sessionID)).Element(`{"role":"user","content":"hi"}`).Build()).Error(); err != nil {
		t.Fatalf("Rpush(recent) error = %v", err)
	}

	if err := client.Do(ctx, client.B().Hset().Key(memoryv2.RecentMetaKey(sessionID)).FieldValue().FieldValue("turn_seq", "1").Build()).Error(); err != nil {
		t.Fatalf("Hset(recent_meta) error = %v", err)
	}

	if err := client.Do(ctx, client.B().Set().Key(memoryv2.StateKey(sessionID)).Value("{}").Build()).Error(); err != nil {
		t.Fatalf("Set(state) error = %v", err)
	}

	if err := client.Do(ctx, client.B().Hset().Key(memoryv2.MetaKey(sessionID)).FieldValue().FieldValue("summary_version", "1").Build()).Error(); err != nil {
		t.Fatalf("Hset(meta) error = %v", err)
	}

	if err := client.Do(ctx, client.B().Xadd().Key(memoryv2.SegmentsKey(sessionID)).Id("*").FieldValue().FieldValue("k", "v").Build()).Error(); err != nil {
		t.Fatalf("Xadd(segments) error = %v", err)
	}

	if ttlSeconds <= 0 {
		return
	}

	for _, key := range append([]string{sessionKey(sessionID, "", "")}, memoryv2.SessionBundleKeys(sessionID)...) {
		if err := client.Do(ctx, client.B().Expire().Key(key).Seconds(ttlSeconds).Build()).Error(); err != nil {
			t.Fatalf("Expire(%s) error = %v", key, err)
		}
	}
}
