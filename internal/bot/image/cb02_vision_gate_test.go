package image

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCB02ImageDownloadProceedsWhenVisionSupported_253f5ecd(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	ctrl := h.controller()
	ctrl.ProcessImageSources(t.Context(), &types.MessageContext{UserID: "user-1", RoomID: "room-1"}, URLSources([]string{"https://cdn.example/image.jpg"}), "describe")

	if len(h.downloadURLs) != 1 {
		t.Fatalf("download not attempted with vision support: %#v", h.downloadURLs)
	}

	if len(h.answer.calls) != 1 {
		t.Fatalf("answer pipeline did not run: %#v", h.answer.calls)
	}
}
