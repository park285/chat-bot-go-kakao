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

func TestSecretFileOnlyReturnsEmptyWhenNeitherSourceIsSet(t *testing.T) {
	for _, spec := range failClosedEnvKeys() {
		if !spec.inlineRejected {
			continue
		}

		key := spec.key

		t.Run(key, func(t *testing.T) {
			t.Setenv(key, "")
			t.Setenv(key+"_FILE", "")

			value, err := secretFileOnly(key)
			if err != nil {
				t.Fatalf("secretFileOnly(%s) error = %v, want the unset path to stay silent", key, err)
			}

			if value != "" {
				t.Fatalf("secretFileOnly(%s) = %q, want empty", key, value)
			}
		})
	}
}

func TestPublicMetricsRouteRequiresAuthToken(t *testing.T) {
	const want = "METRICS_PUBLIC_ENABLED=true"

	cfg := &Config{}

	cfg.MetricsEnabled = true
	cfg.MetricsPublicEnabled = true
	cfg.MetricsAuthToken = ""

	if !containsSubstring(cfg.validateBotDiagnostics(), want) {
		t.Fatalf("unauthenticated public /metrics accepted; problems = %#v", cfg.validateBotDiagnostics())
	}

	cfg.MetricsAuthToken = strings.Repeat("a", 31)
	if !containsSubstring(cfg.validateBotDiagnostics(), want) {
		t.Fatalf("31-byte token accepted for public /metrics; problems = %#v", cfg.validateBotDiagnostics())
	}

	cfg.MetricsAuthToken = strings.Repeat("a", 32)
	if containsSubstring(cfg.validateBotDiagnostics(), want) {
		t.Fatalf("32-byte token rejected for public /metrics; problems = %#v", cfg.validateBotDiagnostics())
	}
}

func TestMetricsListenerRouteRequiresAuthToken(t *testing.T) {
	const want = "CHATBOTGO_METRICS_ADDR is set"

	for _, addr := range []string{"127.0.0.1:31091", "0.0.0.0:31091"} {
		cfg := &Config{}

		cfg.MetricsEnabled = true
		cfg.MetricsListenAddr = addr
		cfg.MetricsAllowNonLoopback = true
		cfg.MetricsAuthToken = ""

		if !containsSubstring(cfg.validateBotDiagnostics(), want) {
			t.Fatalf("%s: unauthenticated /metrics listener accepted; problems = %#v", addr, cfg.validateBotDiagnostics())
		}

		cfg.MetricsAuthToken = strings.Repeat("a", 31)
		if !containsSubstring(cfg.validateBotDiagnostics(), want) {
			t.Fatalf("%s: 31-byte token accepted for the /metrics listener; problems = %#v", addr, cfg.validateBotDiagnostics())
		}

		cfg.MetricsAuthToken = strings.Repeat("a", 32)
		if containsSubstring(cfg.validateBotDiagnostics(), want) {
			t.Fatalf("%s: 32-byte token rejected for the /metrics listener; problems = %#v", addr, cfg.validateBotDiagnostics())
		}
	}
}

func TestMetricsListenerValidationTracksRouteEnablementCondition(t *testing.T) {
	const want = "CHATBOTGO_METRICS_ADDR is set"

	for name, cfg := range map[string]*Config{
		"metrics-disabled": {ObservabilityConfig: ObservabilityConfig{MetricsListenAddr: "127.0.0.1:31091"}},
		"addr-unset":       {ObservabilityConfig: ObservabilityConfig{MetricsEnabled: true}},
	} {
		if containsSubstring(cfg.validateBotDiagnostics(), want) {
			t.Fatalf("%s must not require a metrics token; no /metrics listener is started", name)
		}
	}
}

func TestPublicMetricsValidationTracksRouteEnablementCondition(t *testing.T) {
	const want = "METRICS_PUBLIC_ENABLED=true"

	for name, flags := range map[string][2]bool{
		"metrics-disabled":  {false, true},
		"public-flag-unset": {true, false},
		"both-flags-unset":  {false, false},
	} {
		t.Run(name, func(t *testing.T) {
			cfg := &Config{}

			cfg.MetricsEnabled = flags[0]
			cfg.MetricsPublicEnabled = flags[1]

			if containsSubstring(cfg.validateBotDiagnostics(), want) {
				t.Fatalf("%s must not require a metrics token; /metrics is not on the public mux", name)
			}
		})
	}
}
