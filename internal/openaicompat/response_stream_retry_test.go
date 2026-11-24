package openaicompat

import (
	"context"
	"errors"
	"net"
	"net/http"
	"net/http/httptest"
	"net/url"
	"strings"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/openai/openai-go/v3"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const retryTestCompletedResponse = `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`

func TestCompleteRetriesTransientStatusBeforeStream(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name           string
		disableRetries bool
		wantCalls      int32
		wantErr        bool
	}{
		{name: "retry", wantCalls: 2},
		{name: "disabled", disableRetries: true, wantCalls: 1, wantErr: true},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			var calls atomic.Int32

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				if calls.Add(1) == 1 {
					w.Header().Set("Retry-After-Ms", "1")
					w.WriteHeader(http.StatusServiceUnavailable)

					return
				}

				testutil.WriteResponsesCompleted(t, w, retryTestCompletedResponse)
			}))
			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})

			got, err := client.Complete(t.Context(), &ai.CompletionRequest{
				Messages:       []ai.Message{{Role: testRoleUser, Content: "hi"}},
				DisableRetries: tt.disableRetries,
			})

			if calls.Load() != tt.wantCalls {
				t.Fatalf("HTTP calls = %d, want %d", calls.Load(), tt.wantCalls)
			}

			if tt.wantErr {
				if !ai.IsProviderStatus(err, http.StatusServiceUnavailable) {
					t.Fatalf("Complete() error = %v, want 503 provider status", err)
				}

				return
			}

			if err != nil || got.Text != "ok" {
				t.Fatalf("Complete() = %q, %v, want ok", got.Text, err)
			}
		})
	}
}

func TestCompleteDoesNotRetryAfterStreamStarted(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		calls.Add(1)
		writeTestSSE(t, w,
			"event: response.output_text.delta\n"+
				`data: {"type":"response.output_text.delta","delta":"partial"}`+"\n\n")
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})
	if !errors.Is(err, ai.ErrStreamIncomplete) {
		t.Fatalf("Complete() error = %v, want %v", err, ai.ErrStreamIncomplete)
	}

	if calls.Load() != 1 {
		t.Fatalf("HTTP calls = %d, want 1", calls.Load())
	}
}

func TestCompleteChatCompletionsHonorsDisableRetries(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		calls.Add(1)
		w.Header().Set("Retry-After-Ms", "1")
		w.WriteHeader(http.StatusServiceUnavailable)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "kimi-k2.6", "", &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerDeepSeekChatCompletions),
	})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages:       []ai.Message{{Role: testRoleUser, Content: "hi"}},
		DisableRetries: true,
	})
	if err == nil {
		t.Fatal("Complete() error = nil, want 503 failure")
	}

	if calls.Load() != 1 {
		t.Fatalf("HTTP calls = %d, want 1", calls.Load())
	}
}

func TestCompleteTimeoutCoversStreamBody(t *testing.T) {
	t.Parallel()

	release := make(chan struct{})

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"event: response.output_text.delta\n"+
				`data: {"type":"response.output_text.delta","delta":"partial"}`+"\n\n")
		<-release
	}))
	defer server.Close()
	defer close(release)

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: 100 * time.Millisecond})

	started := time.Now()

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})
	if err == nil {
		t.Fatal("Complete() error = nil, want client timeout")
	}

	if elapsed := time.Since(started); elapsed > 5*time.Second {
		t.Fatalf("Complete() returned after %s, want bounded by client timeout", elapsed)
	}
}

func TestCompleteDoesNotRetryAmbiguousHeaderTimeout(t *testing.T) {
	t.Parallel()

	arrived := make(chan struct{})
	release := make(chan struct{})

	var arrival sync.Once

	server := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, _ *http.Request) {
		arrival.Do(func() { close(arrived) })

		<-release
	}))
	defer server.Close()
	defer close(release)

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{
		Timeout:               5 * time.Second,
		ResponseHeaderTimeout: 50 * time.Millisecond,
	})

	transport, ok := client.streamHTTP.Transport.(*http.Transport)
	if !ok {
		t.Fatalf("client transport = %T, want *http.Transport", client.streamHTTP.Transport)
	}

	var dials atomic.Int32

	dial := transport.DialContext

	transport.DialContext = func(ctx context.Context, network, address string) (net.Conn, error) {
		dials.Add(1)

		return dial(ctx, network, address)
	}

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})
	if err == nil {
		t.Fatal("Complete() error = nil, want header timeout")
	}

	if got := dials.Load(); got != 1 {
		t.Fatalf("connection attempts = %d, want 1 for an ambiguous outcome", got)
	}

	select {
	case <-arrived:
	case <-time.After(5 * time.Second):
		t.Fatal("server never received the request")
	}
}

func TestCompleteChatCompletionsRetriesTransientStatusBeforeStream(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		if calls.Add(1) == 1 {
			w.Header().Set("Retry-After-Ms", "1")
			w.WriteHeader(http.StatusTooManyRequests)

			return
		}

		writeTestChatCompletionStream(t, w, `{"id":"chatcmpl-1","object":"chat.completion","created":1,"model":"kimi-k2.6","choices":[{"index":0,"finish_reason":"stop","message":{"role":"assistant","content":"ok"}}]}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "kimi-k2.6", "", &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerDeepSeekChatCompletions),
	})

	got, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})
	if err != nil || got.Text != "ok" || calls.Load() != 2 {
		t.Fatalf("Complete() = %q, %v after %d calls, want ok after 2", got.Text, err, calls.Load())
	}
}

func TestCompletionRetryDelayRetriesOnlyUnsentOrRejectedRequests(t *testing.T) {
	t.Parallel()

	rejected := func(status int, header http.Header) error {
		return &openai.Error{StatusCode: status, Response: &http.Response{StatusCode: status, Header: header}}
	}

	for _, tc := range []struct {
		name  string
		err   error
		retry bool
	}{
		{name: "dial failure", err: &net.OpError{Op: "dial", Err: errors.New("connection refused")}, retry: true},
		{name: "read after send", err: &net.OpError{Op: "read", Err: errors.New("connection reset")}},
		{name: "client timeout", err: &url.Error{Op: "Post", Err: context.DeadlineExceeded}},
		{name: "rate limited", err: rejected(http.StatusTooManyRequests, nil), retry: true},
		{name: "bad request", err: rejected(http.StatusBadRequest, nil)},
		{name: "retry after beyond limit", err: rejected(http.StatusServiceUnavailable, http.Header{"Retry-After": {"120"}})},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if _, retry := completionRetryDelay(tc.err, 0); retry != tc.retry {
				t.Fatalf("completionRetryDelay() retry = %t, want %t", retry, tc.retry)
			}
		})
	}
}

func TestCompleteDiscardsOversizedProviderErrorBody(t *testing.T) {
	t.Parallel()

	oversized := `{"error":{"code":"rate_limit_exceeded","message":"` + strings.Repeat("x", maxProviderErrorBodyBytes) + `"}}`

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusBadGateway)
		testutil.WriteResponse(t, w, oversized)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}, DisableRetries: true,
	})
	if !ai.IsProviderStatus(err, http.StatusBadGateway) || ai.ProviderErrorCode(err) != "" {
		t.Fatalf("Complete() error = %v, code %q; want 502 without decoding the oversized body", err, ai.ProviderErrorCode(err))
	}
}
