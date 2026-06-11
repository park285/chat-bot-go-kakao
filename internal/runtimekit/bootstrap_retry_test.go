package runtimekit

import (
	"context"
	"errors"
	"io"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

func newRetryTestValkeyClient(t *testing.T) valkey.Client {
	t.Helper()

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(func() {
		client.Close()
		server.Close()
	})

	return client
}

//nolint:funlen // 재시도 경로 훅 교체가 많아 테스트가 길다.
func TestBuildRuntimeBootstrapRetriesTransientValkeyPingFailure(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait
	oldRetryInterval := valkeyBootstrapRetryInterval
	oldNow := valkeyBootstrapNow
	oldSleep := valkeyBootstrapSleep

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
		valkeyBootstrapRetryInterval = oldRetryInterval
		valkeyBootstrapNow = oldNow
		valkeyBootstrapSleep = oldSleep
	})

	now := time.Unix(1, 0)
	pingAttempts := 0
	client := newRetryTestValkeyClient(t)

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error { return nil }, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) { return client, nil }
	pingValkeyClient = func(context.Context, valkey.Client) error {
		pingAttempts++
		if pingAttempts < 3 {
			return errors.New("ping valkey: connection refused")
		}

		return nil
	}
	valkeyBootstrapMaxWait = 5 * time.Second
	valkeyBootstrapRetryInterval = 500 * time.Millisecond
	valkeyBootstrapNow = func() time.Time { return now }
	valkeyBootstrapSleep = func(d time.Duration) {
		now = now.Add(d)
	}

	runtime, err := BuildRuntimeBootstrap(t.Context(), &config.Config{
		ValkeyURL: "redis://valkey:6379/0",
	})
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	defer func() {
		if closeErr := runtime.Close(t.Context()); closeErr != nil {
			t.Fatalf("runtime.Close() error = %v", closeErr)
		}
	}()

	if pingAttempts != 3 {
		t.Fatalf("pingValkeyClient attempts = %d, want 3", pingAttempts)
	}
}

//nolint:funlen // 재시도 경로 훅 교체가 많아 테스트가 길다.
func TestBuildRuntimeBootstrapFailsAfterValkeyRetryBudgetExhausted(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait
	oldRetryInterval := valkeyBootstrapRetryInterval
	oldNow := valkeyBootstrapNow
	oldSleep := valkeyBootstrapSleep

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
		valkeyBootstrapRetryInterval = oldRetryInterval
		valkeyBootstrapNow = oldNow
		valkeyBootstrapSleep = oldSleep
	})

	now := time.Unix(1, 0)
	createAttempts := 0
	logCloser := &runtimekitCloser{}
	traceClosed := false

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), logCloser, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error {
			traceClosed = true

			return nil
		}, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) {
		createAttempts++

		return nil, errors.New("dial tcp 172.17.0.1:6380: connect: connection refused")
	}
	valkeyBootstrapMaxWait = time.Second
	valkeyBootstrapRetryInterval = 500 * time.Millisecond
	valkeyBootstrapNow = func() time.Time { return now }
	valkeyBootstrapSleep = func(d time.Duration) {
		now = now.Add(d)
	}

	runtime, err := BuildRuntimeBootstrap(t.Context(), &config.Config{
		ValkeyURL: "redis://host.docker.internal:6380/0",
	})
	if err == nil {
		t.Fatal("BuildRuntimeBootstrap() error = nil, want error")
	}

	if runtime != nil {
		t.Fatalf("BuildRuntimeBootstrap() runtime = %#v, want nil", runtime)
	}

	if !strings.Contains(err.Error(), "connection refused") {
		t.Fatalf("BuildRuntimeBootstrap() error = %v, want connection refused", err)
	}

	if createAttempts < 2 {
		t.Fatalf("createValkeyClient attempts = %d, want retry attempts", createAttempts)
	}

	if !logCloser.closed {
		t.Fatal("logger closer was not called on exhausted valkey retry budget")
	}

	if !traceClosed {
		t.Fatal("trace shutdown was not called on exhausted valkey retry budget")
	}
}

func TestValkeyBootstrapRetryHelpers(t *testing.T) {
	oldMaxWait := valkeyBootstrapMaxWait
	oldRetryInterval := valkeyBootstrapRetryInterval
	oldNow := valkeyBootstrapNow

	t.Cleanup(func() {
		valkeyBootstrapMaxWait = oldMaxWait
		valkeyBootstrapRetryInterval = oldRetryInterval
		valkeyBootstrapNow = oldNow
	})

	now := time.Date(2026, time.May, 24, 12, 0, 0, 0, time.UTC)

	valkeyBootstrapNow = func() time.Time { return now }
	valkeyBootstrapMaxWait = time.Second

	if !shouldRetryValkeyBootstrap(now.Add(time.Second)) {
		t.Fatal("shouldRetryValkeyBootstrap() = false, want true before deadline")
	}

	valkeyBootstrapMaxWait = 0

	if shouldRetryValkeyBootstrap(now.Add(time.Second)) {
		t.Fatal("shouldRetryValkeyBootstrap() = true, want false when max wait is disabled")
	}

	valkeyBootstrapRetryInterval = 0

	if got := normalizedValkeyBootstrapRetryInterval(); got != 100*time.Millisecond {
		t.Fatalf("normalizedValkeyBootstrapRetryInterval() = %v, want 100ms", got)
	}

	valkeyBootstrapRetryInterval = 250 * time.Millisecond
	if got := normalizedValkeyBootstrapRetryInterval(); got != 250*time.Millisecond {
		t.Fatalf("normalizedValkeyBootstrapRetryInterval() = %v, want 250ms", got)
	}
}

func TestCreateBootstrapValkeyClientInvalidURLStopsWithoutRetry(t *testing.T) {
	oldMaxWait := valkeyBootstrapMaxWait

	t.Cleanup(func() {
		valkeyBootstrapMaxWait = oldMaxWait
	})

	valkeyBootstrapMaxWait = 0

	_, err := createBootstrapValkeyClient(t.Context(), nil, nil, "://bad", true)

	if err == nil || !strings.Contains(err.Error(), "create valkey client") {
		t.Fatalf("createBootstrapValkeyClient() error = %v, want create valkey client error", err)
	}
}
