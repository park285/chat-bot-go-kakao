package app

import (
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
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
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		nil,
		&config.Config{
			IrisConfig: config.IrisConfig{IrisWebhookToken: webhookToken}, WebhookConfig: config.WebhookConfig{
				WebhookWorkerCount:    1,
				WebhookQueueSize:      1,
				WebhookEnqueueTimeout: time.Second,
				WebhookHandlerTimeout: time.Second,
				WebhookDedupTTL:       time.Second,
				WebhookDedupTimeout:   time.Second,
				WebhookMaxBodyBytes:   1 << 20,
			},
		},
		signalMsgHandler{called: called},
		&recordingWebhookTaskPool{},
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
		if msg == nil || msg.Room != testRoomID {
			t.Fatalf("handled msg = %#v", msg)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for webhook handler callback")
	}
}

func TestBuildIrisWebhookHandler_UsesInjectedTaskPool(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	//nolint:gosec // 테스트용 webhook auth fixture다.
	webhookToken := "cfg-webhook-token"
	called := make(chan *iris.Message, 1)
	taskPool := &recordingWebhookTaskPool{}

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		nil,
		&config.Config{
			IrisConfig: config.IrisConfig{IrisWebhookToken: webhookToken}, WebhookConfig: config.WebhookConfig{
				WebhookWorkerCount:    1,
				WebhookQueueSize:      1,
				WebhookEnqueueTimeout: time.Second,
				WebhookHandlerTimeout: time.Second,
				WebhookDedupTTL:       time.Second,
				WebhookDedupTimeout:   time.Second,
				WebhookMaxBodyBytes:   1 << 20,
			},
		},
		signalMsgHandler{called: called},
		taskPool,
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
	req.Header.Set(iris.HeaderIrisMessageID, "mid-unit-pool-1")

	rec := httptest.NewRecorder()
	wh.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusOK)
	}

	select {
	case msg := <-called:
		if msg == nil || msg.Room != testRoomID {
			t.Fatalf("handled msg = %#v", msg)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for webhook handler callback")
	}

	if got := taskPool.calls.Load(); got != 1 {
		t.Fatalf("SubmitWait calls = %d, want 1", got)
	}
}

type recordingWebhookTaskPool struct {
	calls atomic.Int32
}

func (p *recordingWebhookTaskPool) SubmitWait(task func()) bool {
	p.calls.Add(1)

	if task != nil {
		task()
	}

	return true
}
