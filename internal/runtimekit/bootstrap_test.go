package runtimekit

import (
	"errors"
	"log/slog"
	"strings"
	"testing"

	"github.com/alicebob/miniredis/v2"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

// bootstrapTestConfig는 임시 로그 디렉터리와 miniredis 주소를 쓰는 실제 bootstrap 설정이다.
// BuildRuntimeBootstrap은 프로세스 기본 logger를 바꾸므로 테스트가 끝나면 되돌린다.
func bootstrapTestConfig(t *testing.T) (*config.Config, *miniredis.Miniredis) {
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
	}, server
}

func TestBuildRuntimeBootstrapReturnsLoggerCreationError(t *testing.T) {
	cfg, _ := bootstrapTestConfig(t)

	cfg.LogMaxSizeMB = 0

	runtime, err := BuildRuntimeBootstrap(t.Context(), cfg)
	if err == nil || runtime != nil || !strings.Contains(err.Error(), "create logger") {
		t.Fatalf("BuildRuntimeBootstrap() = %#v, %v, want create logger error", runtime, err)
	}
}

func TestBuildRuntimeBootstrapOwnsMetricsValkeyAndWriterGuard(t *testing.T) {
	cfg, server := bootstrapTestConfig(t)

	runtime, err := BuildRuntimeBootstrap(t.Context(), cfg)
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	if runtime.Logger == nil || runtime.LogCloser == nil || runtime.ValkeyClient == nil || runtime.WriterGuard == nil {
		t.Fatalf("runtime = %#v, want logger, valkey client and writer guard", runtime)
	}

	if runtime.Metrics == nil {
		t.Fatal("runtime.Metrics = nil, want metrics even when MetricsEnabled is false")
	}

	if owner, getErr := server.Get(defaultWriterGuardKey); getErr != nil || owner == "" {
		t.Fatalf("writer guard key = %q, %v, want held while runtime is open", owner, getErr)
	}

	if closeErr := runtime.Close(t.Context()); closeErr != nil {
		t.Fatalf("runtime.Close() error = %v", closeErr)
	}

	if server.Exists(defaultWriterGuardKey) {
		t.Fatal("writer guard key remained after runtime.Close()")
	}
}

func TestBuildRuntimeBootstrapRejectsHeldWriterGuard(t *testing.T) {
	cfg, server := bootstrapTestConfig(t)

	if err := server.Set(defaultWriterGuardKey, "other-owner"); err != nil {
		t.Fatalf("seed writer guard: %v", err)
	}

	runtime, err := BuildRuntimeBootstrap(t.Context(), cfg)
	if !errors.Is(err, ErrWriterGuardHeld) || runtime != nil {
		t.Fatalf("BuildRuntimeBootstrap() = %#v, %v, want %v", runtime, err, ErrWriterGuardHeld)
	}

	if owner, getErr := server.Get(defaultWriterGuardKey); getErr != nil || owner != "other-owner" {
		t.Fatalf("writer guard owner = %q, %v, want other-owner untouched", owner, getErr)
	}
}
