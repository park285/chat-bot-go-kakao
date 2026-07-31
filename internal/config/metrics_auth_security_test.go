package config

import (
	"strings"
	"testing"
)

func TestMetricsAuthTokenLoadsFromSecretFile(t *testing.T) {
	t.Setenv("CHATBOTGO_METRICS_AUTH_TOKEN", "")
	t.Setenv("CHATBOTGO_METRICS_AUTH_TOKEN_FILE",
		writeSecretFile(t, t.TempDir(), "metrics-auth-token", "0123456789abcdef0123456789abcdef", 0o640))

	cfg := &Config{}
	if err := applySharedBaseEnvConfig(cfg); err != nil {
		t.Fatalf("applySharedBaseEnvConfig() error = %v", err)
	}

	if cfg.MetricsAuthToken != "0123456789abcdef0123456789abcdef" {
		t.Fatalf("MetricsAuthToken = %q, want value from CHATBOTGO_METRICS_AUTH_TOKEN_FILE", cfg.MetricsAuthToken)
	}
}

func TestMetricsAuthTokenRejectsInlineEnvironmentValue(t *testing.T) {
	t.Setenv("CHATBOTGO_METRICS_AUTH_TOKEN", "0123456789abcdef0123456789abcdef")
	t.Setenv("CHATBOTGO_METRICS_AUTH_TOKEN_FILE", "")

	cfg := &Config{}

	err := applySharedBaseEnvConfig(cfg)
	if err == nil {
		t.Fatal("inline CHATBOTGO_METRICS_AUTH_TOKEN accepted, want rejection in favor of CHATBOTGO_METRICS_AUTH_TOKEN_FILE")
	}

	if !strings.Contains(err.Error(), "CHATBOTGO_METRICS_AUTH_TOKEN_FILE") {
		t.Fatalf("inline rejection error = %v, want error pointing at CHATBOTGO_METRICS_AUTH_TOKEN_FILE", err)
	}

	if cfg.MetricsAuthToken != "" {
		t.Fatalf("MetricsAuthToken = %q after inline rejection, want empty", cfg.MetricsAuthToken)
	}
}
