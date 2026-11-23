package runtimekit

import (
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func bootstrapTestConfig(t *testing.T) *config.Config {
	t.Helper()

	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })

	server := testutil.RunMiniredis(t)

	return &config.Config{
		LogLevel:           slog.LevelInfo,
		LogDir:             t.TempDir(),
		LogFile:            "bootstrap-test.log",
		LogMaxSizeMB:       5,
		LogMaxBackups:      5,
		LogMaxAgeDays:      30,
		ValkeyURL:          "redis://" + server.Addr() + "/0",
		ValkeyDisableCache: true,
	}
}

func TestBuildRuntimeBootstrapReturnsLoggerCreationError(t *testing.T) {
	cfg := bootstrapTestConfig(t)

	cfg.LogMaxSizeMB = 0

	runtime, err := BuildRuntimeBootstrap(t.Context(), cfg)
	if err == nil || runtime != nil || !strings.Contains(err.Error(), "create logger") {
		t.Fatalf("BuildRuntimeBootstrap() = %#v, %v, want create logger error", runtime, err)
	}
}

func TestBuildRuntimeBootstrapOwnsMetricsAndCache(t *testing.T) {
	cfg := bootstrapTestConfig(t)

	runtime, err := BuildRuntimeBootstrap(t.Context(), cfg)
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	if runtime.Logger == nil || runtime.LogCloser == nil || runtime.ValkeyClient == nil {
		t.Fatalf("runtime = %#v, want logger and valkey client", runtime)
	}

	if runtime.Metrics == nil {
		t.Fatal("runtime.Metrics = nil, want metrics even when MetricsEnabled is false")
	}

	logCloser := runtime.LogCloser

	runtime.LogCloser = bootstrapCloseFunc(func() error {
		if runtime.ValkeyClient != nil {
			t.Error("logger closed before valkey client")
		}

		return logCloser.Close()
	})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	if closeErr := runtime.Close(ctx); closeErr != nil {
		t.Fatalf("runtime.Close() error = %v", closeErr)
	}
}

type bootstrapCloseFunc func() error

func (f bootstrapCloseFunc) Close() error { return f() }

func TestRuntimeBootstrapClosePreservesErrorAndClearsResources(t *testing.T) {
	closeErr := errors.New("log close failed")
	calls := 0
	runtime := &RuntimeBootstrap{LogCloser: bootstrapCloseFunc(func() error {
		calls++

		return closeErr
	})}

	if err := runtime.Close(t.Context()); !errors.Is(err, closeErr) {
		t.Fatalf("Close() = %v, want %v", err, closeErr)
	}

	if runtime.LogCloser != nil || runtime.ValkeyClient != nil {
		t.Fatalf("Close() retained resources: %#v", runtime)
	}

	if err := runtime.Close(t.Context()); err != nil || calls != 1 {
		t.Fatalf("second Close() = %v, calls = %d, want nil, 1", err, calls)
	}
}

func TestRuntimeBootstrapCloseNilAndEmpty(t *testing.T) {
	for _, runtime := range []*RuntimeBootstrap{nil, {}} {
		if err := runtime.Close(t.Context()); err != nil {
			t.Fatalf("Close() = %v, want nil", err)
		}
	}
}
