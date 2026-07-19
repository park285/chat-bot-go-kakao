package config

import (
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"
)

func TestWebSearchNativeByDefault(t *testing.T) {
	t.Setenv("WEB_SEARCH_MODE", "")

	cfg := &Config{}
	applyBotWebSearchEnvConfig(cfg)

	if cfg.WebSearchMode != WebSearchModeNative {
		t.Fatalf("WebSearchMode = %q, want %q", cfg.WebSearchMode, WebSearchModeNative)
	}
}

func TestSharedRuntimeDoesNotLoadBotWebSearchMode(t *testing.T) {
	t.Setenv("WEB_SEARCH_MODE", WebSearchModeDisabled)

	cfg := &Config{WebSearchConfig: WebSearchConfig{WebSearchMode: "memory-sentinel"}}
	applySharedRuntimeEnvConfig(cfg)

	if cfg.WebSearchMode != "memory-sentinel" {
		t.Fatalf("shared WebSearchMode = %q, want untouched memory-sentinel", cfg.WebSearchMode)
	}
}

func TestWebSearchExampleContainsOnlyActiveRuntimeSetting(t *testing.T) {
	t.Parallel()

	raw, err := os.ReadFile(filepath.Join("..", "..", ".env.example"))
	if err != nil {
		t.Fatalf("read .env.example: %v", err)
	}

	content := string(raw)
	if !strings.Contains(content, "WEB_SEARCH_MODE=native") {
		t.Fatal(".env.example missing WEB_SEARCH_MODE=native")
	}

	for _, retired := range []string{"WEB_SEARCH_DECISION_TIMEOUT", "WEB_SEARCH_RESEARCH_TIMEOUT"} {
		if strings.Contains(content, retired) {
			t.Fatalf(".env.example still contains retired %s", retired)
		}
	}
}

func TestBotWebSearchModeValidationRejectsUnknownMode(t *testing.T) {
	t.Parallel()

	cfg := &Config{WebSearchConfig: WebSearchConfig{WebSearchMode: "direct"}}
	problems := cfg.validateBotWebSearch()

	want := "WEB_SEARCH_MODE must be disabled or native"
	if !slices.Contains(problems, want) {
		t.Fatalf("validateBotWebSearch() = %v, missing %q", problems, want)
	}
}

func TestWebSearchNativeAndDisabledAreAccepted(t *testing.T) {
	t.Parallel()

	for _, mode := range []string{WebSearchModeNative, WebSearchModeDisabled} {
		cfg := &Config{WebSearchConfig: WebSearchConfig{WebSearchMode: mode}}
		if problems := cfg.validateBotWebSearch(); len(problems) != 0 {
			t.Fatalf("validateBotWebSearch(%q) = %v", mode, problems)
		}
	}
}

func TestWebSearchSelectiveIsolatedIsRejected(t *testing.T) {
	t.Parallel()

	cfg := &Config{WebSearchConfig: WebSearchConfig{WebSearchMode: "selective_isolated"}}
	problems := cfg.validateBotWebSearch()
	want := "WEB_SEARCH_MODE must be disabled or native"

	if !slices.Contains(problems, want) {
		t.Fatalf("validateBotWebSearch() = %v, missing %q", problems, want)
	}
}

func TestMemoryValidationDoesNotOwnWebSearchMode(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitMemoryConfig()

	cfg.WebSearchMode = "memory-sentinel"

	if err := cfg.ValidateMemory(); err != nil {
		t.Fatalf("ValidateMemory() error = %v", err)
	}
}
