package memoryv2

import (
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestAppendExchangeAppendsWithoutTrimAndUpdatesRecentMeta(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-append"

	if err := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{InputTokens: 111, OutputTokens: 22, CachedInput: 7}, "첫 질문", "첫 답변"); err != nil {
		t.Fatalf("AppendExchange(first) error = %v", err)
	}

	firstMeta, err := repo.LoadRecentMeta(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadRecentMeta(first) error = %v", err)
	}

	if firstMeta.TurnSeq != 2 || firstMeta.ExchangeSeq != 1 {
		t.Fatalf("first meta = %#v", firstMeta)
	}

	if appendErr := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{InputTokens: 222, OutputTokens: 33, CachedInput: 8}, "둘 질문", "둘 답변"); appendErr != nil {
		t.Fatalf("AppendExchange(second) error = %v", appendErr)
	}

	stored := loadStoredTurns(t, client, sid)
	if len(stored) != 4 {
		t.Fatalf("len(stored) = %d, want 4", len(stored))
	}

	if stored[0].Content != "첫 질문" || stored[3].Content != "둘 답변" {
		t.Fatalf("stored turns = %#v", stored)
	}

	snapshot, err := repo.Load(t.Context(), sid)
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if snapshot.RecentMeta.RecentTurnsExact != 4 || snapshot.RecentMeta.RecentExchangesExact != 2 {
		t.Fatalf("snapshot.RecentMeta = %#v", snapshot.RecentMeta)
	}

	if snapshot.RecentMeta.LastRequestInputTokens != 222 || snapshot.RecentMeta.LastRequestOutputTokens != 33 || snapshot.RecentMeta.LastRequestCachedInputTokens != 8 {
		t.Fatalf("snapshot.RecentMeta = %#v", snapshot.RecentMeta)
	}

	if snapshot.RecentMeta.UpdatedAt.IsZero() {
		t.Fatalf("snapshot.RecentMeta.UpdatedAt = %v, want non-zero updated_at_ms propagation", snapshot.RecentMeta.UpdatedAt)
	}
}

func TestAppendExchangeRespectsPinnedSessionTTLException(t *testing.T) {
	t.Parallel()

	repo, server, client := newTestRepository(t)
	sid := "sid-pinned"

	if err := client.Do(t.Context(), client.B().Set().Key(PinnedKey(sid)).Value("1").Build()).Error(); err != nil {
		t.Fatalf("Set(pinned) error = %v", err)
	}

	if err := repo.AppendExchange(t.Context(), AppendParams{
		SID:        sid,
		RoomID:     appendTestRoomID,
		UserID:     appendTestUserID,
		UserTurn:   memtypes.Turn{Content: "질문", Role: memtypes.RoleUser},
		AssistTurn: memtypes.Turn{Content: "답변", Role: memtypes.RoleAssistant},
		TTLSeconds: 120,
		Model:      testModelGPT54,
	}); err != nil {
		t.Fatalf("AppendExchange() error = %v", err)
	}

	if ttl := server.TTL(RecentKey(sid)); ttl > 0 {
		t.Fatalf("TTL(recent) = %v, want no ttl for pinned session", ttl)
	}
}

