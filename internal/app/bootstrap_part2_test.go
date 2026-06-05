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
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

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

	createLogger = func(slog.Level, string, string, string, runtimekit.LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), &trackingCloser{}, nil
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
		LogLevel:  slog.LevelInfo,
		LogDir:    t.TempDir(),
		LogFile:   defaultLogFileName,
		ValkeyURL: "redis://valkey:6379/0", ObservabilityConfig: config.ObservabilityConfig{OTelServiceName: testServiceName},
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

	createLogger = func(slog.Level, string, string, string, runtimekit.LogRotation) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), closer, nil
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
		LogLevel:  slog.LevelInfo,
		LogDir:    t.TempDir(),
		LogFile:   defaultLogFileName,
		ValkeyURL: "redis://host.docker.internal:6380/0", ObservabilityConfig: config.ObservabilityConfig{OTelServiceName: testServiceName},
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
