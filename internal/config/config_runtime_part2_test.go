package config

import (
	"bytes"
	"log/slog"
	"strings"
	"testing"
	"time"
)

func TestApplySharedRuntimeEnvConfigKeepsRoleRuntimeFieldsUntouched(t *testing.T) {
	t.Setenv("SERVER_PORT", "32000")
	t.Setenv("VALKEY_URL", "redis://127.0.0.1:6379/9")
	t.Setenv("PROMPTS_PATH", "shared-prompts.yml")

	cfg := &Config{DatabaseConfig: DatabaseConfig{DatabaseURL: "keep-db"}, AssetPathsConfig: AssetPathsConfig{MessagesPath: "keep-messages"}}

	applySharedRuntimeEnvConfig(cfg)

	if cfg.ServerPort != 32000 {
		t.Fatalf("applySharedRuntimeEnvConfig() ServerPort = %d, want %d", cfg.ServerPort, 32000)
	}

	if cfg.ValkeyURL != "redis://127.0.0.1:6379/9" {
		t.Fatalf("applySharedRuntimeEnvConfig() ValkeyURL = %q, want %q", cfg.ValkeyURL, "redis://127.0.0.1:6379/9")
	}

	if cfg.PromptsPath != "shared-prompts.yml" {
		t.Fatalf("applySharedRuntimeEnvConfig() PromptsPath = %q, want %q", cfg.PromptsPath, "shared-prompts.yml")
	}

	if cfg.MessagesPath != "keep-messages" {
		t.Fatalf("applySharedRuntimeEnvConfig() MessagesPath = %q, want %q", cfg.MessagesPath, "keep-messages")
	}

	if cfg.DatabaseURL != "keep-db" {
		t.Fatalf("applySharedRuntimeEnvConfig() DatabaseURL = %q, want %q", cfg.DatabaseURL, "keep-db")
	}
}

func TestApplyMemoryDatabaseEnvConfigDefaultsPoolToEnvelope(t *testing.T) {
	t.Setenv("DATABASE_MAX_OPEN_CONNS", "")
	t.Setenv("DATABASE_MAX_IDLE_CONNS", "")

	var cfg Config

	if err := applyDatabaseRuntimeEnvConfig(&cfg); err != nil {
		t.Fatalf("applyDatabaseRuntimeEnvConfig() error = %v", err)
	}

	if cfg.DatabaseMaxOpenConns != 8 || cfg.DatabaseMaxIdleConns != 8 {
		t.Fatalf("database pool defaults = (%d,%d), want (8,8)", cfg.DatabaseMaxOpenConns, cfg.DatabaseMaxIdleConns)
	}
}

func TestApplyBotClientTimeoutEnvConfigUsesNewSecondVars(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", "12")
	t.Setenv("IRIS_HTTP_DIAL_TIMEOUT_SECONDS", "4")
	t.Setenv("IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS", "8")
	t.Setenv("IRIS_CLIENT_TIMEOUT", "1ms")
	t.Setenv("IRIS_DIAL_TIMEOUT", "1ms")
	t.Setenv("IRIS_RESPONSE_HEADER_TIMEOUT", "1ms")

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.IrisClientTimeout != 12*time.Second || cfg.IrisDialTimeout != 4*time.Second || cfg.IrisResponseHeaderTimeout != 8*time.Second {
		t.Fatalf("iris timeouts = (%v,%v,%v), want (12s,4s,8s)", cfg.IrisClientTimeout, cfg.IrisDialTimeout, cfg.IrisResponseHeaderTimeout)
	}
}

func TestApplyBotClientTimeoutEnvConfigFallsBackToLegacyDurationVars(t *testing.T) {
	var logs bytes.Buffer

	previous := slog.Default()

	t.Cleanup(func() { slog.SetDefault(previous) })
	slog.SetDefault(slog.New(slog.NewJSONHandler(&logs, &slog.HandlerOptions{Level: slog.LevelWarn})))

	cfg := &Config{}

	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", "")
	t.Setenv("IRIS_HTTP_DIAL_TIMEOUT_SECONDS", "")
	t.Setenv("IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS", "")
	t.Setenv("IRIS_CLIENT_TIMEOUT", "1500ms")
	t.Setenv("IRIS_DIAL_TIMEOUT", "250ms")
	t.Setenv("IRIS_RESPONSE_HEADER_TIMEOUT", "750ms")

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.IrisClientTimeout != 1500*time.Millisecond || cfg.IrisDialTimeout != 250*time.Millisecond || cfg.IrisResponseHeaderTimeout != 750*time.Millisecond {
		t.Fatalf("iris legacy timeouts = (%v,%v,%v)", cfg.IrisClientTimeout, cfg.IrisDialTimeout, cfg.IrisResponseHeaderTimeout)
	}

	got := logs.String()
	assertLogContains(t, got, "IRIS_CLIENT_TIMEOUT", "IRIS_HTTP_TIMEOUT_SECONDS")
	assertLogContains(t, got, "IRIS_DIAL_TIMEOUT", "IRIS_HTTP_DIAL_TIMEOUT_SECONDS")
	assertLogContains(t, got, "IRIS_RESPONSE_HEADER_TIMEOUT", "IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS")

	if count := strings.Count(got, "deprecated environment variable used"); count != 3 {
		t.Fatalf("legacy timeout warning count = %d, want 3; logs=%s", count, got)
	}
}

