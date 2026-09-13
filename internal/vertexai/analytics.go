package vertexai

import (
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func observedUsage(usage cliproxy.TokenUsage, reported bool) analytics.Usage {
	return analytics.Usage{
		// Vertex의 후보 출력과 thinking은 별도 수치이므로 화면의 출력 합계에서만 합칩니다.
		Reported: reported, Input: int64(usage.InputTokens), Output: int64(usage.OutputTokens) + int64(usage.ReasoningOutput),
		CachedInput: int64(usage.CachedInput), CacheWrite: int64(usage.CacheWrite), ReasoningOutput: int64(usage.ReasoningOutput),
	}
}
