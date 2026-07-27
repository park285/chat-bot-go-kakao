package image

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCB02ImageMultimodalCheckedBeforeDownload_253f5ecd(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.answer.noVision = true

	ctrl := h.controller()
	ctrl.ProcessImageQuestion(t.Context(), &types.MessageContext{UserID: "user-1", RoomID: "room-1"}, "https://cdn.example/image.jpg", "describe")

	if len(h.downloadURLs) != 0 {
		t.Fatalf("download was attempted before vision support check: %#v", h.downloadURLs)
	}

	if len(h.answer.calls) != 0 {
		t.Fatalf("answer pipeline ran without vision support: %#v", h.answer.calls)
	}

	if len(h.replies) == 0 {
		t.Fatal("expected a vision-unavailable reply")
	}
}

func TestCB02ImageDownloadProceedsWhenVisionSupported_253f5ecd(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.answer.noVision = false

	ctrl := h.controller()
	ctrl.ProcessImageQuestion(t.Context(), &types.MessageContext{UserID: "user-1", RoomID: "room-1"}, "https://cdn.example/image.jpg", "describe")

	if len(h.downloadURLs) != 1 {
		t.Fatalf("download not attempted with vision support: %#v", h.downloadURLs)
	}

	if len(h.answer.calls) != 1 {
		t.Fatalf("answer pipeline did not run: %#v", h.answer.calls)
	}
}
