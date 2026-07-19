package memoryv2

import (
	"os"
	"strconv"
	"strings"
)

const (
	DefaultContextWindow = 32000
	contextWindowGPT56   = 257000
	modelGPT54           = "gpt-5.4"
	modelGPT55           = "gpt-5.5"
)

type ContextWindowSource string

const (
	ContextWindowSourceKnown    ContextWindowSource = "known"
	ContextWindowSourceOverride ContextWindowSource = "override"
	ContextWindowSourceFallback ContextWindowSource = "fallback"
)

var knownContextWindows = map[string]int{
	"gpt-5.1-codex-max":   272000,
	"gpt-5.1-codex-mini":  272000,
	"gpt-5.2":             272000,
	"gpt-5.2-codex":       272000,
	"gpt-5.3":             272000,
	"gpt-5.3-codex":       272000,
	"gpt-5.3-codex-spark": 272000,
	modelGPT55:            272000,
	modelGPT54:            272000,
	"gpt-5.4-mini":        272000,
	"gpt-5.4-nano":        272000,
	"gpt-5.6-sol":         contextWindowGPT56,
	"gpt-5.6-terra":       contextWindowGPT56,
	"gpt-5.6-luna":        contextWindowGPT56,
}

var knownContextWindowPrefixes = []struct {
	prefix string
	window int
}{
	{prefix: "gpt-5.6", window: contextWindowGPT56},
	{prefix: "gpt-5.3", window: 272000},
	{prefix: modelGPT55, window: 272000},
	{prefix: "gpt-5.4", window: 272000},
	{prefix: "gpt-5.2", window: 272000},
	{prefix: "gpt-5.1", window: 272000},
	{prefix: "gemini-claude-opus-", window: 200000},
	{prefix: "gemini-claude-sonnet-", window: 200000},
	{prefix: "claude-opus", window: 200000},
	{prefix: "claude-sonnet", window: 200000},
}

func LookupContextWindow(model string) (int, ContextWindowSource) {
	normalized := strings.ToLower(strings.TrimSpace(model))
	if normalized == "" {
		return contextWindowFallback(), ContextWindowSourceFallback
	}

	if isGPT56Family(normalized) {
		return contextWindowGPT56, ContextWindowSourceKnown
	}

	if window, ok := contextWindowOverrides()[normalized]; ok {
		return window, ContextWindowSourceOverride
	}

	if window, ok := knownContextWindows[normalized]; ok {
		return window, ContextWindowSourceKnown
	}

	for _, candidate := range knownContextWindowPrefixes {
		if strings.HasPrefix(normalized, candidate.prefix) {
			return candidate.window, ContextWindowSourceKnown
		}
	}

	return contextWindowFallback(), ContextWindowSourceFallback
}

func isGPT56Family(model string) bool {
	return strings.HasPrefix(strings.ToLower(strings.TrimSpace(model)), "gpt-5.6")
}

func contextWindowOverrides() map[string]int {
	raw := strings.TrimSpace(os.Getenv("CLIPROXY_MODEL_CONTEXT_WINDOWS"))
	if raw == "" {
		return nil
	}

	overrides := make(map[string]int)

	for entry := range strings.SplitSeq(raw, ",") {
		key, value, ok := strings.Cut(strings.TrimSpace(entry), "=")
		if !ok {
			continue
		}

		window, err := strconv.Atoi(strings.TrimSpace(value))
		if err != nil || window <= 0 {
			continue
		}

		normalizedKey := strings.ToLower(strings.TrimSpace(key))
		if normalizedKey == "" {
			continue
		}

		overrides[normalizedKey] = window
	}

	return overrides
}

func contextWindowFallback() int {
	raw := strings.TrimSpace(os.Getenv("CLIPROXY_MODEL_CONTEXT_WINDOW_FALLBACK"))
	if raw == "" {
		return DefaultContextWindow
	}

	window, err := strconv.Atoi(raw)
	if err != nil || window <= 0 {
		return DefaultContextWindow
	}

	return window
}
