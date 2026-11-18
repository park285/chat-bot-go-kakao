package openaicompat

import (
	"errors"
	"strconv"
	"strings"

	"github.com/openai/openai-go/v3/responses"
	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func validateResponsesPreset(apiKey, defaultModel string, p provider) error {
	if p != providerOpenAIResponses {
		return nil
	}

	if defaultModel == "" {
		return errors.New("responses model is empty")
	}

	if apiKey == "" {
		return errors.New("responses api key is empty")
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
