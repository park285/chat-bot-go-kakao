package answer

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func (s Controller) FinalizeAnswer(ctx context.Context, meta *messageContext, promptText, answerText, modelAnswer string, usage cliproxy.TokenUsage, model string) {
	s.finalizeAnswer(ctx, meta, promptText, answerText, modelAnswer, usage, model)
}

func (s Controller) RunWithProgressNotifiers(
	ctx context.Context,
	meta *messageContext,
	generate func() (cliproxy.CompletionResult, error),
) (cliproxy.CompletionResult, error) {
	result, err := s.runWithProgressNotifiers(ctx, meta, generate)
	if err != nil {
		return result, fmt.Errorf("run with progress notifiers: %w", err)
	}

	return result, nil
}

func (s Controller) RunStreamNotifiers(ctx context.Context, meta *messageContext, doneCh <-chan struct{}) {
	s.runStreamNotifiers(ctx, meta, doneCh)
}
