package vertexai

import (
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func observedUsage(usage cliproxy.TokenUsage, reported bool) analytics.Usage {
	return analytics.Usage{
		// Vertex의 후보 출력과 thinking은 별도 수치이므로 화면의 출력 합계에서만 합칩니다.
		// 서버 측 도구가 모델에 다시 넣은 내용(toolUsePromptTokenCount, agentic 영상 탐색 구간 등)은 입력 토큰으로 과금되므로 입력에 더합니다.
		Reported: reported, Input: int64(usage.InputTokens) + int64(usage.ToolUseInput), Output: int64(usage.OutputTokens) + int64(usage.ReasoningOutput),
		CachedInput: int64(usage.CachedInput), CacheWrite: int64(usage.CacheWrite), ReasoningOutput: int64(usage.ReasoningOutput),
	}
}
