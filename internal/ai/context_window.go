package ai

import "strings"

const (
	// GPT-5.6 계열(gpt-5.6*)은 257,000 tokens로 고정한다. 아래 prefix 항목 하나가 이 계열의 유일한 판정이고,
	// AI_MODEL_CONTEXT_WINDOWS의 이 계열 override는 config 로드가 IsGPT56Family로 거절한다.
	contextWindowGPT56 = 257000
	gpt56ModelPrefix   = "gpt-5.6"
	// Claude 계열(claude-*)은 공급자가 1M을 지원해도 장기 대화 품질과 비용을 위해 300,000 tokens로 고정한다.
	// GPT-5.6과 같이 override 거절과 계열 판정은 IsClaudeFamily가 소유한다.
	contextWindowClaude  = 300000
	claudeModelPrefix    = "claude-"
	contextWindowGemini3 = 272000
	modelGeminiArgon     = "gemini-4-argon"
	modelGeminiCarbon    = "gemini-4-carbon"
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
	// Gemini 4는 공급자 최대 한도가 아니라 장기 대화 품질을 위한 압축 기준을 쓴다.
	modelGeminiArgon:      272000,
	modelGeminiCarbon:     272000,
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
	// 제공자의 입력 한도보다 일찍 압축해 장기 대화 품질을 유지한다.
	{prefix: "gemini-3.", window: contextWindowGemini3},
	{prefix: claudeModelPrefix, window: contextWindowClaude},
	{prefix: "deepseek-v4", window: 1000000},
}

// 압축 기준(knownContextWindows)을 공급자 입력 한도보다 작게 둔 모델만 담는다.
var knownInputTokenLimits = map[string]int{
	// Gemini models.get의 inputTokenLimit.
	modelGeminiArgon: 1048576,
	// 입력·출력(thinking 포함) 통합 1,048,576에서 스트리밍 한 구간의 최대 출력 65,536을 뺀다.
	modelGeminiCarbon: 1048576 - 65536,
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

// InputTokenLimit는 압축할 대화가 없어도 넘을 수 없는 model의 현재 입력 크기이며 모르면 0이다.
// 압축 기준이 공급자 입력 한도보다 작은 알려진 모델만 공급자 한도를 쓰고, 운영자 override와 그 밖의 모델은 Lookup의 window를 쓴다.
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

// IsGPT56Family는 context window가 고정된 gpt-5.6 계열 모델인지 알려 준다.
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

	// Claude 5.x는 thinking을 끌 수 없어 출력 예약을 reasoning 기준으로 잡는다.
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
