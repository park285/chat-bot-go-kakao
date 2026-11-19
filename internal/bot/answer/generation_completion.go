package answer

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type CompletionSteps struct {
	CorrectPromiseOnly bool
	FillInputTokens    bool
}

func (e GenerationEngine) Complete(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	req *ai.CompletionRequest,
	steps CompletionSteps,
) (ai.CompletionResult, error) {
	answer, err := e.Deps.Generator.Complete(ctx, req)
	if err != nil {
		return answer, fmt.Errorf("complete answer: %w", err)
	}

	sentReq := req

	if steps.CorrectPromiseOnly {
		corrected, correctedReq, err := e.correctPromiseOnly(ctx, req, answer)
		if err != nil {
			return answer, fmt.Errorf("ensure complete answer: %w", err)
		}

		answer, sentReq = corrected, correctedReq
	}

	if steps.FillInputTokens {
		e.fillMissingInputTokens(ctx, meta, commandKind, sentReq, &answer)
	}

	return answer, nil
}
