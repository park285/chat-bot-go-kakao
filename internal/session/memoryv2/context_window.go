package memoryv2

import "strings"

const (
	contextWindowGPT56   = 257000
	contextWindowGemini3 = 272000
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
	// Provider input limits are larger; this is an intentional application compaction
	// threshold chosen for sustained conversation quality.
	{prefix: "gemini-3.", window: contextWindowGemini3},
	{prefix: "claude-opus", window: 200000},
	{prefix: "claude-sonnet", window: 200000},
	{prefix: "deepseek-v4", window: 1000000},
}

// ContextWindowResolver는 부팅 시 1회 파싱·검증된 모델별 override와 fallback을 담아
// turn마다 재파싱 없이 context window를 결정한다.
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

	if isGPT56Family(normalized) {
		return contextWindowGPT56, ContextWindowSourceKnown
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

func (r ContextWindowResolver) fallbackWindow() int {
	if r.fallback <= 0 {
		return 0
	}

	return r.fallback
}

func isGPT56Family(model string) bool {
	return strings.HasPrefix(strings.ToLower(strings.TrimSpace(model)), "gpt-5.6")
}
