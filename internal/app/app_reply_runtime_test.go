package app

import (
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
)

func TestBuildReplyRuntime_UsesIrisBaseURLWhenConfigured(t *testing.T) {
	t.Parallel()

	var called bool

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			called = true

			if err := json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  "queued",
				RequestID: "reply-1",
				Room:      "room-1",
				Type:      "text",
			}); err != nil {
				t.Fatalf("Encode(reply accepted) error = %v", err)
			}
		case iris.PathReplyStatus + "/reply-1":
			if err := json.NewEncoder(w).Encode(iris.ReplyStatusSnapshot{
				RequestID: "reply-1",
				State:     "handoff_completed",
			}); err != nil {
				t.Fatalf("Encode(reply status) error = %v", err)
			}
		default:
			t.Fatalf("path = %q, want %q or reply status", r.URL.Path, iris.PathReply)
		}
	}))
	defer server.Close()

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})

	cfg.IrisBaseURL = server.URL
	cfg.IrisBotToken = "bot-token"
	cfg.IrisWebhookToken = "webhook-token"

	replys, err := buildReplyRuntime(&botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(io.Discard, nil)),
	}, iris.NewH2CClient("http://127.0.0.1:1", "stub-token", iris.WithTransport("http1")))
	if err != nil {
		t.Fatalf("buildReplyRuntime() error = %v", err)
	}

	if err := replys.ReplySender.SendReply(t.Context(), bot.ReplyCommand{RoomID: "room-1", Message: "hello"}); err != nil {
		t.Fatalf("SendReply() error = %v", err)
	}

	if !called {
		t.Fatal("reply sender did not use configured IRIS_BASE_URL")
	}
}
