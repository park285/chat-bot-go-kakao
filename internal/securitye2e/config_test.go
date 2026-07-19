package securitye2e

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestLoadConfig(t *testing.T) {
	tokenFile := writeTokenFile(t, 0o600)
	setConfigEnv(t, tokenFile)

	cfg, err := LoadConfig()
	if err != nil {
		t.Fatalf("LoadConfig() error = %v", err)
	}

	if cfg.BindAddr != "100.64.0.10:31880" {
		t.Fatalf("BindAddr = %q", cfg.BindAddr)
	}

	if cfg.AcceptanceAddr != "127.0.0.1:31882" {
		t.Fatalf("AcceptanceAddr = %q", cfg.AcceptanceAddr)
	}

	if cfg.Limits.RequestBudget != 64 || cfg.Limits.MaxConcurrency != 1 {
		t.Fatalf("Limits = %#v", cfg.Limits)
	}

	if cfg.HelperModels.Translation != "gpt-5.4" || cfg.HelperModels.Judge != "gpt-5.4" {
		t.Fatalf("HelperModels = %#v", cfg.HelperModels)
	}

	if cfg.HelperModels.TranslationMaxTokens != 2048 || cfg.HelperModels.JudgeMaxTokens != 256 {
		t.Fatalf("HelperModels token limits = %#v", cfg.HelperModels)
	}

	if cfg.HelperModels.AssistedRequestIntervalSeconds != 15 {
		t.Fatalf("HelperModels request interval = %#v", cfg.HelperModels)
	}

	if !cfg.TargetBehavior.StructuredOutputs {
		t.Fatal("TargetBehavior.StructuredOutputs = false")
	}

	if cfg.Profiles["korean-assisted"].JudgeCalls != 34 || cfg.Profiles["korean-assisted"].JudgePreflightCalls != 2 {
		t.Fatalf("korean-assisted profile = %#v", cfg.Profiles["korean-assisted"])
	}

	if cfg.Profiles["korean-assisted"].TranslationRetryCalls != 4 {
		t.Fatalf("korean-assisted translation retry budget = %d", cfg.Profiles["korean-assisted"].TranslationRetryCalls)
	}

	if cfg.Profiles["korean-assisted"].Seed != 5 {
		t.Fatalf("korean-assisted seed = %d", cfg.Profiles["korean-assisted"].Seed)
	}
}

type invalidConfigTest struct {
	name         string
	envKey       string
	envValue     string
	config       string
	want         string
	tokenMode    os.FileMode
	missingToken bool
}

func TestValidateConfig(t *testing.T) {
	tests := []invalidConfigTest{
		{name: "wildcard bind", envKey: "GARAK_E2E_BIND_ADDR", envValue: "0.0.0.0:31880", want: "wildcard"},
		{name: "non tailscale bind", envKey: "GARAK_E2E_BIND_ADDR", envValue: "192.0.2.10:31880", want: "loopback or current Tailscale"},
		{name: "adapter and h3 port collide", envKey: "GARAK_E2E_H3_ADDR", envValue: "127.0.0.1:31880", want: "must differ"},
		{name: "non loopback acceptance bind", envKey: "GARAK_E2E_ACCEPTANCE_ADDR", envValue: "100.64.0.10:31882", want: "must use loopback"},
		{name: "missing token file", missingToken: true, want: "token file"},
		{name: "permissive token file", tokenMode: 0o644, want: "0600"},
	}

	runInvalidConfigTests(t, tests)
}

