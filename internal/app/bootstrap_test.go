package app

import (
	"context"
	"errors"
	"io"
	"log/slog"
	"testing"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

type trackingCloser struct {
	closed bool
}

func (c *trackingCloser) Close() error {
	c.closed = true
	return nil
}

func TestBuildRuntimeBootstrapSuccess(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldNewMetrics := newMetrics

	defer func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		newMetrics = oldNewMetrics
	}()

	closer := &trackingCloser{}

	createLogger = func(slog.Level, string, string, string) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.NewTextHandler(io.Discard, nil)), closer, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error { return nil }, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) { return valkeyEnv.client, nil }
	pingValkeyClient = func(context.Context, valkey.Client) error { return nil }
	newMetrics = observability.NewMetrics

	runtime, err := BuildRuntimeBootstrap(t.Context(), &config.Config{
		LogLevel:        slog.LevelInfo,
		LogDir:          t.TempDir(),
		LogFile:         "bot.log",
		MetricsEnabled:  true,
		ValkeyURL:       "redis://127.0.0.1:6379/0",
		ReadyCacheTTL:   0,
		OTelServiceName: "chat-bot-go-kakao",
	})
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	defer func() {
		if closeErr := runtime.Close(t.Context()); closeErr != nil {
			t.Fatalf("runtime.Close() error = %v", closeErr)
		}
	}()

	if runtime.Logger == nil || runtime.LogCloser == nil || runtime.ValkeyClient == nil || runtime.TraceShutdown == nil {
		t.Fatalf("runtime = %#v", runtime)
	}

	if runtime.Metrics == nil {
		t.Fatal("runtime.Metrics = nil, want metrics instance")
	}
}

func TestBuildRuntimeBootstrapCleansUpOnValkeyPingFailure(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient

	defer func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
	}()

	closer := &trackingCloser{}
	traceClosed := false

	createLogger = func(slog.Level, string, string, string) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.NewTextHandler(io.Discard, nil)), closer, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error {
			traceClosed = true
			return nil
		}, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) { return valkeyEnv.client, nil }
	pingValkeyClient = func(context.Context, valkey.Client) error { return errors.New("ping valkey: boom") }

	runtime, err := BuildRuntimeBootstrap(t.Context(), &config.Config{
		LogLevel:        slog.LevelInfo,
		LogDir:          t.TempDir(),
		LogFile:         "bot.log",
		ValkeyURL:       "redis://127.0.0.1:6379/0",
		OTelServiceName: "chat-bot-go-kakao",
	})
	if err == nil {
		t.Fatal("BuildRuntimeBootstrap() error = nil, want error")
	}

	if runtime != nil {
		t.Fatalf("BuildRuntimeBootstrap() runtime = %#v, want nil", runtime)
	}

	if !closer.closed {
		t.Fatal("logger closer was not called on valkey ping failure")
	}

	if !traceClosed {
		t.Fatal("trace shutdown was not called on valkey ping failure")
	}
}

func TestBuildRuntimeBootstrapCleansUpOnTracingSetupFailure(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient

	defer func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
	}()

	closer := &trackingCloser{}

	createLogger = func(slog.Level, string, string, string) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.NewTextHandler(io.Discard, nil)), closer, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return nil, errors.New("trace boom")
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) {
		t.Fatal("createValkeyClient should not be called when tracing setup fails")
		return nil, errors.New("unexpected createValkeyClient call")
	}

	runtime, err := BuildRuntimeBootstrap(t.Context(), &config.Config{
		LogLevel:        slog.LevelInfo,
		LogDir:          t.TempDir(),
		LogFile:         "bot.log",
		ValkeyURL:       "redis://127.0.0.1:6379/0",
		OTelServiceName: "chat-bot-go-kakao",
	})
	if err == nil {
		t.Fatal("BuildRuntimeBootstrap() error = nil, want error")
	}

	if runtime != nil {
		t.Fatalf("BuildRuntimeBootstrap() runtime = %#v, want nil", runtime)
	}

	if !closer.closed {
		t.Fatal("logger closer was not called on tracing setup failure")
	}
}

func TestBuildRuntimeBootstrapCleansUpOnValkeyCreateFailure(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient

	defer func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
	}()

	closer := &trackingCloser{}
	traceClosed := false

	createLogger = func(slog.Level, string, string, string) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.NewTextHandler(io.Discard, nil)), closer, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error {
			traceClosed = true
			return nil
		}, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) {
		return nil, errors.New("create valkey boom")
	}

	runtime, err := BuildRuntimeBootstrap(t.Context(), &config.Config{
		LogLevel:        slog.LevelInfo,
		LogDir:          t.TempDir(),
		LogFile:         "bot.log",
		ValkeyURL:       "redis://127.0.0.1:6379/0",
		OTelServiceName: "chat-bot-go-kakao",
	})
	if err == nil {
		t.Fatal("BuildRuntimeBootstrap() error = nil, want error")
	}

	if runtime != nil {
		t.Fatalf("BuildRuntimeBootstrap() runtime = %#v, want nil", runtime)
	}

	if !closer.closed {
		t.Fatal("logger closer was not called on valkey client creation failure")
	}

	if !traceClosed {
		t.Fatal("trace shutdown was not called on valkey client creation failure")
	}
}
