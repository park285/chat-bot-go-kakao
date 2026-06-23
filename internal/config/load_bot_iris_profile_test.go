package config

import (
	"testing"
	"time"
)

func TestApplyBotWebhookEnvConfigFallsBackToLegacyWhenIrisProfileUnavailable(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, "")

	cfg := unavailableIrisProfileConfig()
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err != nil {
		t.Fatalf("applyBotWebhookEnvConfig() error = %v, want nil fallback", err)
	}

	if cfg.WebhookWorkerCount <= 0 {
		t.Fatalf("WebhookWorkerCount = %d, want legacy fallback value", cfg.WebhookWorkerCount)
	}

	if cfg.WebhookQueueSize <= 0 {
		t.Fatalf("WebhookQueueSize = %d, want legacy fallback value", cfg.WebhookQueueSize)
	}
}

func TestApplyBotWebhookEnvConfigStrictModeReturnsProfileFetchError(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeStrict)

	cfg := unavailableIrisProfileConfig()
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err == nil {
		t.Fatal("applyBotWebhookEnvConfig() error = nil, want strict profile fetch error")
	}
}

func TestApplyBotWebhookEnvConfigUsesLegacyWhenProfileDisabled(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeStrict)

	cfg := &Config{}
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err != nil {
		t.Fatalf("applyBotWebhookEnvConfig() error = %v, want nil disabled fallback", err)
	}

	if cfg.WebhookWorkerCount <= 0 {
		t.Fatalf("WebhookWorkerCount = %d, want legacy fallback value", cfg.WebhookWorkerCount)
	}
}

func unavailableIrisProfileConfig() *Config {
	return &Config{
		IrisConfig: IrisConfig{
			IrisBaseURL:               "http://127.0.0.1:1",
			IrisBotToken:              "bot-token",
			IrisTransport:             "http1",
			IrisClientTimeout:         20 * time.Millisecond,
			IrisDialTimeout:           time.Millisecond,
			IrisResponseHeaderTimeout: time.Millisecond,
			IrisIdleConnTimeout:       time.Millisecond,
			IrisMaxIdleConns:          1,
			IrisMaxIdleConnsPerHost:   1,
		},
	}
}

func TestApplyBotWebhookEnvConfigLegacyModeSkipsUnavailableIrisProfile(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeLegacy)

	cfg := unavailableIrisProfileConfig()
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err != nil {
		t.Fatalf("applyBotWebhookEnvConfig() error = %v, want nil legacy mode", err)
	}

	if cfg.WebhookWorkerCount <= 0 || cfg.WorkerProfileVersion <= 0 {
		t.Fatalf("profile was not populated from legacy fallback: workers=%d version=%d", cfg.WebhookWorkerCount, cfg.WorkerProfileVersion)
	}
}

func TestResolveIrisWorkerProfileMode(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, "")

	if got := resolveIrisWorkerProfileMode(); got != irisWorkerProfileModeAuto {
		t.Fatalf("default mode = %q, want auto", got)
	}

	t.Setenv(irisWorkerProfileModeEnv, "legacy")

	if got := resolveIrisWorkerProfileMode(); got != irisWorkerProfileModeLegacy {
		t.Fatalf("legacy mode = %q", got)
	}

	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeStrict)

	if got := resolveIrisWorkerProfileMode(); got != irisWorkerProfileModeStrict {
		t.Fatalf("strict mode = %q", got)
	}
}
