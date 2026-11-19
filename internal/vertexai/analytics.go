package vertexai

import (
	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func observedUsage(usage ai.TokenUsage, reported bool) analytics.Usage {
	return analytics.Usage{
		Reported: reported, Input: int64(usage.InputTokens) + int64(usage.ToolUseInput), Output: int64(usage.OutputTokens) + int64(usage.ReasoningOutput),
		CachedInput: int64(usage.CachedInput), CacheWrite: int64(usage.CacheWrite), ReasoningOutput: int64(usage.ReasoningOutput),
	}
}
