package app

import (
	"bytes"
	"context"
	"fmt"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v3/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type durableTestHandler struct {
	admitted chan *webhook.Message
	handled  chan *webhook.Message
	err      error
}

func (h *durableTestHandler) AdmitMessage(_ context.Context, message *webhook.Message) error {
	if h.admitted != nil {
		h.admitted <- message
	}

	return h.err
}

func (h *durableTestHandler) HandleMessage(_ context.Context, message *webhook.Message) {
	if h.handled != nil {
		handled := h.handled
		handled <- message
	}
}

func TestBuildIrisDurableWebhookHandler_UsesAdmissionBeforeOK(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	webhookToken := testConfiguredWebhookToken
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	handler := &durableTestHandler{
		admitted: make(chan *webhook.Message, 1),
		handled:  make(chan *webhook.Message, 1),
	}

	wh, err := buildIrisDurableWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		valkeyEnv.client,
		&config.Config{
			IrisWebhookToken:      webhookToken,
			WebhookEnqueueTimeout: time.Second,
			WebhookDedupTTL:       time.Second,
			WebhookDedupTimeout:   time.Second,
			WebhookMaxBodyBytes:   1 << 20,
		},
		handler,
	)
	if err != nil {
		t.Fatalf("buildIrisDurableWebhookHandler() error = %v", err)
	}

	testutil.CloseOnCleanup(t, "wh.Close", wh.Close)

	body := `{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1","messageId":"mid-durable-1"}`
	rec := serveIrisWebhookForTest(t, wh, "mid-durable-1", body)

	if rec.Code != http.StatusOK {
		t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusOK)
	}

	select {
	case admitted := <-handler.admitted:
		if admitted == nil || admitted.JSON == nil || admitted.JSON.MessageID != "mid-durable-1" {
			t.Fatalf("admitted = %#v, want durable message identity", admitted)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for durable admission")
	}

	select {
	case <-handler.handled:
		t.Fatal("durable admission path called in-memory handler")
	default:
	}
}

func TestBuildIrisDurableWebhookHandlerRejectsMissingOrMismatchedBodyMessageID(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	handler := &durableTestHandler{admitted: make(chan *webhook.Message, 1)}

	wh, err := buildIrisDurableWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		valkeyEnv.client,
		&config.Config{
			IrisWebhookToken:      testConfiguredWebhookToken,
			WebhookEnqueueTimeout: time.Second,
			WebhookDedupTTL:       time.Second,
			WebhookDedupTimeout:   time.Second,
			WebhookMaxBodyBytes:   1 << 20,
		},
		handler,
	)
	if err != nil {
		t.Fatalf("buildIrisDurableWebhookHandler() error = %v", err)
	}

	testutil.CloseOnCleanup(t, "wh.Close", wh.Close)

	for _, tc := range []struct {
		name string
		body string
	}{
		{name: "header only", body: `{"text":"hello","room":"room-1","sender":"user","userId":"user-1"}`},
		{name: "mismatch", body: `{"text":"hello","room":"room-1","sender":"user","userId":"user-1","messageId":"other"}`},
	} {
		t.Run(tc.name, func(t *testing.T) {
			rec := serveIrisWebhookForTest(t, wh, "mid-required", tc.body)
			if rec.Code != http.StatusBadRequest {
				t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusBadRequest)
			}

			select {
			case message := <-handler.admitted:
				t.Fatalf("invalid message identity unexpectedly admitted: %#v", message)
			default:
			}
		})
	}
}

func TestBuildIrisDurableWebhookHandler_RequireHMACRejectsUnsignedTokenFallback(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	handler := &durableTestHandler{admitted: make(chan *webhook.Message, 1)}

	wh, err := buildIrisDurableWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		valkeyEnv.client,
		&config.Config{
			IrisWebhookToken:      testConfiguredWebhookToken,
			WebhookEnqueueTimeout: time.Second,
			WebhookDedupTTL:       time.Second,
			WebhookDedupTimeout:   time.Second,
			WebhookMaxBodyBytes:   1 << 20,
		},
		handler,
	)
	if err != nil {
		t.Fatalf("buildIrisDurableWebhookHandler() error = %v", err)
	}

	testutil.CloseOnCleanup(t, "wh.Close", wh.Close)

	body := `{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1","messageId":"mid-durable-require-hmac-1"}`
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "https://chatbotgo.example"+webhook.PathWebhook, strings.NewReader(body))
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("X-Iris-Token", testConfiguredWebhookToken)
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-durable-require-hmac-1")

	rec := httptest.NewRecorder()
	wh.ServeHTTP(rec, req)

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusUnauthorized)
	}

	select {
	case message := <-handler.admitted:
		t.Fatalf("unsigned request unexpectedly admitted: %#v", message)
	default:
	}
}

