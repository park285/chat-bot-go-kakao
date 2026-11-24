package memoryv2

import (
	"testing"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestAppendExchangeSkipsDuplicateIdempotencyKeyAndAppendsDistinctKey(t *testing.T) {
	t.Parallel()

	repo := newTestRepository(t)
	sid := testSID
	params := AppendParams{
		SID: sid, RoomID: appendTestRoomID, UserID: appendTestUserID, IdempotencyKey: "message:1",
		UserTurn: memtypes.Turn{Content: "첫 질문", Role: memtypes.RoleUser}, AssistTurn: memtypes.Turn{Content: "첫 답변", Role: memtypes.RoleAssistant},
		TTLSeconds: 120, Model: testModelGPT54,
	}

	if err := repo.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(first) error = %v", err)
	}

	first, err := repo.LoadRecentMeta(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadRecentMeta(first) error = %v", err)
	}

	params.UserTurn.Content = "중복 질문"
	params.AssistTurn.Content = "중복 답변"

	if err = repo.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(duplicate) error = %v", err)
	}

	duplicate, err := repo.LoadRecentMeta(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadRecentMeta(duplicate) error = %v", err)
	}

	if duplicate.TurnSeq != first.TurnSeq || duplicate.ExchangeSeq != first.ExchangeSeq {
		t.Fatalf("duplicate meta = %#v, want unchanged %#v", duplicate, first)
	}

	params.IdempotencyKey = "message:2"
	params.UserTurn.Content = "둘째 질문"
	params.AssistTurn.Content = "둘째 답변"

	if err = repo.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(distinct) error = %v", err)
	}

	stored := mustLoadSnapshot(t, repo, sid, "distinct").Recent
	if len(stored) != 4 || stored[0].Content != "첫 질문" || stored[2].Content != "둘째 질문" {
		t.Fatalf("stored turns = %#v, want two distinct exchanges", stored)
	}
}

func TestAppendExchangeRecognizesAppliedKeyAfterRepositoryRestart(t *testing.T) {
	t.Parallel()

	repo := newTestRepository(t)
	params := AppendParams{
		SID: testSID, RoomID: appendTestRoomID, UserID: appendTestUserID, IdempotencyKey: "message:restart",
		UserTurn: memtypes.Turn{Content: "질문", Role: memtypes.RoleUser}, AssistTurn: memtypes.Turn{Content: "답변", Role: memtypes.RoleAssistant},
		TTLSeconds: 120, Model: testModelGPT54,
	}

	if err := repo.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(first) error = %v", err)
	}

	restarted := NewRepository(repo.pool, nil, 0)
	if err := restarted.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(restart retry) error = %v", err)
	}

	if stored := mustLoadSnapshot(t, restarted, params.SID, "restarted").Recent; len(stored) != 2 {
		t.Fatalf("len(stored) = %d, want one exchange after restart retry", len(stored))
	}
}
