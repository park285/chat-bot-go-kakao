package config

import (
	"slices"
	"testing"
)

func TestWebSearchNativeByDefault(t *testing.T) {
	t.Setenv("WEB_SEARCH_MODE", "")

	cfg := &Config{}
	if err := applyBotWebSearchEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotWebSearchEnvConfig() error = %v", err)
	}

	if cfg.WebSearchMode != WebSearchModeNative {
		t.Fatalf("WebSearchMode = %q, want %q", cfg.WebSearchMode, WebSearchModeNative)
	}
}

func TestSharedRuntimeDoesNotLoadBotWebSearchMode(t *testing.T) {
	t.Setenv("WEB_SEARCH_MODE", string(WebSearchModeDisabled))

	cfg := &Config{WebSearchMode: "memory-sentinel"}
	if err := applySharedRuntimeEnvConfig(cfg); err != nil {
		t.Fatalf("applySharedRuntimeEnvConfig() error = %v", err)
	}

	if cfg.WebSearchMode != "memory-sentinel" {
		t.Fatalf("shared WebSearchMode = %q, want untouched memory-sentinel", cfg.WebSearchMode)
	}
}

func TestBotWebSearchModeValidationRejectsUnknownMode(t *testing.T) {
	t.Parallel()

	cfg := &Config{WebSearchMode: "direct"}
	problems := cfg.validateBotWebSearch()

	want := "WEB_SEARCH_MODE must be disabled, native, or anthropic_messages"
	if !slices.Contains(problems, want) {
		t.Fatalf("validateBotWebSearch() = %v, missing %q", problems, want)
	}
}

func TestWebSearchNativeAndDisabledAreAccepted(t *testing.T) {
	t.Parallel()

	for _, mode := range []WebSearchMode{WebSearchModeNative, WebSearchModeDisabled} {
		cfg := &Config{WebSearchMode: mode}
		if problems := cfg.validateBotWebSearch(); len(problems) != 0 {
			t.Fatalf("validateBotWebSearch(%q) = %v", mode, problems)
		}
	}
}

func TestWebSearchSelectiveIsolatedIsRejected(t *testing.T) {
	t.Parallel()

	cfg := &Config{WebSearchMode: "selective_isolated"}
	problems := cfg.validateBotWebSearch()
	want := "WEB_SEARCH_MODE must be disabled, native, or anthropic_messages"

	if !slices.Contains(problems, want) {
		t.Fatalf("validateBotWebSearch() = %v, missing %q", problems, want)
	}
}
