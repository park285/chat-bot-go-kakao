package pipeline

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/finalization"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/progress"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func (s Controller) FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answerText string, usage cliproxy.TokenUsage, model string) {
	writer := finalization.New(s.Deps.Sessions, s.Deps.MetadataRepo, s.Deps.Metrics, s.Deps.Logger, s.Deps.SessionAppendTimeout)

	_ = writer.Finalize(ctx, meta, promptText, answerText, usage, model)
}

func (s Controller) RunWithProgressNotifiers(
	ctx context.Context,
	meta *types.MessageContext,
	generate func() (cliproxy.CompletionResult, error),
) (cliproxy.CompletionResult, error) {
	result, err := (progress.Notifier{Deps: s.Deps}).Run(ctx, meta, generate)
	if err != nil {
		return result, fmt.Errorf("run with progress notifiers: %w", err)
	}

	return result, nil
}

func (s Controller) RunStreamNotifiers(ctx context.Context, meta *types.MessageContext, doneCh <-chan struct{}) {
	(progress.Notifier{Deps: s.Deps}).RunStream(ctx, meta, doneCh)
}
