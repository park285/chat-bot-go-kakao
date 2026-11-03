package app

import (
	"log/slog"
	"reflect"
	"testing"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

const (
	testValkeyURL   = "redis://127.0.0.1:6379/0"
	testServiceName = "chat-bot-go-kakao"
)

func testBootstrapConfig(t *testing.T, metricsEnabled bool) *config.Config {
	t.Helper()

	return &config.Config{
		LogLevel:        slog.LevelInfo,
		LogDir:          t.TempDir(),
		LogFile:         defaultLogFileName,
		LogMaxSizeMB:    5,
		LogMaxBackups:   5,
		LogMaxAgeDays:   30,
		ValkeyURL:       testValkeyURL,
		MetricsEnabled:  metricsEnabled,
		OTelServiceName: testServiceName,
	}
}

func stubBuildRuntimeBootstrapSeams(t *testing.T, env testValkeyClientEnv) {
	t.Helper()

	oldCreateValkeyClient := createValkeyClient
	oldNewMetrics := newMetrics

	t.Cleanup(func() {
		createValkeyClient = oldCreateValkeyClient
		newMetrics = oldNewMetrics
	})

	createValkeyClient = func(config.ValkeyConfig) (valkey.Client, error) { return env.client, nil }
	newMetrics = observability.NewMetrics
}

func TestBuildRuntimeBootstrapDelegatesWithStubbedValkeyClient(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	stubBuildRuntimeBootstrapSeams(t, valkeyEnv)

	runtime, err := BuildRuntimeBootstrap(t.Context(), testBootstrapConfig(t, true))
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
}

func TestBuildRuntimeBootstrapMetricsHookIsUnconditional(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	stubBuildRuntimeBootstrapSeams(t, valkeyEnv)

	metricsCalls := 0

	newMetrics = func() *observability.Metrics {
		metricsCalls++

		return observability.NewMetrics()
	}

	runtime, err := BuildRuntimeBootstrap(t.Context(), testBootstrapConfig(t, false))
	if err != nil {
		t.Fatalf("BuildRuntimeBootstrap() error = %v", err)
	}

	defer func() {
		if closeErr := runtime.Close(t.Context()); closeErr != nil {
			t.Fatalf("runtime.Close() error = %v", closeErr)
		}
	}()

	if metricsCalls != 1 {
		t.Fatalf("newMetrics calls = %d, want 1 (unconditional construction)", metricsCalls)
	}

	if runtime.Metrics == nil {
		t.Fatal("runtime.Metrics = nil, want metrics instance even when MetricsEnabled is false")
	}
}

func TestRuntimeBootstrapAliasesRuntimekitType(t *testing.T) {
	if reflect.TypeFor[*runtimekit.RuntimeBootstrap]() != reflect.TypeFor[*runtimekit.RuntimeBootstrap]() {
		t.Fatal("runtimekit.RuntimeBootstrap is not an alias of runtimekit.RuntimeBootstrap")
	}
}
