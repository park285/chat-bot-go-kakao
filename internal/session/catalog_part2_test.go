//nolint:revive // catalog 테스트 헬퍼는 로컬 testing 헬퍼 관례에 맞춰 t를 ctx보다 앞에 둔다.
package session

import (
	"context"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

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

	if err := client.Do(ctx, client.B().Zadd().Key(memoryv2.SessionIndexKey(roomID, userID)).ScoreMember().ScoreMember(float64(ts.Unix()), sessionID).Build()).Error(); err != nil {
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