func TestAppendExchangeRefreshesCatalogActiveAndIndexKeys(t *testing.T) {
	t.Parallel()

	repo, server, client := newTestRepository(t)
	sid := "sid-active-index"
	activeKey := "chatbot:active-session:{room-1}:user-1"
	indexKey := appendTestIndexKey

	if err := client.Do(t.Context(), client.B().Set().Key(activeKey).Value(sid).Build()).Error(); err != nil {
		t.Fatalf("Set(active) error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Expire().Key(activeKey).Seconds(30).Build()).Error(); err != nil {
		t.Fatalf("Expire(active) error = %v", err)
	}

	if err := repo.AppendExchange(t.Context(), AppendParams{
		SID:            sid,
		RoomID:         appendTestRoomID,
		ManagedSession: true,
		UserID:         appendTestUserID,
		UserTurn:       memtypes.Turn{Content: "질문", Role: memtypes.RoleUser},
		AssistTurn:     memtypes.Turn{Content: "답변", Role: memtypes.RoleAssistant},
		TTLSeconds:     120,
		Model:          testModelGPT54,
	}); err != nil {
		t.Fatalf("AppendExchange() error = %v", err)
	}

	if ttl := server.TTL(activeKey); ttl <= 30*time.Second {
		t.Fatalf("TTL(active) = %v, want refresh beyond prior 30s TTL", ttl)
	}

	index, err := client.Do(t.Context(), client.B().Zrange().Key(indexKey).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 || index[0] != sid {
		t.Fatalf("index = %#v, want [%q]", index, sid)
	}
}

func TestAppendExchangeKeepsResultWhenCatalogRefreshFails(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-catalog-refresh-fail"
	indexKey := appendTestIndexKey

	var logBuf strings.Builder

	repo.logger = slog.New(slog.NewTextHandler(&logBuf, nil))

	if err := client.Do(t.Context(), client.B().Set().Key(indexKey).Value("not-a-zset").Build()).Error(); err != nil {
		t.Fatalf("Set(index as string) error = %v", err)
	}

	if err := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{}, "질문", "답변"); err != nil {
		t.Fatalf("AppendExchange() error = %v, want nil despite catalog refresh failure", err)
	}

	meta, err := repo.LoadRecentMeta(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadRecentMeta() error = %v", err)
	}

	if meta.TurnSeq != 2 || meta.ExchangeSeq != 1 {
		t.Fatalf("meta = %#v, want appended sequences despite catalog refresh failure", meta)
	}

	stored := loadStoredTurns(t, client, sid)
	if len(stored) != 2 {
		t.Fatalf("len(stored) = %d, want 2", len(stored))
	}

	if !strings.Contains(logBuf.String(), "session_append_catalog_refresh_failed") {
		t.Fatalf("log = %q, want catalog refresh warn", logBuf.String())
	}

	if delErr := client.Do(t.Context(), client.B().Del().Key(indexKey).Build()).Error(); delErr != nil {
		t.Fatalf("Del(index) error = %v", delErr)
	}

	if appendErr := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{}, "둘 질문", "둘 답변"); appendErr != nil {
		t.Fatalf("AppendExchange(second) error = %v", appendErr)
	}

	index, err := client.Do(t.Context(), client.B().Zrange().Key(indexKey).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 || index[0] != sid {
		t.Fatalf("index = %#v, want [%q] recovered by next append", index, sid)
	}
}

func TestRefreshAppendCatalogKeysLogsNilAndShortResults(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)

	for _, results := range [][]valkey.ValkeyResult{nil, make([]valkey.ValkeyResult, 1)} {
		var logBuf strings.Builder

		repo.logger = slog.New(slog.NewTextHandler(&logBuf, nil))
		repo.refreshAppendCatalogKeys(t.Context(), shortDoMultiClient{Client: client, results: results}, AppendParams{
			SID:            "sid-short-catalog",
			RoomID:         appendTestRoomID,
			UserID:         appendTestUserID,
			ManagedSession: true,
			TTLSeconds:     120,
		}, repo.now())

		if !strings.Contains(logBuf.String(), "session_append_catalog_refresh_failed") || !strings.Contains(logBuf.String(), "result count") {
			t.Fatalf("refreshAppendCatalogKeys(len=%d) log = %q, want count warning", len(results), logBuf.String())
		}
	}
}