func TestBuildIrisDurableWebhookHandlerRejectsMissingValkeyNonceOwner(t *testing.T) {
	t.Parallel()

	wh, err := buildIrisDurableWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		nil,
		&config.Config{IrisWebhookToken: testConfiguredWebhookToken},
		&durableTestHandler{},
	)
	if wh != nil {
		t.Fatal("buildIrisDurableWebhookHandler() returned a handler without a Valkey nonce owner")
	}

	if err == nil || !strings.Contains(err.Error(), "valkey client is required") {
		t.Fatalf("buildIrisDurableWebhookHandler() error = %v, want missing Valkey error", err)
	}
}

func TestBuildIrisDurableWebhookHandler_MalformedJSONDoesNotReachAdmission(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	handler := &durableTestHandler{admitted: make(chan *webhook.Message, 1)}

	wh, err := buildIrisDurableWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		valkeyEnv.client,
		&config.Config{
			IrisWebhookToken:      testConfiguredWebhookToken,
			WebhookEnqueueTimeout: time.Second,
			WebhookDedupTTL:       time.Second,
			WebhookDedupTimeout:   time.Second,
			WebhookMaxBodyBytes:   1 << 20,
		},
		handler,
	)
	if err != nil {
		t.Fatalf("buildIrisDurableWebhookHandler() error = %v", err)
	}

	testutil.CloseOnCleanup(t, "wh.Close", wh.Close)

	rec := serveIrisWebhookForTest(t, wh, "mid-durable-malformed-1", `{"text":"!질문 hello"`)
	if rec.Code != http.StatusBadRequest {
		t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusBadRequest)
	}

	select {
	case message := <-handler.admitted:
		t.Fatalf("malformed request unexpectedly admitted: %#v", message)
	default:
	}
}

func TestBuildIrisDurableWebhookHandler_SkipsDeadHandlerWarning(t *testing.T) {
	webhookToken := testConfiguredWebhookToken
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	handler := &durableTestHandler{
		admitted: make(chan *webhook.Message, 1),
		handled:  make(chan *webhook.Message, 1),
	}
	logBuf := &syncLogBuffer{}

	wh, err := buildIrisDurableWebhookHandler(
		t.Context(),
		slog.New(slog.NewTextHandler(logBuf, nil)),
		observability.NewMetrics(),
		valkeyEnv.client,
		&config.Config{
			IrisWebhookToken:      webhookToken,
			WebhookEnqueueTimeout: time.Second,
			WebhookDedupTTL:       time.Second,
			WebhookDedupTimeout:   time.Second,
			WebhookMaxBodyBytes:   1 << 20,
		},
		handler,
	)
	if err != nil {
		t.Fatalf("buildIrisDurableWebhookHandler() error = %v", err)
	}

	testutil.CloseOnCleanup(t, "wh.Close", wh.Close)

	if logs := logBuf.String(); strings.Contains(logs, "durable admission mode") {
		t.Fatalf("durable constructor logged dead-handler warn:\n%s", logs)
	}

	body := `{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1","messageId":"mid-durable-ctor-1"}`
	rec := serveIrisWebhookForTest(t, wh, "mid-durable-ctor-1", body)

	if rec.Code != http.StatusOK {
		t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusOK)
	}

	select {
	case admitted := <-handler.admitted:
		if admitted == nil || admitted.Room != testRoomID {
			t.Fatalf("admitted msg = %#v", admitted)
		}
	default:
		t.Fatal("message was not admitted before 200 OK")
	}
}

type syncLogBuffer struct {
	mu  sync.Mutex
	buf bytes.Buffer
}

func (b *syncLogBuffer) Write(p []byte) (int, error) {
	b.mu.Lock()
	defer b.mu.Unlock()

	n, err := b.buf.Write(p)
	if err != nil {
		return n, fmt.Errorf("write log buffer: %w", err)
	}

	return n, nil
}

func (b *syncLogBuffer) String() string {
	b.mu.Lock()
	defer b.mu.Unlock()

	return b.buf.String()
}
