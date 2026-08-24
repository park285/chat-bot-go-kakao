package pipeline

import (
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func testMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML("bot:\n  errors:\n    template_failed: template error\n  notify:\n    progress: generating\n    progress_extended: still generating")
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

func testMeta() *types.MessageContext {
	return &types.MessageContext{
		RoomID:             "room-test",
		ThreadID:           "thread-test",
		UserID:             "user-test",
		CanonicalMessageID: "message:test",
	}
}

func testMetaManaged(sessionID string) *types.MessageContext {
	return &types.MessageContext{
		RoomID:             "room-test",
		ThreadID:           "thread-test",
		UserID:             "user-test",
		ActiveSessionID:    sessionID,
		CanonicalMessageID: "message:test-managed",
	}
}

func testLogger() *slog.Logger {
	return slog.New(slog.DiscardHandler)
}
