package session

import (
	"context"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/valkeytest"
)

func TestCreateSessionGeneratesULIDAndAddsToIndex(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()

	ref, err := catalog.CreateSession(ctx, "room", "user", "thread", mustNewSessionID(t))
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

func TestSetActiveSessionRestoresMembershipWithoutChangingExistingScore(t *testing.T) {
	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	oldID := mustNewSessionID(t)
	newID := mustNewSessionID(t)
	oldTime := time.Now().UTC().Add(-time.Hour).Truncate(time.Second)
	seedSessionIndex(ctx, t, client, oldID, oldTime)

	if err := catalog.SetActiveSession(ctx, "room", "user", oldID); err != nil {
		t.Fatal(err)
	}

	if err := catalog.SetActiveSession(ctx, "room", "user", newID); err != nil {
		t.Fatal(err)
	}

	indexKey := memoryv2.SessionIndexKey("room", "user")
	readScores := func() map[string]float64 {
		t.Helper()

		scores, readErr := client.Do(ctx, client.B().Zrange().Key(indexKey).Min("0").Max("-1").Withscores().Build()).AsZScores()
		if readErr != nil {
			t.Fatal(readErr)
		}

		result := make(map[string]float64, len(scores))
		for _, score := range scores {
			result[score.Member] = score.Score
		}

		return result
	}
	before := readScores()

	if len(before) != 2 || before[oldID] != float64(oldTime.Unix()) {
		t.Fatalf("membership/old score = %v", before)
	}

	if err := catalog.ClearActiveSession(ctx, "room", "user"); err != nil {
		t.Fatal(err)
	}

	if err := catalog.SetActiveSession(ctx, "room", "user", newID); err != nil {
		t.Fatal(err)
	}

	if after := readScores(); after[oldID] != before[oldID] || after[newID] != before[newID] || len(after) != 2 {
		t.Fatalf("repeated activation changed scores: before=%v after=%v", before, after)
	}
}

func TestSetActiveSessionRepairsCapAfterEarlierTrimFailure(t *testing.T) {
	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	oldestID := mustNewSessionID(t)
	seedSessionIndex(ctx, t, client, oldestID, time.Now().UTC().Add(-time.Hour))

	for range sessionIndexMaxEntries {
		seedSessionIndex(ctx, t, client, mustNewSessionID(t), time.Now().UTC())
	}

	count, err := client.Do(ctx, client.B().Zcard().Key(memoryv2.SessionIndexKey("room", "user")).Build()).AsInt64()
	if err != nil || count != sessionIndexMaxEntries+1 {
		t.Fatalf("partial publication count=%d err=%v", count, err)
	}

	active, err := catalog.GetActiveSession(ctx, "room", "user")
	if err != nil || active != "" {
		t.Fatalf("active pointer after trim failure = %q, %v", active, err)
	}

	if recoveryErr := catalog.SetActiveSession(ctx, "room", "user", oldestID); recoveryErr != nil {
		t.Fatalf("same-ID recovery failed: %v", recoveryErr)
	}

	count, err = client.Do(ctx, client.B().Zcard().Key(memoryv2.SessionIndexKey("room", "user")).Build()).AsInt64()
	if err != nil || count != sessionIndexMaxEntries {
		t.Fatalf("recovered cap count=%d err=%v", count, err)
	}

	refs, err := catalog.ListSessions(ctx, "room", "user", sessionIndexMaxEntries)
	if err != nil || len(refs) != sessionIndexMaxEntries {
		t.Fatalf("recovered index refs=%d err=%v", len(refs), err)
	}

	if refs[len(refs)-1].SessionID != oldestID {
		t.Fatalf("selected oldest session was trimmed: %q", refs[len(refs)-1].SessionID)
	}
}

func TestDeleteSessionRemovesFromIndexAndClearsKeys(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	seedSessionIndex(ctx, t, client, sessionID, time.Now().UTC())
	seedStringKey(ctx, t, client, testPinnedSessionKey(sessionID), "1")

	if err := catalog.DeleteSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("DeleteSession() error = %v", err)
	}

	assertKeyMissing(ctx, t, client, testPinnedSessionKey(sessionID))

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

	seedSessionIndex(ctx, t, client, sessionID, time.Now().UTC())
	seedStringKey(ctx, t, client, memoryv2.ActiveSessionKey("room", "user"), sessionID)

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

// 실제 Valkey로 DELIFEQ가 다른 세션의 포인터를 지우지 않고 일치하는 포인터만 지우는지 확인한다.
func TestDeleteSessionKeepsActivePointerOfOtherSession(t *testing.T) {
	t.Parallel()

	client := valkeytest.NewClient(t)
	catalog := NewValkeySessionCatalog(client, time.Minute)
	ctx := t.Context()
	roomID := valkeytest.Key(t, "room")
	deletedID, activeID := mustNewSessionID(t), mustNewSessionID(t)

	seedStringKey(ctx, t, client, memoryv2.ActiveSessionKey(roomID, "user"), activeID)

	if err := catalog.DeleteSession(ctx, roomID, "user", deletedID); err != nil {
		t.Fatalf("DeleteSession(other) error = %v", err)
	}

	if active, err := catalog.GetActiveSession(ctx, roomID, "user"); err != nil || active != activeID {
		t.Fatalf("GetActiveSession() after deleting other session = %q, %v; want %q", active, err, activeID)
	}

	if err := catalog.DeleteSession(ctx, roomID, "user", activeID); err != nil {
		t.Fatalf("DeleteSession(active) error = %v", err)
	}

	if active, err := catalog.GetActiveSession(ctx, roomID, "user"); err != nil || active != "" {
		t.Fatalf("GetActiveSession() after deleting active session = %q, %v; want empty", active, err)
	}
}

func TestDeleteSessionRemovesMemoryV2BundleKeys(t *testing.T) {
	t.Parallel()

	catalog, _, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	seedSessionIndex(ctx, t, client, sessionID, time.Now().UTC())
	seedManagedSessionBundle(ctx, t, client, sessionID, 30)
	seedStringKey(ctx, t, client, testPinnedSessionKey(sessionID), "1")

	if err := catalog.DeleteSession(ctx, "room", "user", sessionID); err != nil {
		t.Fatalf("DeleteSession() error = %v", err)
	}

	for _, key := range append([]string{testPinnedSessionKey(sessionID)}, memoryv2.SessionBundleKeys(sessionID)...) {
		assertKeyMissing(ctx, t, client, key)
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

	seedSessionIndex(ctx, t, client, oldestID, now.Add(-2*time.Minute))
	seedSessionIndex(ctx, t, client, middleID, now.Add(-time.Minute))
	seedSessionIndex(ctx, t, client, latestID, now)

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
		seedSessionIndex(ctx, t, client, mustNewSessionID(t), now.Add(time.Duration(i)*time.Minute))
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

	seedStringKey(ctx, t, client, memoryv2.ActiveSessionKey("room", "user"), mustNewSessionID(t))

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

	for _, key := range sessionLifecycleKeys(sessionID) {
		if ttl := server.TTL(key); ttl > 0 {
			t.Fatalf("TTL(%s) = %v, want persisted lifecycle key without ttl", key, ttl)
		}
	}
}

func TestUnpinSessionReappliesTTLToMemoryV2Bundle(t *testing.T) {
	t.Parallel()

	catalog, server, client := newTestCatalog(t)
	ctx := t.Context()
	sessionID := mustNewSessionID(t)

	seedManagedSessionBundle(ctx, t, client, sessionID, 0)
	seedStringKey(ctx, t, client, testPinnedSessionKey(sessionID), "1")

	if err := catalog.UnpinSession(ctx, sessionID); err != nil {
		t.Fatalf("UnpinSession() error = %v", err)
	}

	assertKeyMissing(ctx, t, client, testPinnedSessionKey(sessionID))

	for _, key := range sessionLifecycleKeys(sessionID) {
		if ttl := server.TTL(key); ttl <= 0 {
			t.Fatalf("TTL(%s) = %v, want positive lifecycle ttl after unpin", key, ttl)
		}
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

	seedSessionIndex(ctx, t, client, keepID, now)
	seedSessionIndex(ctx, t, client, pruneA, now)
	seedSessionIndex(ctx, t, client, pruneB, now)

	pruned, err := catalog.GhostPrune(ctx, "room", "user", []string{keepID, pruneA, pruneB}, map[string]struct{}{keepID: {}})
	if err != nil {
		t.Fatalf("GhostPrune() error = %v", err)
	}

	if pruned != 2 {
		t.Fatalf("GhostPrune() = %d, want 2", pruned)
	}

	index, err := client.Do(ctx, client.B().Zrange().Key(memoryv2.SessionIndexKey("room", "user")).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 || index[0] != keepID {
		t.Fatalf("index = %#v, want [%q]", index, keepID)
	}
}

func newTestCatalog(t *testing.T) (*ValkeySessionCatalog, *miniredis.Miniredis, valkey.Client) {
	t.Helper()

	server := testutil.RunMiniredis(t)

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

func seedSessionIndex(ctx context.Context, t *testing.T, client valkey.Client, sessionID string, ts time.Time) {
	t.Helper()

	if err := client.Do(ctx, client.B().Zadd().Key(memoryv2.SessionIndexKey("room", "user")).ScoreMember().ScoreMember(float64(ts.Unix()), sessionID).Build()).Error(); err != nil {
		t.Fatalf("Zadd(index) error = %v", err)
	}
}

func seedStringKey(ctx context.Context, t *testing.T, client valkey.Client, key, value string) {
	t.Helper()

	if err := client.Do(ctx, client.B().Set().Key(key).Value(value).Build()).Error(); err != nil {
		t.Fatalf("Set(%s) error = %v", key, err)
	}
}

func assertKeyMissing(ctx context.Context, t *testing.T, client valkey.Client, key string) {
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

func seedManagedSessionBundle(ctx context.Context, t *testing.T, client valkey.Client, sessionID string, ttlSeconds int64) {
	t.Helper()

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

	if err := client.Do(ctx, client.B().Sadd().Key(memoryv2.AppliedExchangesKey(sessionID)).Member("message:seed").Build()).Error(); err != nil {
		t.Fatalf("Sadd(applied exchanges) error = %v", err)
	}

	if ttlSeconds <= 0 {
		return
	}

	for _, key := range memoryv2.SessionBundleKeys(sessionID) {
		if err := client.Do(ctx, client.B().Expire().Key(key).Seconds(ttlSeconds).Build()).Error(); err != nil {
			t.Fatalf("Expire(%s) error = %v", key, err)
		}
	}
}
