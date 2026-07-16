package config

import (
	"slices"
	"testing"
	"time"
)

func TestCB03gWebSearchDisabledByDefault_c44c7add(t *testing.T) {
	t.Setenv("WEB_SEARCH_MODE", "")
	t.Setenv("WEB_SEARCH_DECISION_TIMEOUT", "")
	t.Setenv("WEB_SEARCH_RESEARCH_TIMEOUT", "")

	cfg := &Config{}
	applySharedWebSearchEnvConfig(cfg)

	if cfg.WebSearchMode != WebSearchModeDisabled {
		t.Fatalf("WebSearchMode = %q, want %q", cfg.WebSearchMode, WebSearchModeDisabled)
	}

	if cfg.WebSearchDecisionTimeout != 3*time.Second || cfg.WebSearchResearchTimeout != 15*time.Second {
		t.Fatalf("web search timeouts = %v/%v", cfg.WebSearchDecisionTimeout, cfg.WebSearchResearchTimeout)
	}
}

func TestWebSearchModeValidationRejectsUnknownModeAndNegativeTimeouts(t *testing.T) {
	t.Parallel()

	cfg := &Config{WebSearchConfig: WebSearchConfig{
		WebSearchMode: "direct", WebSearchDecisionTimeout: -time.Second, WebSearchResearchTimeout: -time.Second,
	}}
	problems := cfg.validateWebSearch(nil)

	for _, want := range []string{
		"WEB_SEARCH_MODE must be disabled or selective_isolated",
		"WEB_SEARCH_DECISION_TIMEOUT must be >= 0",
		"WEB_SEARCH_RESEARCH_TIMEOUT must be >= 0",
	} {
		if !slices.Contains(problems, want) {
			t.Fatalf("validateWebSearch() = %v, missing %q", problems, want)
		}
	}
}

func TestWebSearchSelectiveIsolatedIsAccepted(t *testing.T) {
	t.Parallel()

	cfg := &Config{WebSearchConfig: WebSearchConfig{
		WebSearchMode:            WebSearchModeSelectiveIsolated,
		WebSearchDecisionTimeout: 3 * time.Second,
		WebSearchResearchTimeout: 15 * time.Second,
	}}
	if problems := cfg.validateWebSearch(nil); len(problems) != 0 {
		t.Fatalf("validateWebSearch() = %v", problems)
	}
}
