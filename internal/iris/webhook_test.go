package iris

import (
	"bytes"
	"context"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/stretchr/testify/require"
	"github.com/valkey-io/valkey-go"
)

type stubMessageHandler struct {
	calls int
	msg   *Message
}

func (s *stubMessageHandler) HandleMessage(_ context.Context, msg *Message) {
	s.calls++

	s.msg = msg
}

type stubWebhookMetrics struct {
	requests        int
	unauthorized    int
	badRequest      int
	duplicates      int
	enqueueFailures int
	accepted        int
}

func (s *stubWebhookMetrics) ObserveWebhookRequest()        { s.requests++ }
func (s *stubWebhookMetrics) ObserveWebhookUnauthorized()   { s.unauthorized++ }
func (s *stubWebhookMetrics) ObserveWebhookBadRequest()     { s.badRequest++ }
func (s *stubWebhookMetrics) ObserveWebhookDuplicate()      { s.duplicates++ }
func (s *stubWebhookMetrics) ObserveWebhookEnqueueFailure() { s.enqueueFailures++ }
func (s *stubWebhookMetrics) ObserveWebhookAccepted()       { s.accepted++ }

type blockingMessageHandler struct {
	startOnce sync.Once
	started   chan struct{}
	release   chan struct{}
}

func (h *blockingMessageHandler) HandleMessage(_ context.Context, _ *Message) {
	h.startOnce.Do(func() {
		if h.started != nil {
			close(h.started)
		}
	})

	if h.release != nil {
		<-h.release
	}
}

func closeWebhook(t *testing.T, webhook *WebhookHandler) {
	t.Helper()

	if err := webhook.Close(); err != nil {
		t.Fatalf("webhook.Close() error = %v", err)
	}
}

func TestWebhookRejectsBadToken(t *testing.T) {
	t.Parallel()

	handler := &stubMessageHandler{}
	metrics := &stubWebhookMetrics{}
	webhook := NewWebhookHandler(t.Context(), "secret", handler, nil, nil, metrics, WebhookHandlerOptions{})

	t.Cleanup(func() { closeWebhook(t, webhook) })

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, PathWebhook, bytes.NewBufferString(`{"text":"!질문 hi","room":"room-1"}`))
	req.Header.Set(HeaderIrisToken, "wrong")
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()

	webhook.ServeHTTP(rec, req)
	require.Equal(t, http.StatusUnauthorized, rec.Code)
	require.Zero(t, handler.calls)
	require.Equal(t, 1, metrics.requests)
	require.Equal(t, 1, metrics.unauthorized)
}

func TestWebhookCallsHandlerAndNormalizesThreadMetadata(t *testing.T) {
	t.Parallel()

	handler := &stubMessageHandler{}
	metrics := &stubWebhookMetrics{}
	webhook := NewWebhookHandler(t.Context(), "secret", handler, nil, nil, metrics, WebhookHandlerOptions{})

	t.Cleanup(func() { closeWebhook(t, webhook) })

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, PathWebhook, bytes.NewBufferString(`{"text":"!질문 hi","room":"room-1","sender":"user","userId":"u1","threadId":"thread-1","threadScope":2}`))
	req.Header.Set(HeaderIrisToken, "secret")
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()

	webhook.ServeHTTP(rec, req)
	require.Equal(t, http.StatusOK, rec.Code)
	require.Eventually(t, func() bool { return handler.calls == 1 }, time.Second, 10*time.Millisecond)
	require.NotNil(t, handler.msg)
	require.Equal(t, "!질문 hi", handler.msg.Msg)
	require.NotNil(t, handler.msg.JSON)
	require.NotNil(t, handler.msg.JSON.ThreadID)
	require.Equal(t, "thread-1", *handler.msg.JSON.ThreadID)
	require.NotNil(t, handler.msg.JSON.ThreadScope)
	require.Equal(t, 2, *handler.msg.JSON.ThreadScope)
	require.Equal(t, 1, metrics.accepted)
}

func TestWebhookPreservesWebhookMetadata(t *testing.T) {
	t.Parallel()

	handler := &stubMessageHandler{}
	webhook := NewWebhookHandler(t.Context(), "secret", handler, nil, nil, nil, WebhookHandlerOptions{})

	t.Cleanup(func() { closeWebhook(t, webhook) })

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, PathWebhook, bytes.NewBufferString(`{"text":"!질문 hi","room":"room-1","sender":"user","userId":"u1","route":"chatbotgo","messageId":"kakao-log-1509-chatbotgo","chatLogId":"3796822474849894401","roomType":"OD","roomLinkId":"435751742","sourceLogId":1509}`))
	req.Header.Set(HeaderIrisToken, "secret")
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()

	webhook.ServeHTTP(rec, req)
	require.Equal(t, http.StatusOK, rec.Code)
	require.Eventually(t, func() bool { return handler.calls == 1 }, time.Second, 10*time.Millisecond)
	require.NotNil(t, handler.msg)
	require.NotNil(t, handler.msg.JSON)
	require.Equal(t, "chatbotgo", handler.msg.JSON.Route)
	require.Equal(t, "kakao-log-1509-chatbotgo", handler.msg.JSON.MessageID)
	require.Equal(t, "3796822474849894401", handler.msg.JSON.ChatLogID)
	require.Equal(t, "OD", handler.msg.JSON.RoomType)
	require.Equal(t, "435751742", handler.msg.JSON.RoomLinkID)
	require.NotNil(t, handler.msg.JSON.SourceLogID)
	require.EqualValues(t, 1509, *handler.msg.JSON.SourceLogID)
}

