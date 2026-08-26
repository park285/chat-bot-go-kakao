package config

import (
	"slices"
	"testing"
)

func baseDiagnosticsConfig() *Config {
	cfg := &Config{}

	cfg.AdminToken = testAdminTokenFixture

	return cfg
}

func TestCB01PprofRequiresStrongAdminToken(t *testing.T) {
	cfg := baseDiagnosticsConfig()

	cfg.PprofListenAddr = "127.0.0.1:31061"
	cfg.AdminToken = "0123456789abcdef0123456789abcde"

	problems := cfg.validateBotDiagnostics()
	if !containsSubstring(problems, "ADMIN_TOKEN must contain at least 32 bytes when CHATBOTGO_PPROF_ADDR is set") {
		t.Fatalf("expected strong admin-token requirement, got %#v", problems)
	}

	cfg.AdminToken = testAdminTokenFixture
	if problems := cfg.validateBotDiagnostics(); containsSubstring(problems, "ADMIN_TOKEN must contain at least 32 bytes") {
		t.Fatalf("32-byte admin token rejected, got %#v", problems)
	}
}

func TestCB01PprofRequiresAdminTokenWhenEnabled_9c149273(t *testing.T) {
	cfg := &Config{}

	cfg.PprofListenAddr = "127.0.0.1:31061"

	problems := cfg.validateBotDiagnostics()

	if !containsSubstring(problems, "ADMIN_TOKEN is required when CHATBOTGO_PPROF_ADDR is set") {
		t.Fatalf("expected admin-token requirement, got %#v", problems)
	}
}

func TestCB01PprofRejectsNonLoopbackBindWithoutOverride_9a613bad(t *testing.T) {
	cfg := baseDiagnosticsConfig()

	cfg.PprofListenAddr = ":31061"

	problems := cfg.validateBotDiagnostics()
	if !containsSubstring(problems, "CHATBOTGO_PPROF_ADDR must bind to loopback") {
		t.Fatalf("expected non-loopback rejection, got %#v", problems)
	}

	cfg.PprofAllowNonLoopback = true
	if problems := cfg.validateBotDiagnostics(); containsSubstring(problems, "CHATBOTGO_PPROF_ADDR must bind to loopback") {
		t.Fatalf("override should allow non-loopback bind, got %#v", problems)
	}

	cfg.PprofAllowNonLoopback = false
	cfg.PprofListenAddr = "127.0.0.1:31061"

	if problems := cfg.validateBotDiagnostics(); containsSubstring(problems, "CHATBOTGO_PPROF_ADDR must bind to loopback") {
		t.Fatalf("loopback bind should be accepted, got %#v", problems)
	}
}

func TestCB01MetricsRejectsNonLoopbackBindWithoutOverride_272c6886(t *testing.T) {
	cfg := baseDiagnosticsConfig()

	cfg.MetricsEnabled = true
	cfg.MetricsListenAddr = ":31091"

	problems := cfg.validateBotDiagnostics()
	if !containsSubstring(problems, "CHATBOTGO_METRICS_ADDR must bind to loopback") {
		t.Fatalf("expected metrics non-loopback rejection, got %#v", problems)
	}

	cfg.MetricsAllowNonLoopback = true
	if problems := cfg.validateBotDiagnostics(); containsSubstring(problems, "CHATBOTGO_METRICS_ADDR must bind to loopback") {
		t.Fatalf("override should allow non-loopback metrics bind, got %#v", problems)
	}

	if problems := cfg.validateBotDiagnostics(); !containsSubstring(problems, "CHATBOTGO_METRICS_AUTH_TOKEN must contain at least 32 bytes") {
		t.Fatalf("non-loopback metrics must require authentication, got %#v", problems)
	}

	cfg.MetricsAuthToken = "0123456789abcdef0123456789abcdef"
	if problems := cfg.validateBotDiagnostics(); containsSubstring(problems, "CHATBOTGO_METRICS_AUTH_TOKEN") {
		t.Fatalf("strong metrics token should satisfy authentication validation, got %#v", problems)
	}

	cfg.MetricsAllowNonLoopback = false
	cfg.MetricsListenAddr = "127.0.0.1:31091"

	if problems := cfg.validateBotDiagnostics(); containsSubstring(problems, "CHATBOTGO_METRICS_ADDR must bind to loopback") {
		t.Fatalf("loopback metrics bind should be accepted, got %#v", problems)
	}
}

func TestCB01H3ClientCAWithoutRequireClientCertFailsValidation_d48bd9f6(t *testing.T) {
	cfg := baseDiagnosticsConfig()

	cfg.H3ClientCAFile = "/run/chatbotgo/client-ca.crt"
	cfg.H3RequireClientCert = false

	problems := cfg.validateBotDiagnostics()
	if !containsSubstring(problems, "CHATBOTGO_H3_REQUIRE_CLIENT_CERT must be true when CHATBOTGO_H3_CLIENT_CA_FILE is set") {
		t.Fatalf("expected mTLS silent-downgrade rejection, got %#v", problems)
	}

	cfg.H3RequireClientCert = true
	if problems := cfg.validateBotDiagnostics(); containsSubstring(problems, "CHATBOTGO_H3_REQUIRE_CLIENT_CERT must be true") {
		t.Fatalf("require-client-cert should clear the validation, got %#v", problems)
	}
}

func containsSubstring(items []string, want string) bool {
	return slices.ContainsFunc(items, func(item string) bool {
		return len(item) >= len(want) && (item == want || contains(item, want))
	})
}

func contains(haystack, needle string) bool {
	for i := 0; i+len(needle) <= len(haystack); i++ {
		if haystack[i:i+len(needle)] == needle {
			return true
		}
	}

	return false
}
