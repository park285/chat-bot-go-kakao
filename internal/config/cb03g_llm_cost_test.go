package config

import (
	"slices"
	"strings"
	"testing"
	"time"
)

func TestCB03gWebSearchDisabledByDefault_c44c7add(t *testing.T) {
	t.Setenv("WEB_SEARCH_MODE", "")

	cfg := &Config{}
	applySharedWebSearchEnvConfig(cfg)

	if cfg.WebSearchMode != WebSearchModeDisabled {
		t.Fatalf("WebSearchMode = %q, want %q", cfg.WebSearchMode, WebSearchModeDisabled)
	}
}

func TestWebSearchModeValidationRejectsEnabledModesAndNegativeTimeout(t *testing.T) {
	t.Parallel()

	cfg := &Config{WebSearchConfig: WebSearchConfig{
		WebSearchMode: "direct", WebSearchResearchTimeout: -time.Second,
	}, GuardConfig: GuardConfig{GuardEnabled: true}}
	problems := cfg.validateWebSearch(nil)

	for _, want := range []string{
		"WEB_SEARCH_MODE must be disabled until trusted fetch is implemented",
		"WEB_SEARCH_RESEARCH_TIMEOUT must be >= 0",
	} {
		if !slices.Contains(problems, want) {
			t.Fatalf("validateWebSearch() = %v, missing %q", problems, want)
		}
	}
}

func TestWebSearchIsolatedRemainsDisabledWithoutTrustedFetch(t *testing.T) {
	t.Parallel()

	cfg := &Config{
		WebSearchConfig: WebSearchConfig{WebSearchMode: WebSearchModeIsolated},
		GuardConfig:     GuardConfig{GuardEnabled: false},
	}
	problems := cfg.validateWebSearch(nil)

	if !slices.Contains(problems, "WEB_SEARCH_MODE must be disabled until trusted fetch is implemented") {
		t.Fatalf("validateWebSearch() = %v", problems)
	}
}

func TestCB03gDefaultAllowedModelsExcludeExpensive_fa973fb7(t *testing.T) {
	t.Parallel()

	got := defaultSessionAllowedModels("")
	models := strings.Split(got, ",")

	expensive := []string{"gpt-5.5", "gpt-5.4", "gemini-3.1-pro-preview"}
	for _, exp := range expensive {
		if slices.Contains(models, exp) {
			t.Fatalf("default allowed models %v include expensive model %q; must require explicit opt-in", models, exp)
		}
	}

	if !slices.Contains(models, defaultModelMini) {
		t.Fatalf("default allowed models %v must include the low-cost mini model", models)
	}
}

func TestCB03gExpensiveDefaultModelStillAllowed_fa973fb7(t *testing.T) {
	t.Parallel()

	got := defaultSessionAllowedModels("gpt-5.5")
	models := strings.Split(got, ",")

	if !slices.Contains(models, "gpt-5.5") {
		t.Fatalf("configured default model must be in allowed set: %v", models)
	}
}
