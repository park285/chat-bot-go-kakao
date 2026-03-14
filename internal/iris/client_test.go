package iris

import (
	"context"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"golang.org/x/net/http2"
)

func TestSendMessageAndPing(t *testing.T) {
	t.Parallel()

	var receivedPath string
	var receivedToken string
	var received ReplyRequest

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case PathReply:
			receivedPath = r.URL.Path
			receivedToken = r.Header.Get(HeaderBotToken)
			if err := jsonx.NewDecoder(r.Body).Decode(&received); err != nil {
				t.Fatalf("Decode() error = %v", err)
			}
			w.WriteHeader(http.StatusNoContent)
		case PathReady:
			w.WriteHeader(http.StatusOK)
		default:
			http.NotFound(w, r)
		}
	}))
	defer server.Close()

	client := NewClient(server.URL, " bot-token ", nil, ClientOptions{Transport: "http1"})
	threadID := "12345"
	if err := client.SendMessage(context.Background(), "room-1", "hello", WithThreadID(threadID)); err != nil {
		t.Fatalf("SendMessage() error = %v", err)
	}
	if receivedPath != PathReply {
		t.Fatalf("received path = %q, want %q", receivedPath, PathReply)
	}
	if receivedToken != "bot-token" {
		t.Fatalf("received token = %q, want %q", receivedToken, "bot-token")
	}
	if received.Room != "room-1" || received.Data != "hello" || received.Type != "text" {
		t.Fatalf("received reply = %#v, want room/data/type populated", received)
	}
	if received.ThreadID == nil || *received.ThreadID != threadID {
		t.Fatalf("received threadID = %#v, want %q", received.ThreadID, threadID)
	}
	if !client.Ping(context.Background()) {
		t.Fatal("Ping() = false, want true")
	}
}

func TestSendMessageOmitsNonNumericThreadID(t *testing.T) {
	t.Parallel()

	var received ReplyRequest
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != PathReply {
			http.NotFound(w, r)
			return
		}
		if err := jsonx.NewDecoder(r.Body).Decode(&received); err != nil {
			t.Fatalf("Decode() error = %v", err)
		}
		w.WriteHeader(http.StatusNoContent)
	}))
	defer server.Close()

	client := NewClient(server.URL, "bot-token", nil, ClientOptions{Transport: "http1"})
	threadID := "thread-1"
	if err := client.SendMessage(context.Background(), "room-1", "hello", WithThreadID(threadID)); err != nil {
		t.Fatalf("SendMessage() error = %v", err)
	}
	if received.ThreadID != nil {
		t.Fatalf("received threadID = %#v, want nil for non-numeric thread id", received.ThreadID)
	}
}

func TestSendMessageKeepsNumericThreadID(t *testing.T) {
	t.Parallel()

	var received ReplyRequest
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != PathReply {
			http.NotFound(w, r)
			return
		}
		if err := jsonx.NewDecoder(r.Body).Decode(&received); err != nil {
			t.Fatalf("Decode() error = %v", err)
		}
		w.WriteHeader(http.StatusNoContent)
	}))
	defer server.Close()

	client := NewClient(server.URL, "bot-token", nil, ClientOptions{Transport: "http1"})
	threadID := " 12345 "
	if err := client.SendMessage(context.Background(), "room-1", "hello", WithThreadID(threadID)); err != nil {
		t.Fatalf("SendMessage() error = %v", err)
	}
	if received.ThreadID == nil || *received.ThreadID != "12345" {
		t.Fatalf("received threadID = %#v, want %q", received.ThreadID, "12345")
	}
}

func TestPingReturnsFalseOnServerFailure(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusServiceUnavailable)
	}))
	defer server.Close()

	client := NewClient(server.URL, "", nil, ClientOptions{Transport: "http1"})
	if client.Ping(context.Background()) {
		t.Fatal("Ping() = true, want false")
	}
}

func TestPingRetriesTransientFailures(t *testing.T) {
	t.Parallel()

	var hits int32
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		current := atomic.AddInt32(&hits, 1)
		if current < 3 {
			http.Error(w, "try again", http.StatusBadGateway)
			return
		}
		w.WriteHeader(http.StatusOK)
	}))
	defer server.Close()

	client := NewClient(server.URL, "", nil, ClientOptions{Transport: "http1"})
	if !client.Ping(context.Background()) {
		t.Fatal("Ping() = false, want true after retries")
	}
	if got := atomic.LoadInt32(&hits); got != 3 {
		t.Fatalf("server hits = %d, want 3", got)
	}
}

func TestPingFallsBackToReplyWhenReadyAndHealthMissing(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case PathReady, PathHealth:
			http.NotFound(w, r)
		case PathReply:
			if r.Method != http.MethodOptions {
				t.Fatalf("reply probe method = %q, want %q", r.Method, http.MethodOptions)
			}
			w.WriteHeader(http.StatusMethodNotAllowed)
		default:
			http.NotFound(w, r)
		}
	}))
	defer server.Close()

	client := NewClient(server.URL, "", nil, ClientOptions{Transport: "http1"})
	if !client.Ping(context.Background()) {
		t.Fatal("Ping() = false, want true with /reply fallback")
	}
}

func TestPingReturnsFalseWhenReplyFallbackIsMissing(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		http.NotFound(w, r)
	}))
	defer server.Close()

	client := NewClient(server.URL, "", nil, ClientOptions{Transport: "http1"})
	if client.Ping(context.Background()) {
		t.Fatal("Ping() = true, want false when ready/health/reply are all missing")
	}
}

