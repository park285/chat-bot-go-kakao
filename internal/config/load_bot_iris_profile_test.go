package config

import (
	"testing"
	"time"
)

func TestApplyBotWebhookEnvConfigFailsWhenIrisProfileUnavailable(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, "")

	cfg := unavailableIrisProfileConfig()
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err == nil {
		t.Fatal("applyBotWebhookEnvConfig() error = nil, want profile fetch error")
	}
}

func TestApplyBotWebhookEnvConfigStrictModeReturnsProfileFetchError(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeStrict)

	cfg := unavailableIrisProfileConfig()
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err == nil {
		t.Fatal("applyBotWebhookEnvConfig() error = nil, want strict profile fetch error")
	}
}

func TestApplyBotWebhookEnvConfigFailsWhenProfileDisabled(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeStrict)

	cfg := &Config{}
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err == nil {
		t.Fatal("applyBotWebhookEnvConfig() error = nil, want disabled profile error")
	}
}

func unavailableIrisProfileConfig() *Config {
	return &Config{
		IrisConfig: IrisConfig{
			IrisBaseURL:               "http://127.0.0.1:1",
			IrisBotToken:              "bot-token",
			IrisTransport:             protocolHTTP1,
			IrisClientTimeout:         20 * time.Millisecond,
			IrisDialTimeout:           time.Millisecond,
			IrisResponseHeaderTimeout: time.Millisecond,
			IrisIdleConnTimeout:       time.Millisecond,
			IrisMaxIdleConns:          1,
			IrisMaxIdleConnsPerHost:   1,
		},
	}
}

func TestApplyBotWebhookEnvConfigLegacyModeFailsClosed(t *testing.T) {
	t.Setenv(irisWorkerProfileModeEnv, irisWorkerProfileModeLegacy)

	cfg := unavailableIrisProfileConfig()
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err == nil {
		t.Fatal("applyBotWebhookEnvConfig() error = nil, want retired mode error")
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
