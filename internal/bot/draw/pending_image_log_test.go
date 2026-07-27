package draw

import (
	"bytes"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestDownloadDrawEditBaseImageAttemptLogRedactsURL(t *testing.T) {
	t.Parallel()

	const sensitiveMarker = "signed-query-token-fragment"

	var logs bytes.Buffer

	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.logger = slog.New(slog.NewJSONHandler(&logs, &slog.HandlerOptions{Level: slog.LevelDebug}))
	})

	_, ok := h.ctrl.downloadDrawEditBaseImage(
		t.Context(),
		&types.MessageContext{RoomID: "redacted-log-room", UserID: "redacted-log-user"},
		"https://cdn.invalid/image?token="+sensitiveMarker,
	)
	if !ok {
		t.Fatal("downloadDrawEditBaseImage() = false, want true")
	}

	if strings.Contains(logs.String(), sensitiveMarker) {
		t.Fatal("draw image download attempt log leaked URL details")
	}

	entries := drawLogEntries(t, &logs)
	if len(entries) != 2 || entries[0]["msg"] != "image_download_attempt" || entries[1]["msg"] != "image_download_success" {
		t.Fatal("draw image download logs did not retain expected redacted events")
	}

	if _, exists := entries[0]["image_url"]; exists {
		t.Fatal("draw image download attempt log contains forbidden image_url field")
	}
}
