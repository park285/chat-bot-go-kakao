package pipeline

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/finalization"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/progress"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// FinalizeAnswer는 pipeline 밖에서 이미 보낸 답변을 세션에 기록하고 성공 여부를 돌려준다.
// 실패 원인 로그와 metric은 writer가 남기며, 호출자는 false를 버리지 않고 자기 문맥으로 기록한다.
func (s Controller) FinalizeAnswer(ctx context.Context, meta *types.MessageContext, promptText, answerText string, usage cliproxy.TokenUsage, model string) bool {
	writer := finalization.New(s.Deps.Sessions, s.Deps.MetadataRepo, s.Deps.Metrics, s.Deps.Logger, s.Deps.SessionAppendTimeout)

	return writer.Finalize(ctx, meta, promptText, answerText, usage, model)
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
