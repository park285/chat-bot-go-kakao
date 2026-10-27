package openaicompat

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestCompleteHTTPCallStopsWhenContextCanceled(t *testing.T) {
	t.Parallel()

	started := make(chan struct{})
	release := make(chan struct{})
	server := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, r *http.Request) {
		close(started)

		select {
		case <-r.Context().Done():
		case <-release:
		}
	}))

	defer server.Close()
	defer close(release)

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Minute})
	ctx, cancel := context.WithCancel(t.Context())
	done := make(chan error, 1)

	go func() {
		_, err := client.Complete(ctx, &ai.CompletionRequest{
			Messages:       []ai.Message{{Role: testRoleUser, Content: "cancel me"}},
			DisableRetries: true,
		})
		done <- err
	}()

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("HTTP request did not start")
	}

	cancel()

	select {
	case err := <-done:
		if !errors.Is(err, context.Canceled) {
			t.Fatalf("Complete() error = %v, want context.Canceled", err)
		}
	case <-time.After(time.Second):
		t.Fatal("Complete() did not return after context cancellation")
	}
}
