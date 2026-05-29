package memoryapp

import (
	"context"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func TestMemoryConsumerName(t *testing.T) {
	t.Parallel()

	if got := memoryConsumerName("memory-service", 0, 1); got != "memory-service" {
		t.Fatalf("memoryConsumerName(single) = %q, want %q", got, "memory-service")
	}

	if got := memoryConsumerName("memory-service", 1, 3); got != "memory-service-2" {
		t.Fatalf("memoryConsumerName(multi) = %q, want %q", got, "memory-service-2")
	}
}

func TestNewMemoryConsumersRespectsConfiguredCount(t *testing.T) {
	t.Parallel()

	consumers := newMemoryConsumers(&config.Config{
		LongTermMemoryEnabled: true, MemoryCaptureConfig: config.MemoryCaptureConfig{
			MemoryCaptureStreamKey:     "capture",
			MemoryCaptureDLQStreamKey:  "capture:dlq",
			MemoryCaptureConsumerGroup: "memory-service",
			MemoryCaptureConsumerCount: 3,
			MemoryCaptureMaxRetries:    5,
			MemoryCaptureClaimIdle:     time.Minute,
		},
	}, nil, nil, &memory.Service{}, nil)

	if len(consumers) != 3 {
		t.Fatalf("len(consumers) = %d, want %d", len(consumers), 3)
	}
}

func TestNewMemoryConsumersDisabledWhenLongTermMemoryOff(t *testing.T) {
	t.Parallel()

	consumers := newMemoryConsumers(&config.Config{LongTermMemoryEnabled: false}, nil, nil, nil, nil)
	if len(consumers) != 0 {
		t.Fatalf("len(consumers) = %d, want 0", len(consumers))
	}
}

func TestReadyIncludesDependencies(t *testing.T) {
	t.Parallel()

	app := &App{readyCache: runtimekit.NewReadyStatusCache(time.Second)}
	mux := http.NewServeMux()
	runtimekit.RegisterHealthRoutes(mux, runtimekit.HealthRoutesOptions{
		DependencyStatus: func(ctx context.Context) (admin.DependencyStatus, []string) {
			status := app.cachedDependencyStatus(ctx)
			return status.deps, status.problems
		},
		ReadyIncludeDependency: true,
	})

	rec := httptest.NewRecorder()
	mux.ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready", http.NoBody))

	if rec.Code != http.StatusServiceUnavailable {
		t.Fatalf("ready status = %d, want %d", rec.Code, http.StatusServiceUnavailable)
	}

	if !strings.Contains(rec.Body.String(), `"dependencies"`) {
		t.Fatalf("ready body should include dependencies: %s", rec.Body.String())
	}

	var payload struct {
		Status       string `json:"status"`
		Dependencies struct {
			Valkey   bool `json:"valkey"`
			Postgres bool `json:"postgres"`
		} `json:"dependencies"`
	}

	if err := json.Unmarshal(rec.Body.Bytes(), &payload); err != nil {
		t.Fatalf("unmarshal ready body: %v", err)
	}

	if payload.Status != "degraded" {
		t.Fatalf("status = %q, want degraded", payload.Status)
	}

	if payload.Dependencies.Valkey || payload.Dependencies.Postgres {
		t.Fatalf("dependencies = %+v, want all false", payload.Dependencies)
	}
}

func TestMemoryReadyDependenciesOmitUntrackedServices(t *testing.T) {
	t.Parallel()

	app := &App{readyCache: runtimekit.NewReadyStatusCache(time.Second)}
	mux := http.NewServeMux()
	runtimekit.RegisterHealthRoutes(mux, runtimekit.HealthRoutesOptions{
		DependencyStatus: func(ctx context.Context) (admin.DependencyStatus, []string) {
			status := app.cachedDependencyStatus(ctx)
			return status.deps, status.problems
		},
		ReadyIncludeDependency: true,
		DependencyPayload:      memoryReadyDependencyPayload,
	})

	rec := httptest.NewRecorder()
	mux.ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready", http.NoBody))

	var payload map[string]any

	if err := json.Unmarshal(rec.Body.Bytes(), &payload); err != nil {
		t.Fatalf("unmarshal ready body: %v", err)
	}

	deps, ok := payload["dependencies"].(map[string]any)
	if !ok {
		t.Fatalf("dependencies type = %T, want map[string]any", payload["dependencies"])
	}

	if _, exists := deps["memoryService"]; exists {
		t.Fatalf("dependencies = %#v, memoryService should be omitted", deps)
	}

	if _, exists := deps["iris"]; exists {
		t.Fatalf("dependencies = %#v, iris should be omitted", deps)
	}

	if _, exists := deps["valkey"]; !exists {
		t.Fatalf("dependencies = %#v, valkey should exist", deps)
	}

	if _, exists := deps["postgres"]; !exists {
		t.Fatalf("dependencies = %#v, postgres should exist", deps)
	}
}

func TestNewMemoryHTTPServerAppliesReadAndWriteTimeouts(t *testing.T) {
	t.Parallel()

	server := newMemoryHTTPServer(&config.Config{
		ServerPort: 30002, HTTPServerConfig: config.HTTPServerConfig{
			HTTPReadHeaderTimeout: 5 * time.Second,
			HTTPReadTimeout:       30 * time.Second,
			HTTPWriteTimeout:      30 * time.Second,
			HTTPIdleTimeout:       2 * time.Minute,
		},
	}, &App{cfg: &config.Config{}}, memoryAppServices{}, nil, nil)

	if server.ReadHeaderTimeout != 5*time.Second {
		t.Fatalf("ReadHeaderTimeout = %v, want %v", server.ReadHeaderTimeout, 5*time.Second)
	}

	if server.ReadTimeout != 30*time.Second {
		t.Fatalf("ReadTimeout = %v, want %v", server.ReadTimeout, 30*time.Second)
	}

	if server.WriteTimeout != 30*time.Second {
		t.Fatalf("WriteTimeout = %v, want %v", server.WriteTimeout, 30*time.Second)
	}

	if server.IdleTimeout != 2*time.Minute {
		t.Fatalf("IdleTimeout = %v, want %v", server.IdleTimeout, 2*time.Minute)
	}
}
