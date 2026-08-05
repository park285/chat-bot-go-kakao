package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"strings"
	"testing"

	"github.com/park285/shared-go/pkg/telemetry"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

func TestBuildRuntimeBootstrapCleansUpOnTracingFailure(t *testing.T) {
	oldCreateLogger := createLogger
	oldCreateTelemetryProvider := createTelemetryProvider

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		createTelemetryProvider = oldCreateTelemetryProvider
	})

	logCloser := &runtimekitCloser{}

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), logCloser, nil
	}
	createTelemetryProvider = func(context.Context, telemetry.Config) (telemetryProvider, error) {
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

func TestBuildRuntimeBootstrapMapsTelemetryConfigAndShutdown(t *testing.T) {
	oldCreateLogger := createLogger
	oldCreateTelemetryProvider := createTelemetryProvider
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait
	client := newRetryTestValkeyClient(t)

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		createTelemetryProvider = oldCreateTelemetryProvider
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}

	wantConfig := telemetry.Config{
		Enabled:        true,
		ServiceName:    "chat-bot-go-kakao",
		ServiceVersion: "1.2.3",
		Environment:    "production",
		OTLPEndpoint:   "otel-collector:4317",
		OTLPInsecure:   true,
		SampleRate:     0.25,
	}

	var (
		gotConfig      telemetry.Config
		shutdownCalled bool
	)

	createTelemetryProvider = func(_ context.Context, cfg telemetry.Config) (telemetryProvider, error) {
		gotConfig = cfg

		return &runtimekitTelemetryProvider{shutdown: func(context.Context) error {
			shutdownCalled = true

			return nil
		}}, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) { return client, nil }
	pingValkeyClient = func(context.Context, valkey.Client) error { return nil }
	valkeyBootstrapMaxWait = 0

	runtime, err := BuildRuntimeBootstrap(t.Context(), &config.Config{ObservabilityConfig: config.ObservabilityConfig{
		OTelServiceName:      wantConfig.ServiceName,
		OTelServiceVersion:   wantConfig.ServiceVersion,
		OTelEnvironment:      wantConfig.Environment,
		OTelExporterEndpoint: wantConfig.OTLPEndpoint,
		OTelExporterInsecure: wantConfig.OTLPInsecure,
		OTelTraceSampleRatio: wantConfig.SampleRate,
	}})
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	if gotConfig != wantConfig {
		t.Fatalf("telemetry config = %#v, want %#v", gotConfig, wantConfig)
	}

	if runtime.TraceShutdown == nil {
		t.Fatal("runtime.TraceShutdown = nil")
	}

	if err := runtime.Close(t.Context()); err != nil {
		t.Fatalf("runtime.Close() error = %v", err)
	}

	if !shutdownCalled {
		t.Fatal("telemetry provider shutdown was not called")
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
	oldCreateTelemetryProvider := createTelemetryProvider
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait
	client := newRetryTestValkeyClient(t)

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		createTelemetryProvider = oldCreateTelemetryProvider
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}
	createTelemetryProvider = func(context.Context, telemetry.Config) (telemetryProvider, error) {
		return &runtimekitTelemetryProvider{}, nil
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
	oldCreateTelemetryProvider := createTelemetryProvider
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait
	client := newRetryTestValkeyClient(t)

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		createTelemetryProvider = oldCreateTelemetryProvider
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}
	createTelemetryProvider = func(context.Context, telemetry.Config) (telemetryProvider, error) {
		return &runtimekitTelemetryProvider{}, nil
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
	oldCreateTelemetryProvider := createTelemetryProvider
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldMaxWait := valkeyBootstrapMaxWait

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		createTelemetryProvider = oldCreateTelemetryProvider
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldMaxWait
	})

	createLogger = func(slog.Level, string, string, string, LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &runtimekitCloser{}, nil
	}
	createTelemetryProvider = func(context.Context, telemetry.Config) (telemetryProvider, error) {
		return &runtimekitTelemetryProvider{}, nil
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

type runtimekitTelemetryProvider struct {
	shutdown func(context.Context) error
}

func (p *runtimekitTelemetryProvider) Shutdown(ctx context.Context) error {
	if p == nil || p.shutdown == nil {
		return nil
	}

	if err := p.shutdown(ctx); err != nil {
		return fmt.Errorf("shutdown test telemetry provider: %w", err)
	}

	return nil
}
