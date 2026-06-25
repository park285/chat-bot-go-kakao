package app

import (
	"context"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type stubAppIrisClient struct {
	pings atomic.Int32
	ready bool
}

func (c *stubAppIrisClient) Ping(context.Context) bool {
	c.pings.Add(1)

	return c.ready
}

func (c *stubAppIrisClient) Close() error {
	return nil
}

func TestIrisDependencyReadyReusesProvidedClient(t *testing.T) {
	t.Parallel()

	var irisHits atomic.Int32

	irisReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		irisHits.Add(1)
		w.WriteHeader(http.StatusOK)
	}))

	defer irisReady.Close()

	stub := &stubAppIrisClient{ready: true}

	app := &App{
		cfg: &config.Config{
			IrisConfig: config.IrisConfig{
				IrisBaseURL:               irisReady.URL,
				IrisTransport:             "http1",
				IrisBotToken:              "ready-token",
				IrisClientTimeout:         time.Second,
				IrisDialTimeout:           time.Second,
				IrisResponseHeaderTimeout: time.Second,
				IrisIdleConnTimeout:       time.Second,
			},
		},
		logger:     slog.New(slog.DiscardHandler),
		irisClient: stub,
	}

	ctx, cancel := context.WithTimeout(t.Context(), 2*time.Second)
	defer cancel()

	if !app.irisDependencyReady(ctx) {
		t.Fatal("irisDependencyReady() = false, want true from reused client")
	}

	if got := stub.pings.Load(); got != 1 {
		t.Fatalf("reused client pings = %d, want 1", got)
	}

	if got := irisHits.Load(); got != 0 {
		t.Fatalf("fresh dependency client created (server hits = %d); want 0 (long-lived client reused)", got)
	}
}

func TestIrisDependencyReadyBuildsClientWhenNoFallback(t *testing.T) {
	t.Parallel()

	var irisHits atomic.Int32

	irisReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == iris.PathReady {
			irisHits.Add(1)
			w.WriteHeader(http.StatusOK)

			return
		}

		http.NotFound(w, r)
	}))

	defer irisReady.Close()

	app := &App{
		cfg: &config.Config{
			IrisConfig: config.IrisConfig{
				IrisBaseURL:               irisReady.URL,
				IrisTransport:             "http1",
				IrisBotToken:              "ready-token",
				IrisClientTimeout:         time.Second,
				IrisDialTimeout:           time.Second,
				IrisResponseHeaderTimeout: time.Second,
				IrisIdleConnTimeout:       time.Second,
			},
		},
		logger: slog.New(slog.DiscardHandler),
	}

	ctx, cancel := context.WithTimeout(t.Context(), 2*time.Second)
	defer cancel()

	if !app.irisDependencyReady(ctx) {
		t.Fatal("irisDependencyReady() = false, want true from freshly built client")
	}

	if got := irisHits.Load(); got != 1 {
		t.Fatalf("iris ready hits = %d, want 1", got)
	}
}

func TestEvaluateBotDependencyStatusWithIrisReady(t *testing.T) {
	t.Parallel()

	var irisHits atomic.Int32

	status := evaluateBotDependencyStatusWithIrisReady(t.Context(), false, nil, nil, func(context.Context) bool {
		irisHits.Add(1)

		return true
	}, nil)

	if !status.Deps.Iris {
		t.Fatal("Deps.Iris = false, want true")
	}

	if got := irisHits.Load(); got != 1 {
		t.Fatalf("iris ready checks = %d, want 1", got)
	}
}
