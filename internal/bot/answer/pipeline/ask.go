package pipeline

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s Controller) HandleAsk(ctx context.Context, meta *types.MessageContext, promptText string) {
	timeout := s.Deps.StreamGenerationTimeout

	if s.Deps.WebSearchGrounder != nil && s.Deps.WebSearchGroundingTimeout > 0 {
		timeout += s.Deps.WebSearchGroundingTimeout
	}

	generator := generation.Engine{Deps: s.Deps}
	s.RunAnswerPipeline(ctx, meta, promptText, parse.CommandAsk, timeout,
		func(ctx context.Context, messages []ai.Message) (ai.CompletionResult, error) {
			return generator.GenerateAsk(ctx, meta, promptText, messages)
		})
}
