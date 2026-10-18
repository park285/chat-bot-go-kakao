package app

import (
	"context"
	"net/http"
	"net/http/httptest"
	"slices"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

type valkeySampleCall struct {
	commands []string
	deadline time.Time
}

type valkeySamplerTestClient struct {
	valkey.Client

	calls   chan valkeySampleCall
	release chan struct{}
	closed  atomic.Bool
}

func (c *valkeySamplerTestClient) Do(ctx context.Context, command valkey.Completed) valkey.ValkeyResult {
	deadline, _ := ctx.Deadline()
	c.calls <- valkeySampleCall{commands: slices.Clone(command.Commands()), deadline: deadline}

	if c.release != nil {
		<-c.release
	} else {
		<-ctx.Done()
	}

	return c.Client.Do(ctx, command)
}

func (c *valkeySamplerTestClient) Close() {
	c.closed.Store(true)
	c.Client.Close()
}

func TestValkeySamplerImmediateBoundedQueryAndScrapeIsolation(t *testing.T) {
	t.Parallel()

	env := newTestValkeyClient(t)
	t.Cleanup(env.cleanup)

	client := &valkeySamplerTestClient{Client: env.client, calls: make(chan valkeySampleCall, 1)}
	app := &App{valkeyClient: client, metrics: observability.NewMetrics()}
	app.startValkeySampler(t.Context())
	t.Cleanup(func() {
		ctx, cancel := context.WithTimeout(context.WithoutCancel(t.Context()), time.Second)
		defer cancel()

		if err := app.stopValkeySampler(ctx); err != nil {
			t.Error(err)
		}
	})

	select {
	case call := <-client.calls:
		if !slices.Equal(call.commands, []string{"INFO", "memory", "stats", "errorstats"}) {
			t.Fatalf("sample command = %v", call.commands)
		}

		if remaining := time.Until(call.deadline); remaining <= 0 || remaining > 2*time.Second {
			t.Fatalf("sample timeout = %v, want positive and at most 2s", remaining)
		}
	case <-time.After(time.Second):
		t.Fatal("sampler did not query immediately")
	}

	for range 2 {
		recorder := httptest.NewRecorder()
		app.metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

		if !strings.Contains(recorder.Body.String(), "chat_bot_valkey_observation_success 0\n") {
			t.Fatal("scrape did not expose pending observation as unavailable")
		}
	}

	select {
	case call := <-client.calls:
		t.Fatalf("scrape unexpectedly issued query %v", call.commands)
	default:
	}

	if err := app.stopValkeySampler(t.Context()); err != nil {
		t.Fatal(err)
	}

	if client.closed.Load() {
		t.Fatal("sampler closed the shared client")
	}

	canceled, cancel := context.WithCancel(t.Context())
	cancel()

	if err := app.stopValkeySampler(canceled); err != nil {
		t.Fatalf("joined sampler rejected canceled close context: %v", err)
	}
}

func TestCloseRetainsValkeyUntilSamplerJoins(t *testing.T) {
	t.Parallel()

	env := newTestValkeyClient(t)
	t.Cleanup(env.cleanup)

	client := &valkeySamplerTestClient{
		Client:  env.client,
		calls:   make(chan valkeySampleCall, 1),
		release: make(chan struct{}),
	}
	app := &App{valkeyClient: client, metrics: observability.NewMetrics()}
	app.startValkeySampler(t.Context())
	t.Cleanup(func() {
		select {
		case <-client.release:
		default:
			close(client.release)
		}

		ctx, cancel := context.WithTimeout(context.WithoutCancel(t.Context()), time.Second)

		defer cancel()

		if err := app.stopValkeySampler(ctx); err != nil {
			t.Error(err)
		}
	})

	select {
	case <-client.calls:
	case <-time.After(time.Second):
		t.Fatal("sampler did not start")
	}

	ctx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)
	defer cancel()

	if err := app.Close(ctx); err == nil {
		t.Fatal("Close accepted an unjoined sampler")
	}

	if client.closed.Load() {
		t.Fatal("shared Valkey client closed while sampler was still using it")
	}

	close(client.release)

	if err := app.Close(t.Context()); err != nil {
		t.Fatalf("Close after sampler release: %v", err)
	}

	if !client.closed.Load() {
		t.Fatal("shared Valkey client remained open after sampler joined")
	}

	recorder := httptest.NewRecorder()
	app.metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	if !strings.Contains(recorder.Body.String(), "chat_bot_valkey_observation_success 0\n") {
		t.Fatal("closed sampler retained a successful observation")
	}
}
