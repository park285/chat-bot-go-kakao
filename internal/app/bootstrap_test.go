package app

import (
	"context"
	"errors"
	"io"
	"log/slog"
	"strings"
	"testing"
	"time"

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
	oldValkeyBootstrapMaxWait := valkeyBootstrapMaxWait

	defer func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldValkeyBootstrapMaxWait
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
	valkeyBootstrapMaxWait = 0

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
	oldValkeyBootstrapMaxWait := valkeyBootstrapMaxWait

	defer func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		valkeyBootstrapMaxWait = oldValkeyBootstrapMaxWait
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
	valkeyBootstrapMaxWait = 0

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

//nolint:funlen // 재시도 경로 훅 교체가 많아 테스트가 길다.
func TestBuildRuntimeBootstrapRetriesTransientValkeyCreateFailure(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldValkeyBootstrapMaxWait := valkeyBootstrapMaxWait
	oldValkeyBootstrapRetryInterval := valkeyBootstrapRetryInterval
	oldValkeyBootstrapNow := valkeyBootstrapNow
	oldValkeyBootstrapSleep := valkeyBootstrapSleep

	defer func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldValkeyBootstrapMaxWait
		valkeyBootstrapRetryInterval = oldValkeyBootstrapRetryInterval
		valkeyBootstrapNow = oldValkeyBootstrapNow
		valkeyBootstrapSleep = oldValkeyBootstrapSleep
	}()

	now := time.Unix(1, 0)
	createAttempts := 0

	createLogger = func(slog.Level, string, string, string) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.NewTextHandler(io.Discard, nil)), &trackingCloser{}, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error { return nil }, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) {
		createAttempts++
		if createAttempts < 3 {
			return nil, errors.New("dial tcp 172.17.0.1:6380: connect: connection refused")
		}

		return valkeyEnv.client, nil
	}
	pingValkeyClient = func(context.Context, valkey.Client) error { return nil }
	valkeyBootstrapMaxWait = 5 * time.Second
	valkeyBootstrapRetryInterval = 500 * time.Millisecond
	valkeyBootstrapNow = func() time.Time { return now }
	valkeyBootstrapSleep = func(d time.Duration) {
		now = now.Add(d)
	}

	runtime, err := BuildRuntimeBootstrap(t.Context(), &config.Config{
		LogLevel:        slog.LevelInfo,
		LogDir:          t.TempDir(),
		LogFile:         "bot.log",
		ValkeyURL:       "redis://host.docker.internal:6380/0",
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

	if createAttempts != 3 {
		t.Fatalf("createValkeyClient attempts = %d, want 3", createAttempts)
	}
}

//nolint:funlen // 재시도 경로 훅 교체가 많아 테스트가 길다.
func TestBuildRuntimeBootstrapRetriesTransientValkeyPingFailure(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldPingValkeyClient := pingValkeyClient
	oldValkeyBootstrapMaxWait := valkeyBootstrapMaxWait
	oldValkeyBootstrapRetryInterval := valkeyBootstrapRetryInterval
	oldValkeyBootstrapNow := valkeyBootstrapNow
	oldValkeyBootstrapSleep := valkeyBootstrapSleep

	defer func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		pingValkeyClient = oldPingValkeyClient
		valkeyBootstrapMaxWait = oldValkeyBootstrapMaxWait
		valkeyBootstrapRetryInterval = oldValkeyBootstrapRetryInterval
		valkeyBootstrapNow = oldValkeyBootstrapNow
		valkeyBootstrapSleep = oldValkeyBootstrapSleep
	}()

	now := time.Unix(1, 0)
	pingAttempts := 0

	createLogger = func(slog.Level, string, string, string) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.NewTextHandler(io.Discard, nil)), &trackingCloser{}, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return func(context.Context) error { return nil }, nil
	}
	createValkeyClient = func(string, bool) (valkey.Client, error) { return valkeyEnv.client, nil }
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
		LogLevel:        slog.LevelInfo,
		LogDir:          t.TempDir(),
		LogFile:         "bot.log",
		ValkeyURL:       "redis://valkey:6379/0",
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

	if pingAttempts != 3 {
		t.Fatalf("pingValkeyClient attempts = %d, want 3", pingAttempts)
	}
}

//nolint:funlen // 재시도 예산 소진 검증에 필요한 훅이 많다.
func TestBuildRuntimeBootstrapFailsAfterValkeyRetryBudgetExhausted(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing
	oldCreateValkeyClient := createValkeyClient
	oldValkeyBootstrapMaxWait := valkeyBootstrapMaxWait
	oldValkeyBootstrapRetryInterval := valkeyBootstrapRetryInterval
	oldValkeyBootstrapNow := valkeyBootstrapNow
	oldValkeyBootstrapSleep := valkeyBootstrapSleep

	defer func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
		createValkeyClient = oldCreateValkeyClient
		valkeyBootstrapMaxWait = oldValkeyBootstrapMaxWait
		valkeyBootstrapRetryInterval = oldValkeyBootstrapRetryInterval
		valkeyBootstrapNow = oldValkeyBootstrapNow
		valkeyBootstrapSleep = oldValkeyBootstrapSleep
	}()

	now := time.Unix(1, 0)
	createAttempts := 0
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
		LogLevel:        slog.LevelInfo,
		LogDir:          t.TempDir(),
		LogFile:         "bot.log",
		ValkeyURL:       "redis://host.docker.internal:6380/0",
		OTelServiceName: "chat-bot-go-kakao",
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

	if !closer.closed {
		t.Fatal("logger closer was not called on exhausted valkey retry budget")
	}

	if !traceClosed {
		t.Fatal("trace shutdown was not called on exhausted valkey retry budget")
	}
}
