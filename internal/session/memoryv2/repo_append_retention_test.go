package memoryv2

import (
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

// state/meta/segments의 TTL은 compaction에서만 갱신되는데 recent 계열은 append마다 갱신된다.
// 다음 compaction 임계치에 도달하지 못한 채 TTL 한 주기가 지나면 압축된 장기 기억만 만료되고,
// Load가 그 세션을 "압축된 적 없음"으로 읽어 오류 없이 빈 상태를 돌려준다.
func TestAppendExchangeRefreshesCompactedStateTTL(t *testing.T) {
	t.Parallel()

	repo, server, client := newTestRepository(t)
	sid := "sid-compacted-ttl"
	seed := make([]valkey.Completed, 0, 6)

	seed = append(seed,
		client.B().Set().Key(StateKey(sid)).Value("{}").Build(),
		client.B().Hset().Key(MetaKey(sid)).FieldValue().FieldValue("summary_version", "7").Build(),
		client.B().Xadd().Key(SegmentsKey(sid)).Id("*").FieldValue().FieldValue("segment_summary", "요약").Build(),
	)

	for _, key := range []string{StateKey(sid), MetaKey(sid), SegmentsKey(sid)} {
		seed = append(seed, client.B().Expire().Key(key).Seconds(5).Build())
	}

	for index, result := range client.DoMulti(t.Context(), seed...) {
		if err := result.Error(); err != nil {
			t.Fatalf("seed command %d error = %v", index, err)
		}
	}

	if err := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{InputTokens: 10}, "질문", "답변"); err != nil {
		t.Fatalf("AppendExchange() error = %v", err)
	}

	for _, key := range []string{StateKey(sid), MetaKey(sid), SegmentsKey(sid)} {
		if ttl := server.TTL(key); ttl <= 5*time.Second {
			t.Fatalf("TTL(%s) = %v, want it refreshed past the pre-existing 5s", key, ttl)
		}
	}
}

type overflowFlagFailingClient struct{ valkey.Client }

func (c overflowFlagFailingClient) Do(ctx context.Context, cmd valkey.Completed) valkey.ValkeyResult {
	if slices.Contains(cmd.Commands(), "overflow_flag") {
		return c.Client.Do(ctx, c.Client.B().Arbitrary("HSET").Build())
	}

	return c.Client.Do(ctx, cmd)
}

func TestAppendExchangeKeepsResultWhenOverflowFlagFails(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)

	var logBuf strings.Builder

	repo.logger = slog.New(slog.NewTextHandler(&logBuf, nil))
	repo.recentEmergencyCeiling = 1
	repo.client = overflowFlagFailingClient{Client: client}

	if err := appendExchangeForRepoTest(t, repo, "sid-overflow-flag-fail", memtypes.RequestUsage{}, "질문", "답변"); err != nil {
		t.Fatalf("AppendExchange() error = %v, want nil despite overflow flag failure", err)
	}

	meta, err := repo.LoadRecentMeta(t.Context(), "sid-overflow-flag-fail")
	if err != nil {
		t.Fatalf("LoadRecentMeta() error = %v", err)
	}

	if meta.TurnSeq != 2 || meta.ExchangeSeq != 1 {
		t.Fatalf("meta = %#v, want appended sequences despite overflow flag failure", meta)
	}

	if !strings.Contains(logBuf.String(), "session_append_overflow_flag_failed") {
		t.Fatalf("log = %q, want overflow flag warn", logBuf.String())
	}
}

func TestCatalogRefreshThrottleStaysBounded(t *testing.T) {
	t.Parallel()

	const interval = time.Minute

	throttle := &catalogRefreshThrottle{}
	now := time.Date(2026, time.April, 5, 15, 4, 5, 0, time.UTC)

	for index := range maxCatalogRefreshEntries * 3 {
		throttle.mark(fmt.Sprintf("room\x00user\x00sid-%d", index), now, interval)

		if size := throttle.size(); size > maxCatalogRefreshEntries {
			t.Fatalf("throttle size = %d after %d marks, want <= %d", size, index+1, maxCatalogRefreshEntries)
		}
	}

	throttle.mark("room\x00user\x00sid-live", now, interval)

	if !throttle.suppressed("room\x00user\x00sid-live", now.Add(time.Second), interval) {
		t.Fatal("throttle stopped suppressing within the interval")
	}

	if throttle.suppressed("room\x00user\x00sid-live", now.Add(2*interval), interval) {
		t.Fatal("throttle suppressed past the interval")
	}
}

func TestCatalogRefreshThrottleKeepsHotKeysAcrossACapSweep(t *testing.T) {
	t.Parallel()

	const interval = time.Minute

	throttle := &catalogRefreshThrottle{}
	base := time.Date(2026, time.April, 5, 15, 4, 5, 0, time.UTC)
	hot := base.Add(2 * interval)

	for index := range maxCatalogRefreshEntries - 1 {
		throttle.mark(fmt.Sprintf("room\x00user\x00stale-%d", index), base, interval)
	}

	throttle.mark("room\x00user\x00sid-hot", hot, interval)

	if size := throttle.size(); size != maxCatalogRefreshEntries {
		t.Fatalf("throttle size = %d before the sweep, want %d", size, maxCatalogRefreshEntries)
	}

	throttle.mark("room\x00user\x00sid-fresh", hot, interval)

	if !throttle.suppressed("room\x00user\x00sid-hot", hot.Add(time.Second), interval) {
		t.Fatal("cap sweep dropped a key that was still inside its interval")
	}

	if throttle.suppressed("room\x00user\x00stale-0", hot, interval) {
		t.Fatal("cap sweep kept an entry that can no longer suppress")
	}

	if size := throttle.size(); size != 2 {
		t.Fatalf("throttle size = %d after the sweep, want only the two live entries", size)
	}
}

func TestAppendExchangeIndexesOnlyManagedSessions(t *testing.T) {
	t.Parallel()

	for _, testCase := range []struct {
		name      string
		sid       string
		managed   bool
		wantIndex []string
	}{
		{name: "managed session", sid: "01JQZ0R8V5N2QX8T4WYK3ZB7HD", managed: true, wantIndex: []string{"01JQZ0R8V5N2QX8T4WYK3ZB7HD"}},
		{name: "room scope id", sid: "room-1:thread-1:user-1", managed: false, wantIndex: nil},
	} {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			repo, _, client := newTestRepository(t)
			if err := repo.AppendExchange(t.Context(), AppendParams{
				SID: testCase.sid, RoomID: appendTestRoomID, UserID: appendTestUserID,
				ManagedSession: testCase.managed,
				UserTurn:       memtypes.Turn{Content: "질문", Role: memtypes.RoleUser},
				AssistTurn:     memtypes.Turn{Content: "답변", Role: memtypes.RoleAssistant},
				TTLSeconds:     120, Model: testModelGPT54,
			}); err != nil {
				t.Fatalf("AppendExchange() error = %v", err)
			}

			index, err := client.Do(t.Context(), client.B().Zrange().Key(appendTestIndexKey).Min("0").Max("-1").Build()).AsStrSlice()
			if err != nil {
				t.Fatalf("Zrange(index) error = %v", err)
			}

			if !slices.Equal(index, testCase.wantIndex) {
				t.Fatalf("index = %#v, want %#v", index, testCase.wantIndex)
			}
		})
	}
}
