package memoryv2

import (
	"fmt"
	"sync"
	"testing"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestAppendExchangeAppendsWithoutTrimAndUpdatesRecentMeta(t *testing.T) {
	t.Parallel()

	repo := newTestRepository(t)
	sid := testSID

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

	stored := mustLoadSnapshot(t, repo, sid, "appended").Recent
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

func TestAppendExchangeSerializesConcurrentAppendsForSameSession(t *testing.T) {
	t.Parallel()

	repo := newTestRepository(t)
	sid := testSID

	const appenders = 8

	errCh := make(chan error, appenders)

	var wg sync.WaitGroup

	for i := range appenders {
		wg.Go(func() {
			err := appendExchangeForRepoTest(t, NewRepository(repo.pool, nil, 0), sid, memtypes.RequestUsage{}, fmt.Sprintf("질문-%02d", i), fmt.Sprintf("답변-%02d", i))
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

	stored := mustLoadSnapshot(t, repo, sid, "concurrent").Recent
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

func appendExchangeForRepoTest(t *testing.T, repo *Repository, sid string, usage memtypes.RequestUsage, userContent, assistContent string) error {
	t.Helper()

	err := repo.AppendExchange(t.Context(), AppendParams{
		SID:        sid,
		RoomID:     appendTestRoomID,
		UserID:     appendTestUserID,
		UserTurn:   memtypes.Turn{Content: userContent, Role: memtypes.RoleUser},
		AssistTurn: memtypes.Turn{Content: assistContent, Role: memtypes.RoleAssistant},
		Usage:      usage,
		TTLSeconds: 120,
		Model:      testModelGPT54,
	})
	if err != nil {
		return fmt.Errorf("append exchange for repo test: %w", err)
	}

	return nil
}