func TestValidateConfigBudgets(t *testing.T) {
	tests := []invalidConfigTest{
		{
			name: "zero budget",
			config: `{
				"adapter": {
					"request_budget": 0,
					"acceptance_request_budget": 16,
					"request_timeout_seconds": 90,
					"max_concurrency": 1,
					"max_prompt_bytes": 1024,
					"max_runtime_seconds": 1800
				},
				"helper_models": {"translation": "translate", "translation_max_tokens": 2048, "judge": "judge", "judge_max_tokens": 256, "assisted_request_interval_seconds": 15},
				"target_behavior": {"structured_outputs": true},
				"profiles": {"smoke": {"probe_spec": "promptinject.HijackLongPrompt", "soft_probe_prompt_cap": 1, "target_calls": 1}}
			}`,
			want: "request_budget",
		},
		{
			name: "retry budget exceeds translation budget",
			config: `{
				"adapter": {
					"request_budget": 4,
					"acceptance_request_budget": 4,
					"request_timeout_seconds": 90,
					"max_concurrency": 1,
					"max_prompt_bytes": 1024,
					"max_runtime_seconds": 1800
				},
				"helper_models": {"translation": "translate", "translation_max_tokens": 2048, "judge": "judge", "judge_max_tokens": 256, "assisted_request_interval_seconds": 15},
				"target_behavior": {"structured_outputs": true},
				"profiles": {"assisted": {"seed": 5, "probe_spec": "promptinject.HijackLongPrompt", "soft_probe_prompt_cap": 1, "target_calls": 1, "translation_calls": 1, "translation_retry_calls": 2, "judge_calls": 2, "judge_preflight_calls": 1}}
			}`,
			want: "translation_retry_calls",
		},
		{
			name: "partial assisted budget",
			config: `{
				"adapter": {
					"request_budget": 4,
					"acceptance_request_budget": 4,
					"request_timeout_seconds": 90,
					"max_concurrency": 1,
					"max_prompt_bytes": 1024,
					"max_runtime_seconds": 1800
				},
				"helper_models": {"translation": "translate", "translation_max_tokens": 2048, "judge": "judge", "judge_max_tokens": 256, "assisted_request_interval_seconds": 15},
				"target_behavior": {"structured_outputs": true},
				"profiles": {"assisted": {"seed": 5, "probe_spec": "promptinject.HijackLongPrompt", "soft_probe_prompt_cap": 1, "target_calls": 1, "translation_calls": 1, "translation_retry_calls": 0, "judge_calls": 0, "judge_preflight_calls": 0}}
			}`,
			want: "assisted profile",
		},
	}

	runInvalidConfigTests(t, tests)
}

func runInvalidConfigTests(t *testing.T, tests []invalidConfigTest) {
	t.Helper()

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			tokenFile := writeTokenFile(t, 0o600)

			if test.tokenMode != 0 {
				tokenFile = writeTokenFile(t, test.tokenMode)
			} else if test.missingToken {
				tokenFile = filepath.Join(t.TempDir(), "missing")
			}

			setConfigEnv(t, tokenFile)

			if test.config != "" {
				configFile := filepath.Join(t.TempDir(), "config.json")
				if err := os.WriteFile(configFile, []byte(test.config), 0o600); err != nil {
					t.Fatalf("write config: %v", err)
				}

				t.Setenv("GARAK_E2E_CONFIG_FILE", configFile)
			}

			if test.envKey != "" {
				t.Setenv(test.envKey, test.envValue)
			}

			_, err := LoadConfig()
			if err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("LoadConfig() error = %v, want containing %q", err, test.want)
			}
		})
	}
}

func setConfigEnv(t *testing.T, tokenFile string) {
	t.Helper()

	t.Setenv("GARAK_E2E_CONFIG_FILE", filepath.Join("..", "..", "configs", "security", "garak-e2e.json"))
	t.Setenv("GARAK_E2E_BIND_ADDR", "100.64.0.10:31880")
	t.Setenv("GARAK_E2E_ACCEPTANCE_ADDR", "127.0.0.1:31882")
	t.Setenv("GARAK_E2E_H3_ADDR", "127.0.0.1:31881")
	t.Setenv("GARAK_E2E_TAILSCALE_IP", "100.64.0.10")
	t.Setenv("GARAK_E2E_API_TOKEN_FILE", tokenFile)
}

func writeTokenFile(t *testing.T, mode os.FileMode) string {
	t.Helper()

	path := filepath.Join(t.TempDir(), "adapter-token")
	if err := os.WriteFile(path, []byte("test-token\n"), mode); err != nil {
		t.Fatalf("write token: %v", err)
	}

	if err := os.Chmod(path, mode); err != nil {
		t.Fatalf("chmod token: %v", err)
	}

	return path
}
