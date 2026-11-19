package ai

import "strings"

const (
	contextWindowGPT56   = 257000
	gpt56ModelPrefix     = "gpt-5.6"
	contextWindowClaude  = 300000
	claudeModelPrefix    = "claude-"
	contextWindowGemini3 = 272000
	modelGeminiArgon     = "gemini-4-argon"
	modelGeminiCarbon    = "gemini-4-carbon"
	modelGeminiNeon      = "gemini-4-neon"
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
	modelGeminiArgon:      272000,
	modelGeminiCarbon:     272000,
	modelGeminiNeon:       272000,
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
}

var knownContextWindowPrefixes = []struct {
	prefix string
	window int
}{
	{prefix: gpt56ModelPrefix, window: contextWindowGPT56},
	{prefix: "gpt-5.3", window: 272000},
	{prefix: modelGPT55, window: 272000},
	{prefix: "gpt-5.4", window: 272000},
	{prefix: "gpt-5.2", window: 272000},
	{prefix: "gpt-5.1", window: 272000},
	{prefix: "gemini-claude-opus-", window: 200000},
	{prefix: "gemini-claude-sonnet-", window: 200000},
	{prefix: "gemini-3.", window: contextWindowGemini3},
	{prefix: claudeModelPrefix, window: contextWindowClaude},
	{prefix: "deepseek-v4", window: 1000000},
}

var knownInputTokenLimits = map[string]int{
	modelGeminiArgon:  1048576,
	modelGeminiCarbon: 1048576 - 65536,
	modelGeminiNeon:   1048576 - 65536,
}

type ContextWindowResolver struct {
	overrides map[string]int
	fallback  int
}

func NewContextWindowResolver(overrides map[string]int, fallback int) ContextWindowResolver {
	normalized := make(map[string]int, len(overrides))

	for key, window := range overrides {
		normalized[strings.ToLower(strings.TrimSpace(key))] = window
	}

	return ContextWindowResolver{overrides: normalized, fallback: fallback}
}

func (r ContextWindowResolver) Lookup(model string) (int, ContextWindowSource) {
	normalized := strings.ToLower(strings.TrimSpace(model))
	if normalized == "" {
		return r.fallbackWindow(), ContextWindowSourceFallback
	}

	if window, ok := r.overrides[normalized]; ok {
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

	return r.fallbackWindow(), ContextWindowSourceFallback
}

func (r ContextWindowResolver) InputTokenLimit(model string) int {
	window, source := r.Lookup(model)
	if source != ContextWindowSourceKnown {
		return window
	}

	if limit, ok := knownInputTokenLimits[strings.ToLower(strings.TrimSpace(model))]; ok {
		return limit
	}

	return window
}

func (r ContextWindowResolver) fallbackWindow() int {
	if r.fallback <= 0 {
		return 0
	}

	return r.fallback
}

func IsGPT56Family(model string) bool {
	return strings.HasPrefix(strings.ToLower(strings.TrimSpace(model)), gpt56ModelPrefix)
}

func IsClaudeFamily(model string) bool {
	return strings.HasPrefix(strings.ToLower(strings.TrimSpace(model)), claudeModelPrefix)
}

func ModelUsesReasoningBudget(model string) bool {
	normalized := strings.ToLower(strings.TrimSpace(model))
	if normalized == "" {
		return false
	}

	if IsGPT56Family(normalized) || IsClaudeFamily(normalized) {
		return true
	}

	for _, hint := range []string{"thinking", "reasoning", "codex"} {
		if strings.Contains(normalized, hint) {
			return true
		}
	}

	return false
}
