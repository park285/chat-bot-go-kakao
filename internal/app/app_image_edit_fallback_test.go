package app

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/openaicompattest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestOpenAIImageCreatorEditRefusalIsTerminal(t *testing.T) {
	t.Parallel()

	var (
		edits     atomic.Int32
		responses atomic.Int32
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case "/v1/images/edits":
			edits.Add(1)
			w.Header().Set("Content-Type", "application/json")
			w.WriteHeader(http.StatusBadRequest)
			testutil.WriteResponse(t, w, `{"error":{"message":"private-provider-message","type":"image_generation_user_error","code":"moderation_blocked","moderation_details":{"moderation_stage":"input","categories":["sexual"]}}}`)
		case "/v1/responses":
			responses.Add(1)
			t.Error("image edit refusal must not fall back to Responses")
		default:
			t.Errorf("path = %q, want /v1/images/edits", r.URL.Path)
		}
	}))
	defer server.Close()

	client := openaicompattest.NewClient(t, server.URL+"/v1", "proxy-key", appTestImageModel, appTestImageModeration, &openaicompat.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	adapter := newTestOpenAIImageCreator(client)

	_, err := adapter.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:            "이 캐릭을 고슴도치 버전으로 만들어줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         types.ImageDownloadResult{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if !errors.Is(err, draw.ErrImageGenerationRefused) {
		t.Fatalf("GenerateImageEdit() error = %v, want terminal draw.ErrImageGenerationRefused", err)
	}

	if strings.Contains(err.Error(), "private-provider-message") {
		t.Fatalf("GenerateImageEdit() leaked provider message: %v", err)
	}

	if got := edits.Load(); got != 1 {
		t.Fatalf("edits endpoint requests = %d, want exactly 1", got)
	}

	if got := responses.Load(); got != 0 {
		t.Fatalf("responses endpoint requests = %d, want 0", got)
	}
}