func TestWebhookDedupsByMessageID(t *testing.T) {
	t.Parallel()

	mr, err := miniredis.Run()
	require.NoError(t, err)

	defer mr.Close()

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{mr.Addr()},
		DisableCache: true,
	})
	require.NoError(t, err)

	defer client.Close()

	handler := &stubMessageHandler{}
	metrics := &stubWebhookMetrics{}
	webhook := NewWebhookHandler(t.Context(), "secret", handler, client, nil, metrics, WebhookHandlerOptions{
		DedupTimeout: 100 * time.Millisecond,
		DedupTTL:     time.Minute,
	})

	t.Cleanup(func() { closeWebhook(t, webhook) })

	body := `{"text":"!질문 hi","room":"room-1","sender":"user","userId":"u1"}`
	req1 := httptest.NewRequestWithContext(t.Context(), http.MethodPost, PathWebhook, bytes.NewBufferString(body))
	req1.Header.Set(HeaderIrisToken, "secret")
	req1.Header.Set(HeaderIrisMessageID, "mid-1")
	req1.Header.Set("Content-Type", "application/json")

	rec1 := httptest.NewRecorder()
	webhook.ServeHTTP(rec1, req1)

	req2 := httptest.NewRequestWithContext(t.Context(), http.MethodPost, PathWebhook, bytes.NewBufferString(body))
	req2.Header.Set(HeaderIrisToken, "secret")
	req2.Header.Set(HeaderIrisMessageID, "mid-1")
	req2.Header.Set("Content-Type", "application/json")

	rec2 := httptest.NewRecorder()
	webhook.ServeHTTP(rec2, req2)

	require.Equal(t, http.StatusOK, rec1.Code)
	require.Equal(t, http.StatusOK, rec2.Code)
	require.Eventually(t, func() bool { return handler.calls == 1 }, time.Second, 10*time.Millisecond)
	require.Equal(t, 2, metrics.requests)
	require.Equal(t, 1, metrics.accepted)
	require.Equal(t, 1, metrics.duplicates)
}

func TestWebhookRejectsOversizedBody(t *testing.T) {
	t.Parallel()

	handler := &stubMessageHandler{}
	metrics := &stubWebhookMetrics{}
	webhook := NewWebhookHandler(t.Context(), "secret", handler, nil, nil, metrics, WebhookHandlerOptions{
		MaxBodyBytes: 32,
	})

	t.Cleanup(func() { closeWebhook(t, webhook) })

	body := `{"text":"` + strings.Repeat("a", 80) + `","room":"room-1"}`
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, PathWebhook, bytes.NewBufferString(body))
	req.Header.Set(HeaderIrisToken, "secret")
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()

	webhook.ServeHTTP(rec, req)
	require.Equal(t, http.StatusRequestEntityTooLarge, rec.Code)
	require.Zero(t, handler.calls)
	require.Equal(t, 1, metrics.badRequest)
}

func TestWebhookRejectsBadRequestVariants(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name        string
		body        string
		contentType string
		wantStatus  int
	}{
		{name: "invalid payload", body: `{"text":"","room":""}`, contentType: "application/json", wantStatus: http.StatusBadRequest},
		{name: "malformed content type", body: `{"text":"!질문 hi","room":"room-1"}`, contentType: `application/json; charset="utf-8`, wantStatus: http.StatusUnsupportedMediaType},
	}
	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			handler := &stubMessageHandler{}
			metrics := &stubWebhookMetrics{}
			webhook := NewWebhookHandler(t.Context(), "secret", handler, nil, nil, metrics, WebhookHandlerOptions{})

			t.Cleanup(func() { closeWebhook(t, webhook) })

			req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, PathWebhook, bytes.NewBufferString(tc.body))
			req.Header.Set(HeaderIrisToken, "secret")
			req.Header.Set("Content-Type", tc.contentType)

			rec := httptest.NewRecorder()
			webhook.ServeHTTP(rec, req)

			require.Equal(t, tc.wantStatus, rec.Code)
			require.Zero(t, handler.calls)
			require.Equal(t, 1, metrics.badRequest)
		})
	}
}