func TestApplyBotClientTimeoutEnvConfigRejectsNonPositiveValues(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", "0")
	t.Setenv("IRIS_HTTP_DIAL_TIMEOUT_SECONDS", "-3")
	t.Setenv("IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS", "")
	t.Setenv("IRIS_RESPONSE_HEADER_TIMEOUT", "0s")

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.IrisClientTimeout != 10*time.Second || cfg.IrisDialTimeout != 3*time.Second || cfg.IrisResponseHeaderTimeout != 10*time.Second {
		t.Fatalf("non-positive timeouts = (%v,%v,%v), want defaults (10s,3s,10s)", cfg.IrisClientTimeout, cfg.IrisDialTimeout, cfg.IrisResponseHeaderTimeout)
	}
}

func TestApplyBotClientTimeoutEnvConfig_DefaultsLawKeywordTimeoutToCLIProxyTimeout(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CLIPROXY_TIMEOUT", "17s")

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.CLIProxyTimeout != 17*time.Second {
		t.Fatalf("CLIProxyTimeout = %v, want %v", cfg.CLIProxyTimeout, 17*time.Second)
	}

	if cfg.LawKeywordExtractionTimeout != 17*time.Second {
		t.Fatalf("LawKeywordExtractionTimeout = %v, want %v", cfg.LawKeywordExtractionTimeout, 17*time.Second)
	}
}

func TestApplyBotClientTimeoutEnvConfig_DefaultTimeoutIsThreeMinutes(t *testing.T) {
	cfg := &Config{}

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.CLIProxyTimeout != DefaultCLIProxyTimeout {
		t.Fatalf("CLIProxyTimeout = %v, want %v", cfg.CLIProxyTimeout, DefaultCLIProxyTimeout)
	}

	if cfg.LawKeywordExtractionTimeout != DefaultCLIProxyTimeout {
		t.Fatalf("LawKeywordExtractionTimeout = %v, want %v", cfg.LawKeywordExtractionTimeout, DefaultCLIProxyTimeout)
	}

	if cfg.ImageVisionTimeout != 90*time.Second {
		t.Fatalf("ImageVisionTimeout = %v, want %v", cfg.ImageVisionTimeout, 90*time.Second)
	}

	if cfg.ImageVisionMinBudget != 30*time.Second {
		t.Fatalf("ImageVisionMinBudget = %v, want %v", cfg.ImageVisionMinBudget, 30*time.Second)
	}
}

func TestApplyBotClientTimeoutEnvConfig_ImageVisionTimeoutLoadsCurrentNames(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IMAGE_VISION_TIMEOUT", "88s")
	t.Setenv("IMAGE_VISION_MIN_BUDGET", "33s")

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.ImageVisionTimeout != 88*time.Second {
		t.Fatalf("ImageVisionTimeout = %v, want %v", cfg.ImageVisionTimeout, 88*time.Second)
	}

	if cfg.ImageVisionMinBudget != 33*time.Second {
		t.Fatalf("ImageVisionMinBudget = %v, want %v", cfg.ImageVisionMinBudget, 33*time.Second)
	}
}

func TestApplyBotClientTimeoutEnvConfig_StreamTimeoutDefaults(t *testing.T) {
	cfg := &Config{}

	applyBotClientTimeoutEnvConfig(cfg)

	if cfg.CLIProxyStreamTimeout != 3*time.Minute {
		t.Fatalf("CLIProxyStreamTimeout = %v, want %v", cfg.CLIProxyStreamTimeout, 3*time.Minute)
	}

	if cfg.StreamNotifyFirstDelay != 10*time.Second {
		t.Fatalf("StreamNotifyFirstDelay = %v, want %v", cfg.StreamNotifyFirstDelay, 10*time.Second)
	}

	if cfg.StreamNotifySecondDelay != 40*time.Second {
		t.Fatalf("StreamNotifySecondDelay = %v, want %v", cfg.StreamNotifySecondDelay, 40*time.Second)
	}
}
