package iris

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	"golang.org/x/net/http2"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func newReplyCaptureServer(t *testing.T, received *ReplyRequest) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != PathReply {
			http.NotFound(w, r)
			return
		}

		if err := decodeReplyRequest(r, received); err != nil {
			t.Fatalf("decodeReplyRequest() error = %v", err)
		}

		w.WriteHeader(http.StatusNoContent)
	}))
}

func TestSendMessageIncludesReplyMetadata(t *testing.T) {
	t.Parallel()

	var (
		receivedPath  string
		receivedToken string
		received      ReplyRequest
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case PathReply:
			receivedPath = r.URL.Path

			receivedToken = r.Header.Get(HeaderBotToken)
			if err := decodeReplyRequest(r, &received); err != nil {
				t.Fatalf("decodeReplyRequest() error = %v", err)
			}

			w.WriteHeader(http.StatusNoContent)
		default:
			http.NotFound(w, r)
		}
	}))
	defer server.Close()

	client := NewClient(server.URL, " bot-token ", nil, ClientOptions{Transport: "http1"})

	threadID := "12345"
	if err := client.SendMessage(t.Context(), "room-1", "hello", WithThreadID(threadID), WithThreadScope(2)); err != nil {
		t.Fatalf("SendMessage() error = %v", err)
	}

	assertRequestTarget(t, receivedPath, PathReply, receivedToken, "bot-token")
	assertReplyPayload(t, received, "room-1", "hello", "text")
	assertThreadMetadata(t, received, threadID, 2)
}

func TestPingUsesReadyEndpoint(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != PathReady {
			http.NotFound(w, r)
			return
		}

		w.WriteHeader(http.StatusOK)
	}))
	defer server.Close()

	client := NewClient(server.URL, "bot-token", nil, ClientOptions{Transport: "http1"})
	if !client.Ping(t.Context()) {
		t.Fatal("Ping() = false, want true")
	}
}

func TestSendMessageNormalizesThreadOptions(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name            string
		options         []SendOption
		wantThreadID    *string
		wantThreadScope *int
	}{
		{name: "omits non numeric thread id", options: []SendOption{WithThreadID("thread-1")}},
		{name: "keeps numeric thread id", options: []SendOption{WithThreadID(" 12345 ")}, wantThreadID: new("12345")},
		{name: "omits invalid thread scope", options: []SendOption{WithThreadID("12345"), WithThreadScope(0)}, wantThreadID: new("12345")},
	}
	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			var received ReplyRequest

			server := newReplyCaptureServer(t, &received)
			defer server.Close()

			client := NewClient(server.URL, "bot-token", nil, ClientOptions{Transport: "http1"})
			if err := client.SendMessage(t.Context(), "room-1", "hello", tc.options...); err != nil {
				t.Fatalf("SendMessage() error = %v", err)
			}

			if !equalMaybeString(received.ThreadID, tc.wantThreadID) {
				t.Fatalf("received.ThreadID = %#v, want %#v", received.ThreadID, tc.wantThreadID)
			}

			if !equalMaybeInt(received.ThreadScope, tc.wantThreadScope) {
				t.Fatalf("received.ThreadScope = %#v, want %#v", received.ThreadScope, tc.wantThreadScope)
			}
		})
	}
}

func TestPingReturnsFalseOnServerFailure(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusServiceUnavailable)
	}))
	defer server.Close()

	client := NewClient(server.URL, "", nil, ClientOptions{Transport: "http1"})
	if client.Ping(t.Context()) {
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
	if !client.Ping(t.Context()) {
		t.Fatal("Ping() = false, want true after retries")
	}

	if got := atomic.LoadInt32(&hits); got != 3 {
		t.Fatalf("server hits = %d, want 3", got)
	}
}

func TestRetryPingRetriesTransientErrorThreeTimes(t *testing.T) {
	t.Parallel()

	var attempts int32

	ok := retryPing(t.Context(), nil, "http://iris.example", func(context.Context) (bool, error) {
		current := atomic.AddInt32(&attempts, 1)
		if current < 3 {
			return false, errors.New("temporary")
		}

		return true, nil
	})

	if !ok {
		t.Fatal("retryPing() = false, want true")
	}

	if got := atomic.LoadInt32(&attempts); got != 3 {
		t.Fatalf("attempts = %d, want 3", got)
	}
}