func TestNewTransport(t *testing.T) {
	t.Parallel()

	if transport := newTransport("http://localhost:3000", ClientOptions{Transport: "h2c"}, nil); transport == nil {
		t.Fatal("newTransport() = nil")
	} else {
		if _, ok := transport.(*http2.Transport); !ok {
			t.Fatalf("newTransport(http+h2c) type = %T, want *http2.Transport", transport)
		}
	}

	if transport := newTransport("https://localhost:3000", ClientOptions{Transport: "h2c"}, nil); transport == nil {
		t.Fatal("newTransport() = nil")
	} else {
		if _, ok := transport.(*http.Transport); !ok {
			t.Fatalf("newTransport(https+h2c) type = %T, want *http.Transport", transport)
		}
	}

	if transport := newTransport("://bad-url", ClientOptions{Transport: "h2c"}, nil); transport == nil {
		t.Fatal("newTransport(invalid) = nil")
	} else {
		if _, ok := transport.(*http.Transport); !ok {
			t.Fatalf("newTransport(invalid) type = %T, want *http.Transport", transport)
		}
	}
}

func TestWithDefaultClientOptions(t *testing.T) {
	t.Parallel()

	got := withDefaultClientOptions(ClientOptions{})
	if got.Timeout != 10*time.Second {
		t.Fatalf("Timeout = %v, want %v", got.Timeout, 10*time.Second)
	}
	if got.DialTimeout != 3*time.Second {
		t.Fatalf("DialTimeout = %v, want %v", got.DialTimeout, 3*time.Second)
	}
	if got.ResponseHeaderTimeout != 5*time.Second {
		t.Fatalf("ResponseHeaderTimeout = %v, want %v", got.ResponseHeaderTimeout, 5*time.Second)
	}
	if got.IdleConnTimeout != 90*time.Second {
		t.Fatalf("IdleConnTimeout = %v, want %v", got.IdleConnTimeout, 90*time.Second)
	}
	if got.MaxIdleConns != 10 {
		t.Fatalf("MaxIdleConns = %d, want %d", got.MaxIdleConns, 10)
	}
	if got.MaxIdleConnsPerHost != 10 {
		t.Fatalf("MaxIdleConnsPerHost = %d, want %d", got.MaxIdleConnsPerHost, 10)
	}
}

func TestWithDefaultClientOptionsPreservesExplicitValues(t *testing.T) {
	t.Parallel()

	want := ClientOptions{
		Transport:             "http1",
		Timeout:               11 * time.Second,
		DialTimeout:           4 * time.Second,
		ResponseHeaderTimeout: 6 * time.Second,
		IdleConnTimeout:       99 * time.Second,
		MaxIdleConns:          7,
		MaxIdleConnsPerHost:   3,
	}

	if got := withDefaultClientOptions(want); got != want {
		t.Fatalf("withDefaultClientOptions() = %#v, want %#v", got, want)
	}
}

func TestPingProbePolicy(t *testing.T) {
	t.Parallel()

	policy := pingProbePolicy()
	if len(policy) != 3 {
		t.Fatalf("len(policy) = %d, want 3", len(policy))
	}
	if policy[0].path != PathReady || policy[1].path != PathHealth || policy[2].path != PathReply {
		t.Fatalf("probe paths = %#v, want ready/health/reply order", policy)
	}
	if !policy[0].shouldFallback(http.StatusNotFound) || !policy[1].shouldFallback(http.StatusNotFound) {
		t.Fatalf("ready/health probes should fallback on 404")
	}
	if policy[2].shouldFallback(http.StatusNotFound) {
		t.Fatal("reply probe should not fallback on 404")
	}
}

func TestRequestHelpers(t *testing.T) {
	t.Parallel()

	client := NewClient("http://example.com/", " token ", nil, ClientOptions{Transport: "http1"})
	req, err := client.newRequest(context.Background(), http.MethodGet, PathReady, nil)
	if err != nil {
		t.Fatalf("newRequest() error = %v", err)
	}
	if got := req.Header.Get(HeaderBotToken); got != "token" {
		t.Fatalf("bot token header = %q, want %q", got, "token")
	}
	if got := req.URL.String(); got != "http://example.com"+PathReady {
		t.Fatalf("request URL = %q, want %q", got, "http://example.com"+PathReady)
	}

	opts := applySendOptions([]SendOption{WithThreadID("thread-2")})
	if opts.ThreadID == nil || *opts.ThreadID != "thread-2" {
		t.Fatalf("applySendOptions() threadID = %#v, want %q", opts.ThreadID, "thread-2")
	}
	if got := DedupKey(" msg-1 "); got != "iris:msg:{msg-1}" {
		t.Fatalf("DedupKey() = %q, want %q", got, "iris:msg:{msg-1}")
	}
	if got := ResolveToken(" token "); got != "token" {
		t.Fatalf("ResolveToken() = %q, want %q", got, "token")
	}
	if got := DedupKey("   "); got != "" {
		t.Fatalf("DedupKey(blank) = %q, want empty string", got)
	}
	if !strings.HasPrefix(req.URL.String(), "http://example.com") {
		t.Fatalf("request URL = %q, want example.com prefix", req.URL.String())
	}

	if got := normalizeReplyThreadID(nil); got != nil {
		t.Fatalf("normalizeReplyThreadID(nil) = %#v, want nil", got)
	}
	if got := normalizeReplyThreadID(ptr(" thread-1 ")); got != nil {
		t.Fatalf("normalizeReplyThreadID(non-numeric) = %#v, want nil", got)
	}
	if got := normalizeReplyThreadID(ptr(" 123 ")); got == nil || *got != "123" {
		t.Fatalf("normalizeReplyThreadID(numeric) = %#v, want %q", got, "123")
	}
}

func ptr[T any](v T) *T {
	return &v
}