func TestAppendExchangeThrottlesCatalogRefreshAfterSuccess(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-throttle"
	indexKey := appendTestIndexKey

	base := time.Date(2026, time.April, 5, 15, 4, 5, 0, time.UTC)
	current := base

	repo.now = func() time.Time { return current }

	if err := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{}, "첫 질문", "첫 답변"); err != nil {
		t.Fatalf("AppendExchange(first) error = %v", err)
	}

	if err := client.Do(t.Context(), client.B().Del().Key(indexKey).Build()).Error(); err != nil {
		t.Fatalf("Del(index) error = %v", err)
	}

	current = base.Add(10 * time.Second)

	if err := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{}, "둘 질문", "둘 답변"); err != nil {
		t.Fatalf("AppendExchange(second) error = %v", err)
	}

	exists, err := client.Do(t.Context(), client.B().Exists().Key(indexKey).Build()).AsInt64()
	if err != nil {
		t.Fatalf("Exists(index) error = %v", err)
	}

	if exists != 0 {
		t.Fatal("index recreated within throttle interval, want skipped refresh")
	}

	current = base.Add(31 * time.Second)

	if appendErr := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{}, "셋 질문", "셋 답변"); appendErr != nil {
		t.Fatalf("AppendExchange(third) error = %v", appendErr)
	}

	index, err := client.Do(t.Context(), client.B().Zrange().Key(indexKey).Min("0").Max("-1").Build()).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if len(index) != 1 || index[0] != sid {
		t.Fatalf("index = %#v, want [%q] refreshed after interval elapsed", index, sid)
	}
}

func TestAppendExchangeSerializesConcurrentAppendsForSameSession(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-concurrent-append"

	const appenders = 8

	errCh := make(chan error, appenders)

	var wg sync.WaitGroup

	for i := range appenders {
		wg.Go(func() {
			err := appendExchangeForRepoTest(t, repo, sid, memtypes.RequestUsage{}, fmt.Sprintf("질문-%02d", i), fmt.Sprintf("답변-%02d", i))
			errCh <- err
		})
	}

	wg.Wait()
	close(errCh)

	for err := range errCh {
		if err != nil {
			t.Fatalf("AppendExchange() error = %v", err)
		}
	}

	stored := loadStoredTurns(t, client, sid)
	if len(stored) != appenders*2 {
		t.Fatalf("len(stored) = %d, want %d", len(stored), appenders*2)
	}

	turnIDs := make(map[int64]bool, len(stored))
	exchangeIDs := make(map[int64]int, appenders)

	for _, turn := range stored {
		if turnIDs[turn.TurnID] {
			t.Fatalf("duplicate turn id %d in %#v", turn.TurnID, stored)
		}

		turnIDs[turn.TurnID] = true
		exchangeIDs[turn.ExchangeID]++
	}

	for turnID := int64(1); turnID <= int64(appenders*2); turnID++ {
		if !turnIDs[turnID] {
			t.Fatalf("missing turn id %d in %#v", turnID, stored)
		}
	}

	for exchangeID := int64(1); exchangeID <= int64(appenders); exchangeID++ {
		if exchangeIDs[exchangeID] != 2 {
			t.Fatalf("exchange id %d count = %d, want 2; stored=%#v", exchangeID, exchangeIDs[exchangeID], stored)
		}
	}

	snapshot, err := repo.Load(t.Context(), sid)
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if snapshot.RecentMeta.TurnSeq != appenders*2 || snapshot.RecentMeta.ExchangeSeq != appenders {
		t.Fatalf("snapshot.RecentMeta = %#v, want turn_seq=%d exchange_seq=%d", snapshot.RecentMeta, appenders*2, appenders)
	}
}

func appendExchangeForRepoTest(t *testing.T, repo *ValkeyRepository, sid string, usage memtypes.RequestUsage, userContent, assistContent string) error {
	t.Helper()

	err := repo.AppendExchange(t.Context(), AppendParams{
		SID:            sid,
		RoomID:         appendTestRoomID,
		UserID:         appendTestUserID,
		ManagedSession: true,
		UserTurn:       memtypes.Turn{Content: userContent, Role: memtypes.RoleUser},
		AssistTurn:     memtypes.Turn{Content: assistContent, Role: memtypes.RoleAssistant},
		Usage:          usage,
		TTLSeconds:     120,
		Model:          testModelGPT54,
	})
	if err != nil {
		return fmt.Errorf("append exchange for repo test: %w", err)
	}

	return nil
}
