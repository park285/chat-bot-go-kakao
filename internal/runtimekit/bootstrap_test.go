package runtimekit

import (
	"context"
	"errors"
	"io"
	"log/slog"
	"strings"
	"testing"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

func TestBuildRuntimeBootstrapCleansUpOnTracingFailure(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
	})

	logCloser := &runtimekitCloser{}

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), logCloser, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return nil, errors.New("trace setup failed")
	}

	_, err := BuildRuntimeBootstrap(t.Context(), &config.Config{})
	if err == nil || !strings.Contains(err.Error(), "setup tracing") {
		t.Fatalf("BuildRuntimeBootstrap() error = %v, want setup tracing error", err)
	}

	if !logCloser.closed {
		t.Fatal("log closer was not closed after tracing failure")
	}
}

func TestBuildRuntimeBootstrapReturnsLoggerCreationError(t *testing.T) {
	oldCreateLogger := createLogger

	t.Cleanup(func() {
		createLogger = oldCreateLogger
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return nil, nil, errors.New("logger setup failed")
	}

	_, err := BuildRuntimeBootstrap(t.Context(), &config.Config{})
	if err == nil || !strings.Contains(err.Error(), "create logger") {
		t.Fatalf("BuildRuntimeBootstrap() error = %v, want create logger error", err)
	}
}

func TestBuildRuntimeBootstrapMetricsFactoryHook(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait
	client := newRetryTestValkeyClient(t)

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error { return nil }, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) { return client, nil }
	pingValkeyClient = func(context.Context, valkey.Client) error { return nil }
	valkeyBootstrapMaxWait = 0

	injected := observability.NewMetrics()
	calls := 0

	runtime, err := BuildRuntimeBootstrap(t.Context(), &config.Config{}, WithMetricsFactory(func(*config.Config) *observability.Metrics {
		calls++

		return injected
	}))
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	if calls != 1 {
		t.Fatalf("metrics factory calls = %d, want 1", calls)
	}

	if runtime.Metrics != injected {
		t.Fatalf("runtime.Metrics = %p, want injected %p", runtime.Metrics, injected)
	}
}

func TestBuildRuntimeBootstrapDefaultMetricsGatedByConfig(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait
	client := newRetryTestValkeyClient(t)

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error { return nil }, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) { return client, nil }
	pingValkeyClient = func(context.Context, valkey.Client) error { return nil }
	valkeyBootstrapMaxWait = 0

	disabled, err := BuildRuntimeBootstrap(t.Context(), &config.Config{})
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	if disabled.Metrics != nil {
		t.Fatalf("default runtime.Metrics = %#v, want nil when MetricsEnabled is false", disabled.Metrics)
	}

	enabled, err := BuildRuntimeBootstrap(t.Context(), &config.Config{
		ObservabilityConfig: config.ObservabilityConfig{MetricsEnabled: true},
	})
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	if enabled.Metrics == nil {
		t.Fatal("default runtime.Metrics = nil, want metrics instance when MetricsEnabled is true")
	}
}

func TestBuildRuntimeBootstrapValkeyClientFactoryHook(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error { return nil }, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) {
		t.Fatal("package createValkeyClient should not be called when factory is injected")

		return nil, errors.New("unexpected package createValkeyClient call")
	}
	pingValkeyClient = func(context.Context, valkey.Client) error { return nil }
	valkeyBootstrapMaxWait = 0

	injectedCalls := 0
	injectedClient := newRetryTestValkeyClient(t)

	_, err := BuildRuntimeBootstrap(t.Context(), &config.Config{}, WithValkeyClientFactory(func(string, bool) (valkey.Client, error) {
		injectedCalls++

		return injectedClient, nil
	}))
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	if injectedCalls != 1 {
		t.Fatalf("injected valkey factory calls = %d, want 1", injectedCalls)
	}
}

type runtimekitCloser struct {
	closed bool
}

func (c *runtimekitCloser) Close() error {
	c.closed = true
	return nil
}
