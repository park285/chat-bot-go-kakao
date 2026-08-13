package session

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func seedMemoryV2Exchange(t *testing.T, store *Store, sid string, inputTokens int) {
	t.Helper()
	seedMemoryV2ExchangeWithContent(t, store, sid, "질문", "답변", inputTokens)
}

func seedMemoryV2ExchangeWithContent(t *testing.T, store *Store, sid, prompt, answer string, inputTokens int) {
	t.Helper()

	if _, err := store.memoryV2.repo.AppendExchange(t.Context(), memoryv2.AppendParams{
		SID:      sid,
		RoomID:   "room-1",
		UserID:   "user-1",
		UserTurn: memtypes.Turn{Role: memtypes.RoleUser, Content: prompt, ReplayTokensEst: 700},
		AssistTurn: memtypes.Turn{
			Role:            memtypes.RoleAssistant,
			Content:         answer,
			ReplayTokensEst: 700,
		},
		Usage: memtypes.RequestUsage{
			InputTokens:  inputTokens,
			OutputTokens: 300,
		},
		TTLSeconds: store.memoryV2.ttlSeconds,
		Model:      unknownMemoryV2TestModel,
	}); err != nil {
		t.Fatalf("AppendExchange() error = %v", err)
	}
}

func appendMemoryV2ForCompactionTest(t *testing.T, store *Store, sid, prompt, answer string) {
	t.Helper()

	if err := store.appendMemoryV2(t.Context(), sid, true, "room", "user", prompt, answer, cliproxy.TokenUsage{
		InputTokens:  13000,
		OutputTokens: 300,
	}, unknownMemoryV2TestModel); err != nil {
		t.Fatalf("appendMemoryV2(%s) error = %v", prompt, err)
	}
}

func waitForGeneratorCall(t *testing.T, started <-chan int, want int) {
	t.Helper()

	select {
	case call := <-started:
		if call != want {
			t.Fatalf("generator call = %d, want %d", call, want)
		}
	case <-time.After(time.Second):
		t.Fatalf("generator call %d did not start", want)
	}
}

func waitForCompactionIdle(t *testing.T, store *Store, sid string) {
	t.Helper()

	deadline := time.Now().Add(2 * time.Second)
	for time.Now().Before(deadline) {
		if !compactionInFlight(store, sid) {
			return
		}

		time.Sleep(10 * time.Millisecond)
	}

	t.Fatalf("compaction remained in flight for sid %q", sid)
}

func compactionInFlight(store *Store, sid string) bool {
	store.memoryV2.compactMu.Lock()
	defer store.memoryV2.compactMu.Unlock()

	_, inFlight := store.memoryV2.compactInFlight[sid]

	return inFlight
}
