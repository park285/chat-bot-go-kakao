package memoryv2

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/valkeytest"
)

func TestAppendExchangeRejectsOldRecentOnlySnapshotWithoutWriting(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-append-old-recent"

	seedOldRecentTurns(t, client, sid,
		oldRecentTurn{Role: OwnerUser, Content: "u1", CreatedAt: time.Date(2026, time.April, 5, 15, 0, 5, 0, time.UTC)},
	)

	err := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{}, "질문", "답변")
	if !errors.Is(err, errUnsupportedSessionMemorySnapshot) {
		t.Fatalf("AppendExchange() error = %v, want %v", err, errUnsupportedSessionMemorySnapshot)
	}

	assertRecentListLen(t, client, sid, 1)
	assertKeyMissing(t, client, RecentMetaKey(sid))
}

// append 사전 확인은 SISMEMBER, HGETALL, LLEN, EXISTS 응답을 한 파이프라인으로 해석하므로
// 아래 세 시험은 실제 Valkey 응답 형식으로 확인한다.
func TestRealValkeyAppendExchangeSkipsAppliedKeyAndAdvancesSequences(t *testing.T) {
	t.Parallel()

	repo, client, params := newRealValkeyAppendFixture(t)

	params.IdempotencyKey = "message:1"

	for _, attempt := range []string{"first", "duplicate"} {
		if err := repo.AppendExchange(t.Context(), params); err != nil {
			t.Fatalf("AppendExchange(%s) error = %v", attempt, err)
		}

		assertRecentListLen(t, client, params.SID, 2)
	}

	params.IdempotencyKey = "message:2"
	if err := repo.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(distinct) error = %v", err)
	}

	snapshot := mustLoadSnapshot(t, repo, params.SID, "distinct")
	if len(snapshot.Recent) != 4 || snapshot.RecentMeta.TurnSeq != 4 || snapshot.RecentMeta.ExchangeSeq != 2 {
		t.Fatalf("snapshot = %d turns, meta %#v; want 4 turns with turn_seq=4 exchange_seq=2", len(snapshot.Recent), snapshot.RecentMeta)
	}

	if snapshot.Recent[3].TurnID != 4 || snapshot.Recent[3].ExchangeID != 2 {
		t.Fatalf("last turn = %#v, want turn_id=4 exchange_id=2", snapshot.Recent[3])
	}

	if ttl := recentListTTLSeconds(t, client, params.SID); ttl <= 0 || ttl > 120 {
		t.Fatalf("TTL(recent) = %d, want positive <= 120s", ttl)
	}
}

func TestRealValkeyAppendExchangeRejectsOldRecentOnlySnapshot(t *testing.T) {
	t.Parallel()

	repo, client, params := newRealValkeyAppendFixture(t)

	seedOldRecentTurns(t, client, params.SID,
		oldRecentTurn{Role: OwnerUser, Content: "u1", CreatedAt: time.Date(2026, time.April, 5, 15, 0, 5, 0, time.UTC)},
	)

	if err := repo.AppendExchange(t.Context(), params); !errors.Is(err, errUnsupportedSessionMemorySnapshot) {
		t.Fatalf("AppendExchange() error = %v, want %v", err, errUnsupportedSessionMemorySnapshot)
	}

	assertRecentListLen(t, client, params.SID, 1)
	assertKeyMissing(t, client, RecentMetaKey(params.SID))
}

func TestRealValkeyAppendExchangeKeepsPinnedSessionWithoutTTL(t *testing.T) {
	t.Parallel()

	repo, client, params := newRealValkeyAppendFixture(t)

	if err := client.Do(t.Context(), client.B().Set().Key(PinnedKey(params.SID)).Value("1").Build()).Error(); err != nil {
		t.Fatalf("Set(pinned) error = %v", err)
	}

	if err := repo.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange() error = %v", err)
	}

	if ttl := recentListTTLSeconds(t, client, params.SID); ttl != -1 {
		t.Fatalf("TTL(recent) = %d, want -1 for pinned session", ttl)
	}
}

// newRealValkeyAppendFixture는 여러 시험이 함께 쓰는 서버에서 append가 갱신하는 세션 index가 섞이지 않도록
// 시험마다 room을 따로 쓰고, index와 TTL이 없는 pin 시험의 키까지 시험이 끝나면 지운다.
func newRealValkeyAppendFixture(t *testing.T) (*ValkeyRepository, valkey.Client, AppendParams) {
	t.Helper()

	client := valkeytest.NewClient(t)
	params := AppendParams{
		SID: valkeytest.Key(t, "sid"), RoomID: valkeytest.Key(t, "room"), UserID: appendTestUserID,
		UserTurn: memtypes.Turn{Content: "질문", Role: memtypes.RoleUser}, AssistTurn: memtypes.Turn{Content: "답변", Role: memtypes.RoleAssistant},
		TTLSeconds: 120, Model: testModelGPT54,
	}

	t.Cleanup(func() {
		//nolint:usetesting // Cleanup은 t.Context가 취소된 뒤 실행되므로 독립된 bounded context가 필요하다.
		ctx, cancel := context.WithTimeout(context.Background(), time.Second)
		defer cancel()

		keys := append(SessionBundleKeys(params.SID), PinnedKey(params.SID), SessionIndexKey(params.RoomID, params.UserID))
		if err := client.Do(ctx, client.B().Del().Key(keys...).Build()).Error(); err != nil {
			t.Errorf("Del(session keys) error = %v", err)
		}
	})

	return NewValkeyRepository(client, RoughEstimator{}, DefaultRecentEmergencyCeiling), client, params
}

func recentListTTLSeconds(t *testing.T, client valkey.Client, sid string) int64 {
	t.Helper()

	ttl, err := client.Do(t.Context(), client.B().Ttl().Key(RecentKey(sid)).Build()).AsInt64()
	if err != nil {
		t.Fatalf("Ttl(recent) error = %v", err)
	}

	return ttl
}

func assertRecentListLen(t *testing.T, client valkey.Client, sid string, want int64) {
	t.Helper()

	got, err := client.Do(t.Context(), client.B().Llen().Key(RecentKey(sid)).Build()).AsInt64()
	if err != nil {
		t.Fatalf("Llen(recent) error = %v", err)
	}

	if got != want {
		t.Fatalf("Llen(recent) = %d, want %d", got, want)
	}
}
