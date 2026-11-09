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
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait
	client := newRetryTestValkeyClient(t)

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}
	createValkeyClient = func(config.ValkeyConfig) (valkey.Client, error) { return client, nil }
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
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait
	client := newRetryTestValkeyClient(t)

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}
	createValkeyClient = func(config.ValkeyConfig) (valkey.Client, error) { return client, nil }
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
		MetricsEnabled: true,
	})
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	if enabled.Metrics == nil {
		t.Fatal("default runtime.Metrics = nil, want metrics instance when MetricsEnabled is true")
	}
}

type runtimekitCloser struct {
	closed bool
}

func (c *runtimekitCloser) Close() error {
	c.closed = true
	return nil
}
