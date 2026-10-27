package openaicompat

import (
	"errors"
	"strconv"
	"strings"

	"github.com/openai/openai-go/v3/responses"
	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

// validateResponsesPreset은 Responses provider가 요청을 보낼 수 있는지 기동 시점에 검사한다.
// 요청 경로는 openaipreset.Client를 쓰지 않으므로 client를 만들지 않고 openaipreset.New가 거부하던
// 조건(model, api key 순서)만 확인한다. 오류 문구는 기동 실패 로그 검색어라 예전 문구를 그대로 쓴다.
func validateResponsesPreset(apiKey, defaultModel string, p provider) error {
	if p != providerOpenAIResponses {
		return nil
	}

	if defaultModel == "" {
		return errors.New("create responses preset client: openaipreset: model is empty")
	}

	if apiKey == "" {
		return errors.New("create responses preset client: open AI compatible JSON generator: llm: openai-compatible api key is empty")
	}

	return nil
}

func countCompletedWebSearchCalls(items []responses.ResponseOutputItemUnion) int {
	count := 0

	for i := range items {
		if items[i].Type == "web_search_call" && items[i].Status == responseStatusCompleted {
			count++
		}
	}

	return count
}

// Explicit prompt cache는 GPT-5.6에서 도입되어 이후 세대에도 유지된다. 버전 prefix 고정
// 비교로 두면 모델명을 5.7/6으로 올리는 순간 게이트가 조용히 꺼져 implicit 1.25x 재기록으로 회귀한다.
func modelSupportsExplicitPromptCache(model string) bool {
	rest, ok := strings.CutPrefix(strings.ToLower(strings.TrimSpace(model)), "gpt-")
	if !ok {
		return false
	}

	version, _, _ := strings.Cut(rest, "-")

	majorText, minorText, _ := strings.Cut(version, ".")

	minorText, _, _ = strings.Cut(minorText, ".")

	major, err := strconv.Atoi(majorText)
	if err != nil {
		return false
	}

	minor := 0

	if minorText != "" {
		if minor, err = strconv.Atoi(minorText); err != nil {
			return false
		}
	}

	return major > 5 || (major == 5 && minor >= 6)
}

func tokenUsageFromPreset(usage sharedllm.Usage) ai.TokenUsage {
	return ai.TokenUsage{
		InputTokens:     usage.InputTokens,
		OutputTokens:    usage.OutputTokens,
		TotalTokens:     usage.TotalTokens,
		CachedInput:     usage.CachedInputTokens,
		CacheWrite:      usage.CacheWriteTokens,
		ReasoningOutput: usage.ReasoningOutputTokens,
	}
}
