package config

import (
	"slices"
	"strings"
	"testing"
)

func TestCB03gWebSearchDisabledByDefault_c44c7add(t *testing.T) {
	t.Setenv("WEB_SEARCH_ENABLED", "")

	cfg := &Config{}
	applySharedAdminEnvConfig(cfg)

	if cfg.WebSearchEnabled {
		t.Fatal("WebSearchEnabled = true by default; web search must be gated (CB-03g c44c7add)")
	}
}

func TestCB03gWebSearchEnabledViaEnv_c44c7add(t *testing.T) {
	t.Setenv("WEB_SEARCH_ENABLED", "true")

	cfg := &Config{}
	applySharedAdminEnvConfig(cfg)

	if !cfg.WebSearchEnabled {
		t.Fatal("WEB_SEARCH_ENABLED=true did not enable web search")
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