func TestRetryPingStopsOnPermanentError(t *testing.T) {
	t.Parallel()

	var attempts int32

	ok := retryPing(t.Context(), nil, "http://iris.example", func(context.Context) (bool, error) {
		atomic.AddInt32(&attempts, 1)
		return false, permanent(errors.New("permanent"))
	})

	if ok {
		t.Fatal("retryPing() = true, want false")
	}

	if got := atomic.LoadInt32(&attempts); got != 1 {
		t.Fatalf("attempts = %d, want 1", got)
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
	if !client.Ping(t.Context()) {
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
	if client.Ping(t.Context()) {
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
		t.Fatal("ready/health probes should fallback on 404")
	}

	if policy[2].shouldFallback(http.StatusNotFound) {
		t.Fatal("reply probe should not fallback on 404")
	}
}

func TestNewRequestSetsTokenAndURL(t *testing.T) {
	t.Parallel()

	client := NewClient("http://example.com/", " token ", nil, ClientOptions{Transport: "http1"})

	req, err := client.newRequest(t.Context(), http.MethodGet, PathReady, nil)
	if err != nil {
		t.Fatalf("newRequest() error = %v", err)
	}

	if got := req.Header.Get(HeaderBotToken); got != "token" {
		t.Fatalf("bot token header = %q, want %q", got, "token")
	}

	if got := req.URL.String(); got != "http://example.com"+PathReady {
		t.Fatalf("request URL = %q, want %q", got, "http://example.com"+PathReady)
	}
}

func TestApplySendOptions(t *testing.T) {
	t.Parallel()

	opts := applySendOptions([]SendOption{WithThreadID("thread-2")})
	if opts.ThreadID == nil || *opts.ThreadID != "thread-2" {
		t.Fatalf("applySendOptions() threadID = %#v, want %q", opts.ThreadID, "thread-2")
	}
}

func TestDedupKey(t *testing.T) {
	t.Parallel()

	if got := DedupKey(" msg-1 "); got != "iris:msg:{msg-1}" {
		t.Fatalf("DedupKey() = %q, want %q", got, "iris:msg:{msg-1}")
	}

	if got := DedupKey("   "); got != "" {
		t.Fatalf("DedupKey(blank) = %q, want empty string", got)
	}
}

func TestResolveToken(t *testing.T) {
	t.Parallel()

	if got := ResolveToken(" token "); got != "token" {
		t.Fatalf("ResolveToken() = %q, want %q", got, "token")
	}
}

func TestNormalizeReplyThreadID(t *testing.T) {
	t.Parallel()

	assertNormalizationCases(t, []normalizationCase[string]{
		{name: "nil", in: nil, want: nil},
		{name: "non numeric", in: new(" thread-1 "), want: nil},
		{name: "numeric", in: new(" 123 "), want: new("123")},
	}, normalizeReplyThreadID, equalMaybeString, "normalizeReplyThreadID")
}

func TestNormalizeReplyThreadScope(t *testing.T) {
	t.Parallel()

	assertNormalizationCases(t, []normalizationCase[int]{
		{name: "nil", in: nil, want: nil},
		{name: "invalid", in: new(0), want: nil},
		{name: "valid", in: new(2), want: new(2)},
	}, normalizeReplyThreadScope, equalMaybeInt, "normalizeReplyThreadScope")
}

func decodeReplyRequest(r *http.Request, received *ReplyRequest) error {
	if err := jsonx.NewDecoder(r.Body).Decode(received); err != nil {
		return fmt.Errorf("decode reply request: %w", err)
	}

	return nil
}

func assertRequestTarget(t *testing.T, gotPath, wantPath, gotToken, wantToken string) {
	t.Helper()

	if gotPath != wantPath {
		t.Fatalf("received path = %q, want %q", gotPath, wantPath)
	}

	if gotToken != wantToken {
		t.Fatalf("received token = %q, want %q", gotToken, wantToken)
	}
}

func assertReplyPayload(t *testing.T, received ReplyRequest, room, data, messageType string) {
	t.Helper()

	if received.Room != room || received.Data != data || received.Type != messageType {
		t.Fatalf("received reply = %#v, want room/data/type populated", received)
	}
}

func assertThreadMetadata(t *testing.T, received ReplyRequest, wantID string, wantScope int) {
	t.Helper()

	if received.ThreadID == nil || *received.ThreadID != wantID {
		t.Fatalf("received threadID = %#v, want %q", received.ThreadID, wantID)
	}

	if received.ThreadScope == nil || *received.ThreadScope != wantScope {
		t.Fatalf("received threadScope = %#v, want %d", received.ThreadScope, wantScope)
	}
}

type normalizationCase[T any] struct {
	name string
	in   *T
	want *T
}

func assertNormalizationCases[T any](t *testing.T, cases []normalizationCase[T], normalize func(*T) *T, equal func(*T, *T) bool, label string) {
	t.Helper()

	for _, tc := range cases {
		if got := normalize(tc.in); !equal(got, tc.want) {
			t.Fatalf("%s %s = %#v, want %#v", tc.name, label, got, tc.want)
		}
	}
}

func equalMaybeString(got, want *string) bool {
	if got == nil || want == nil {
		return got == want
	}

	return *got == *want
}

func equalMaybeInt(got, want *int) bool {
	if got == nil || want == nil {
		return got == want
	}

	return *got == *want
}
