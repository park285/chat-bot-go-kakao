package app

import (
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

func TestBuildIrisWebhookHandler_UsesConfiguredWebhookTokenWithoutEnvFallback(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	//nolint:gosec // 테스트용 webhook auth fixture다.
	webhookToken := "cfg-webhook-token"
	called := make(chan *iris.Message, 1)

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.NewTextHandler(io.Discard, nil)),
		observability.NewMetrics(),
		nil,
		&config.Config{
			IrisWebhookToken:      webhookToken,
			WebhookWorkerCount:    1,
			WebhookQueueSize:      1,
			WebhookEnqueueTimeout: time.Second,
			WebhookHandlerTimeout: time.Second,
			WebhookDedupTTL:       time.Second,
			WebhookDedupTimeout:   time.Second,
			WebhookMaxBodyBytes:   1 << 20,
		},
		signalMsgHandler{called: called},
	)
	if err != nil {
		t.Fatalf("buildIrisWebhookHandler() error = %v", err)
	}

	t.Cleanup(func() {
		if closeErr := wh.Close(); closeErr != nil {
			t.Errorf("wh.Close() error = %v", closeErr)
		}
	})

	req := httptest.NewRequestWithContext(
		t.Context(),
		http.MethodPost,
		iris.PathWebhook,
		strings.NewReader(`{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`),
	)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(iris.HeaderIrisToken, webhookToken)
	req.Header.Set(iris.HeaderIrisMessageID, "mid-unit-1")

	rec := httptest.NewRecorder()
	wh.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusOK)
	}

	select {
	case msg := <-called:
		if msg == nil || msg.Room != "room-1" {
			t.Fatalf("handled msg = %#v", msg)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for webhook handler callback")
	}
}
