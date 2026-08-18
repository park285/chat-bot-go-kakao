package app

import (
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/park285/iris-client-go/v2/webhooksign"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

//nolint:gosec // 테스트용 webhook auth fixture다.
const testConfiguredWebhookToken = "cfg-webhook-token"

func TestBuildIrisWebhookHandler_UsesConfiguredWebhookTokenWithoutEnvFallback(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	webhookToken := testConfiguredWebhookToken
	called := make(chan *webhook.Message, 1)

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		valkeyEnv.client,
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
		"https://chatbotgo.example"+webhook.PathWebhook,
		strings.NewReader(`{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`),
	)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-unit-1")
	signIrisWebhookTestRequest(t, req, webhookToken, `{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`)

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

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	webhookToken := testConfiguredWebhookToken
	called := make(chan *webhook.Message, 1)
	taskPool := &recordingWebhookTaskPool{}

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		valkeyEnv.client,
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
		"https://chatbotgo.example"+webhook.PathWebhook,
		strings.NewReader(`{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`),
	)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-unit-pool-1")
	signIrisWebhookTestRequest(t, req, webhookToken, `{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`)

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

func TestBuildIrisWebhookHandler_RequireHMACRejectsUnsignedTokenFallback(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	webhookToken := testConfiguredWebhookToken
	called := make(chan *webhook.Message, 1)

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		valkeyEnv.client,
		&config.Config{
			IrisConfig: config.IrisConfig{IrisWebhookToken: webhookToken, IrisWebhookRequireHMAC: true}, WebhookConfig: config.WebhookConfig{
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

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "https://chatbotgo.example"+webhook.PathWebhook, strings.NewReader(validIrisWebhookBody))
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("X-Iris-Token", webhookToken)
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-unit-require-hmac-1")

	rec := httptest.NewRecorder()
	wh.ServeHTTP(rec, req)

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusUnauthorized)
	}

	assertNoWebhookCallback(t, called)
}

func TestBuildIrisWebhookHandlerRejectsMissingValkeyNonceOwner(t *testing.T) {
	t.Parallel()

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		nil,
		&config.Config{IrisConfig: config.IrisConfig{IrisWebhookToken: testConfiguredWebhookToken}},
		signalMsgHandler{called: make(chan *webhook.Message, 1)},
		nil,
	)
	if wh != nil {
		t.Fatal("buildIrisWebhookHandler() returned a handler without a Valkey nonce owner")
	}

	if err == nil || !strings.Contains(err.Error(), "valkey client is required") {
		t.Fatalf("buildIrisWebhookHandler() error = %v, want missing Valkey error", err)
	}
}

func TestBuildIrisWebhookHandler_MalformedJSONDoesNotConsumeDedupSlot(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	webhookToken := testConfiguredWebhookToken
	wh, called := newValkeyBackedIrisWebhookHandler(t, webhookToken)

	messageID := "mid-unit-malformed-1"
	malformedRec := serveIrisWebhookForTest(t, wh, webhookToken, messageID, `{"text":"!질문 hello"`)

	if malformedRec.Code != http.StatusBadRequest {
		t.Fatalf("malformed ServeHTTP() status = %d, want %d", malformedRec.Code, http.StatusBadRequest)
	}

	assertNoWebhookCallback(t, called)

	validRec := serveIrisWebhookForTest(t, wh, webhookToken, messageID, validIrisWebhookBody)

	if validRec.Code != http.StatusOK {
		t.Fatalf("valid ServeHTTP() status = %d, want %d", validRec.Code, http.StatusOK)
	}

	assertWebhookCallbackRoom(t, called, testRoomID)
}

const validIrisWebhookBody = `{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`

func newValkeyBackedIrisWebhookHandler(t *testing.T, webhookToken string) (*webhook.Handler, <-chan *webhook.Message) {
	t.Helper()

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	called := make(chan *webhook.Message, 1)

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		valkeyEnv.client,
		&config.Config{
			IrisConfig: config.IrisConfig{IrisWebhookToken: webhookToken}, WebhookConfig: config.WebhookConfig{
				WebhookWorkerCount:    1,
				WebhookQueueSize:      1,
				WebhookEnqueueTimeout: time.Second,
				WebhookHandlerTimeout: time.Second,
				WebhookDedupTTL:       time.Minute,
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

	return wh, called
}

func serveIrisWebhookForTest(
	t *testing.T,
	wh *webhook.Handler,
	webhookToken string,
	messageID string,
	body string,
) *httptest.ResponseRecorder {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "https://chatbotgo.example"+webhook.PathWebhook, strings.NewReader(body))
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(webhook.HeaderIrisMessageID, messageID)
	signIrisWebhookTestRequest(t, req, webhookToken, body)

	rec := httptest.NewRecorder()
	wh.ServeHTTP(rec, req)

	return rec
}

func signIrisWebhookTestRequest(tb testing.TB, req *http.Request, secret, body string) {
	tb.Helper()

	if err := webhooksign.SignRequest(req, secret, []byte(body)); err != nil {
		tb.Fatalf("SignRequest() error = %v", err)
	}
}

func assertNoWebhookCallback(t *testing.T, called <-chan *webhook.Message) {
	t.Helper()

	select {
	case msg := <-called:
		t.Fatalf("malformed request unexpectedly handled msg = %#v", msg)
	default:
	}
}

func assertWebhookCallbackRoom(t *testing.T, called <-chan *webhook.Message, roomID string) {
	t.Helper()

	select {
	case msg := <-called:
		if msg == nil || msg.Room != roomID {
			t.Fatalf("handled msg = %#v", msg)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for webhook handler callback")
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
