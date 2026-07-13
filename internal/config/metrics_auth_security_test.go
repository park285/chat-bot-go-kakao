package config

import "testing"

func TestMetricsAuthTokenLoadsFromEnvironment(t *testing.T) {
	t.Setenv("CHATBOTGO_METRICS_AUTH_TOKEN", "0123456789abcdef0123456789abcdef")
	t.Setenv("CHATBOTGO_METRICS_AUTH_TOKEN_FILE", "")

	cfg := &Config{}
	applySharedBaseEnvConfig(cfg)

	if cfg.MetricsAuthToken != "0123456789abcdef0123456789abcdef" {
		t.Fatal("MetricsAuthToken did not load from CHATBOTGO_METRICS_AUTH_TOKEN")
	}
}
