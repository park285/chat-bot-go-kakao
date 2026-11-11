package memoryv2

import (
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

const (
	appendTestRoomID   = "room-1"
	appendTestUserID   = "user-1"
	appendTestIndexKey = "chatbot:session-index:{room-1}:user-1"
)

func TestAppendExchangeSkipsDuplicateIdempotencyKeyAndAppendsDistinctKey(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-idempotent"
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

	stored := loadStoredTurns(t, client, sid)
	if len(stored) != 4 || stored[0].Content != "첫 질문" || stored[2].Content != "둘째 질문" {
		t.Fatalf("stored turns = %#v, want two distinct exchanges", stored)
	}
}

func TestAppendExchangeRecognizesAppliedKeyAfterRepositoryRestart(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	params := AppendParams{
		SID: "sid-restart", RoomID: appendTestRoomID, UserID: appendTestUserID, IdempotencyKey: "message:restart",
		UserTurn: memtypes.Turn{Content: "질문", Role: memtypes.RoleUser}, AssistTurn: memtypes.Turn{Content: "답변", Role: memtypes.RoleAssistant},
		TTLSeconds: 120, Model: testModelGPT54,
	}

	if err := repo.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(first) error = %v", err)
	}

	restarted := NewValkeyRepository(client, RoughEstimator{}, DefaultRecentEmergencyCeiling)
	if err := restarted.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(restart retry) error = %v", err)
	}

	if stored := loadStoredTurns(t, client, params.SID); len(stored) != 2 {
		t.Fatalf("len(stored) = %d, want one exchange after restart retry", len(stored))
	}
}

func TestAppendExchangeAppliedMarkerFollowsTTLAndPinnedState(t *testing.T) {
	t.Parallel()

	t.Run("ttl", func(t *testing.T) {
		t.Parallel()

		repo, server, _ := newTestRepository(t)
		params := AppendParams{
			SID: "sid-marker-ttl", RoomID: appendTestRoomID, UserID: appendTestUserID, IdempotencyKey: "message:ttl",
			UserTurn: memtypes.Turn{Content: "질문", Role: memtypes.RoleUser}, AssistTurn: memtypes.Turn{Content: "답변", Role: memtypes.RoleAssistant},
			TTLSeconds: 120, Model: testModelGPT54,
		}

		if err := repo.AppendExchange(t.Context(), params); err != nil {
			t.Fatalf("AppendExchange() error = %v", err)
		}

		if ttl := server.TTL(AppliedExchangesKey(params.SID)); ttl <= 0 || ttl > 120*time.Second {
			t.Fatalf("TTL(applied exchanges) = %v, want positive <= 120s", ttl)
		}
	})

	t.Run("pinned", func(t *testing.T) {
		t.Parallel()

		repo, server, client := newTestRepository(t)
		params := AppendParams{
			SID: "sid-marker-pinned", RoomID: appendTestRoomID, UserID: appendTestUserID, IdempotencyKey: "message:pinned",
			UserTurn: memtypes.Turn{Content: "질문", Role: memtypes.RoleUser}, AssistTurn: memtypes.Turn{Content: "답변", Role: memtypes.RoleAssistant},
			TTLSeconds: 120, Model: testModelGPT54,
		}

		if err := client.Do(t.Context(), client.B().Set().Key(PinnedKey(params.SID)).Value("1").Build()).Error(); err != nil {
			t.Fatalf("Set(pinned) error = %v", err)
		}

		if err := repo.AppendExchange(t.Context(), params); err != nil {
			t.Fatalf("AppendExchange() error = %v", err)
		}

		if ttl := server.TTL(AppliedExchangesKey(params.SID)); ttl > 0 {
			t.Fatalf("TTL(applied exchanges) = %v, want persisted marker for pinned session", ttl)
		}
	})
}

func assertAppliedExchangeMembership(t *testing.T, client valkey.Client, sid, idempotencyKey string, want bool) {
	t.Helper()

	got, err := client.Do(t.Context(), client.B().Sismember().Key(AppliedExchangesKey(sid)).Member(idempotencyKey).Build()).AsBool()
	if err != nil {
		t.Fatalf("Sismember(%q) error = %v", idempotencyKey, err)
	}

	if got != want {
		t.Fatalf("Sismember(%q) = %v, want %v", idempotencyKey, got, want)
	}
}
