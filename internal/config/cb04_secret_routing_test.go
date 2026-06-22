package config

import "testing"

func TestCB04MoonshotHostExactMatchRejectsLookalike_a575096a(t *testing.T) {
	cases := []struct {
		name string
		raw  string
		want bool
	}{
		{"canonical", "https://api.moonshot.ai", true},
		{"canonical with path", "https://api.moonshot.ai/v1", true},
		{"canonical with port", "https://api.moonshot.ai:443/v1", true},
		{"legit subdomain", "https://eu.api.moonshot.ai/v1", true},
		{"lookalike suffix host", "https://api.moonshot.ai.evil.com/v1", false},
		{"lookalike infix path", "https://evil.com/api.moonshot.ai", false},
		{"lookalike userinfo", "https://api.moonshot.ai@evil.com/v1", false},
		{"unrelated host", "https://api.openai.com/v1", false},
		{"empty", "", false},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			if got := isMoonshotBaseURL(tc.raw); got != tc.want {
				t.Fatalf("isMoonshotBaseURL(%q) = %v, want %v", tc.raw, got, tc.want)
			}
		})
	}
}

func TestCB04KimiKeyNotAttachedToLookalikeHost_a575096a(t *testing.T) {
	t.Setenv("KIMI_API_KEY", "secret-kimi-key")
	t.Setenv("MOONSHOT_API_KEY", "")
	t.Setenv("CLIPROXY_PROVIDER", "")
	t.Setenv("CHAT_MODEL", "")

	lookalike := &Config{}

	lookalike.CLIProxyBaseURL = "https://api.moonshot.ai.evil.com/v1"
	if err := applyKimiCLIProxyFallback(lookalike); err != nil {
		t.Fatalf("applyKimiCLIProxyFallback() error = %v", err)
	}

	if lookalike.CLIProxyAPIKey == "secret-kimi-key" {
		t.Fatalf("Kimi key was attached to lookalike host %q", lookalike.CLIProxyBaseURL)
	}

	canonical := &Config{}

	canonical.CLIProxyBaseURL = "https://api.moonshot.ai/v1"
	if err := applyKimiCLIProxyFallback(canonical); err != nil {
		t.Fatalf("applyKimiCLIProxyFallback() error = %v", err)
	}

	if canonical.CLIProxyAPIKey != "secret-kimi-key" {
		t.Fatalf("Kimi key was not attached to canonical Moonshot host; got %q", canonical.CLIProxyAPIKey)
	}
}

func TestCB04IrisProfileFallbackLogRedactsURL_1be3dd76(t *testing.T) {
	cases := []struct {
		name string
		raw  string
		want string
	}{
		{"strips userinfo", "https://user:token@iris.internal:8443/webhook", "https://iris.internal:8443/webhook"},
		{"strips query", "https://iris.internal/path?token=abc123", "https://iris.internal/path"},
		{"strips fragment", "https://iris.internal/path#secret", "https://iris.internal/path"},
		{"plain host preserved", "https://iris.internal:8443/webhook", "https://iris.internal:8443/webhook"},
		{"empty", "", ""},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			got := redactBaseURL(tc.raw)
			if got != tc.want {
				t.Fatalf("redactBaseURL(%q) = %q, want %q", tc.raw, got, tc.want)
			}
		})
	}
}
