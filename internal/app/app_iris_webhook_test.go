package app

import (
	"crypto/hmac"
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

//nolint:gosec // 테스트용 webhook auth fixture다.
const testConfiguredWebhookToken = "cfg-webhook-token"

func TestBuildIrisWebhookHandler_UsesConfiguredWebhookTokenWithoutEnvFallback(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	webhookToken := testConfiguredWebhookToken
	called := make(chan *webhook.Message, 1)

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
		webhook.PathWebhook,
		strings.NewReader(`{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`),
	)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(webhook.HeaderIrisToken, webhookToken)
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-unit-1")
	signIrisWebhookTestRequest(req, webhookToken, `{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`)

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

	webhookToken := testConfiguredWebhookToken
	called := make(chan *webhook.Message, 1)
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
		webhook.PathWebhook,
		strings.NewReader(`{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`),
	)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(webhook.HeaderIrisToken, webhookToken)
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-unit-pool-1")
	signIrisWebhookTestRequest(req, webhookToken, `{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`)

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

	webhookToken := testConfiguredWebhookToken
	called := make(chan *webhook.Message, 1)

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.DiscardHandler),
		observability.NewMetrics(),
		nil,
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

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, webhook.PathWebhook, strings.NewReader(validIrisWebhookBody))
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(webhook.HeaderIrisToken, webhookToken)
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-unit-require-hmac-1")

	rec := httptest.NewRecorder()
	wh.ServeHTTP(rec, req)

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusUnauthorized)
	}

	assertNoWebhookCallback(t, called)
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

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, webhook.PathWebhook, strings.NewReader(body))
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(webhook.HeaderIrisToken, webhookToken)
	req.Header.Set(webhook.HeaderIrisMessageID, messageID)
	signIrisWebhookTestRequest(req, webhookToken, body)

	rec := httptest.NewRecorder()
	wh.ServeHTTP(rec, req)

	return rec
}

var irisWebhookTestNonce atomic.Int64

func signIrisWebhookTestRequest(req *http.Request, secret, body string) {
	timestamp := fmt.Sprintf("%d", time.Now().UnixMilli())
	nonce := fmt.Sprintf("chatbotgo-test-%d", irisWebhookTestNonce.Add(1))
	bodyDigest := sha256.Sum256([]byte(body))
	bodySHA256 := hex.EncodeToString(bodyDigest[:])
	messageID := strings.TrimSpace(req.Header.Get(webhook.HeaderIrisMessageID))
	canonical := strings.Join([]string{webhook.SignatureVersionV2, strings.ToUpper(req.Method), req.URL.RequestURI(), timestamp, nonce, messageID, bodySHA256}, "\n")
	mac := hmac.New(sha256.New, []byte(secret))

	_, _ = mac.Write([]byte(canonical))

	req.Header.Set(webhook.HeaderIrisSignatureVersion, webhook.SignatureVersionV2)
	req.Header.Set(webhook.HeaderIrisTimestamp, timestamp)
	req.Header.Set(webhook.HeaderIrisNonce, nonce)
	req.Header.Set(webhook.HeaderIrisBodySHA256, bodySHA256)
	req.Header.Set(webhook.HeaderIrisSignature, hex.EncodeToString(mac.Sum(nil)))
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