func TestWithDefaultWebhookHandlerOptions(t *testing.T) {
	t.Parallel()

	got := withDefaultWebhookHandlerOptions(WebhookHandlerOptions{})

	require.Equal(t, 16, got.WorkerCount)
	require.Equal(t, 1000, got.QueueSize)
	require.Equal(t, 50*time.Millisecond, got.EnqueueTimeout)
	require.Equal(t, 30*time.Second, got.HandlerTimeout)
	require.Equal(t, 60*time.Second, got.DedupTTL)
	require.Equal(t, 200*time.Millisecond, got.DedupTimeout)
	require.EqualValues(t, 64<<10, got.MaxBodyBytes)
}

func TestWithDefaultWebhookHandlerOptionsPreservesExplicitValues(t *testing.T) {
	t.Parallel()

	want := WebhookHandlerOptions{
		WorkerCount:    3,
		QueueSize:      9,
		EnqueueTimeout: 25 * time.Millisecond,
		HandlerTimeout: 5 * time.Second,
		RequireHTTP2:   true,
		DedupTTL:       2 * time.Minute,
		DedupTimeout:   150 * time.Millisecond,
		MaxBodyBytes:   4096,
	}

	got := withDefaultWebhookHandlerOptions(want)

	require.Equal(t, want, got)
}

func TestBuildMessageTrimsBlankThreadID(t *testing.T) {
	t.Parallel()

	msg := buildMessage(&WebhookRequest{
		Text:     "!질문 hi",
		Room:     "room-1",
		Sender:   "user",
		UserID:   "u1",
		ThreadID: "   ",
	})

	require.NotNil(t, msg)
	require.NotNil(t, msg.Sender)
	require.Equal(t, "user", *msg.Sender)
	require.NotNil(t, msg.JSON)
	require.Nil(t, msg.JSON.ThreadID)
}

func TestBuildMessageCopiesWebhookMetadata(t *testing.T) {
	t.Parallel()

	msg := buildMessage(&WebhookRequest{
		Text:        "!질문 hi",
		Room:        "room-1",
		Sender:      "user",
		UserID:      "u1",
		Route:       "chatbotgo",
		MessageID:   "kakao-log-1509-chatbotgo",
		ChatLogID:   "3796822474849894401",
		RoomType:    "OD",
		RoomLinkID:  "435751742",
		SourceLogID: 1509,
	})

	require.NotNil(t, msg)
	require.NotNil(t, msg.JSON)
	require.Equal(t, "chatbotgo", msg.JSON.Route)
	require.Equal(t, "kakao-log-1509-chatbotgo", msg.JSON.MessageID)
	require.Equal(t, "3796822474849894401", msg.JSON.ChatLogID)
	require.Equal(t, "OD", msg.JSON.RoomType)
	require.Equal(t, "435751742", msg.JSON.RoomLinkID)
	require.NotNil(t, msg.JSON.SourceLogID)
	require.EqualValues(t, 1509, *msg.JSON.SourceLogID)
}

func TestWebhookWaitsForEnqueueTimeout(t *testing.T) {
	t.Parallel()

	handler := &blockingMessageHandler{
		started: make(chan struct{}),
		release: make(chan struct{}),
	}
	metrics := &stubWebhookMetrics{}
	webhook := NewWebhookHandler(t.Context(), "secret", handler, nil, nil, metrics, WebhookHandlerOptions{
		WorkerCount:    1,
		QueueSize:      1,
		EnqueueTimeout: 40 * time.Millisecond,
	})

	t.Cleanup(func() {
		close(handler.release)

		closeWebhook(t, webhook)
	})

	makeReq := func() *http.Request {
		req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, PathWebhook, bytes.NewBufferString(`{"text":"!질문 hi","room":"room-1","userId":"u1"}`))
		req.Header.Set(HeaderIrisToken, "secret")
		req.Header.Set("Content-Type", "application/json")

		return req
	}

	rec1 := httptest.NewRecorder()
	webhook.ServeHTTP(rec1, makeReq())
	require.Equal(t, http.StatusOK, rec1.Code)
	<-handler.started

	rec2 := httptest.NewRecorder()
	webhook.ServeHTTP(rec2, makeReq())
	require.Equal(t, http.StatusOK, rec2.Code)

	rec3 := httptest.NewRecorder()
	start := time.Now()

	webhook.ServeHTTP(rec3, makeReq())

	elapsed := time.Since(start)

	require.Equal(t, http.StatusServiceUnavailable, rec3.Code)
	require.GreaterOrEqual(t, elapsed, 35*time.Millisecond)
	require.Equal(t, 1, metrics.enqueueFailures)
}
