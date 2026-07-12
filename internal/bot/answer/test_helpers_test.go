package answer

import (
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func testMessages() *messageprovider.Provider {
	p, _ := messageprovider.NewFromYAML("bot:\n  errors:\n    template_failed: template error\n  notify:\n    progress: generating\n    progress_extended: still generating")
	return p
}

func testMeta() *messageContext {
	return &messageContext{
		RoomID:   "room-test",
		ThreadID: "thread-test",
		UserID:   "user-test",
	}
}

func testMetaManaged(sessionID string) *messageContext {
	return &messageContext{
		RoomID:          "room-test",
		ThreadID:        "thread-test",
		UserID:          "user-test",
		ActiveSessionID: sessionID,
	}
}

func testLogger() *slog.Logger {
	return slog.New(slog.DiscardHandler)
}
