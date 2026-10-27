package generation

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func ValidateLateOutput(
	protection types.GenerationProtection,
	text string,
	responseFormat *ai.ResponseFormat,
) error {
	if responseFormat != nil && responseFormat.Strict {
		return nil
	}

	if err := protection.Validate(text); err != nil {
		return fmt.Errorf("validate late ask output: %w", err)
	}

	return nil
}

func (e Engine) Complete(
	ctx context.Context,
	meta *types.MessageContext,
	req *ai.CompletionRequest,
	protection types.GenerationProtection,
) (ai.CompletionResult, error) {
	answer, err := e.Deps.Generator.Complete(ctx, req)
	if err != nil {
		return answer, fmt.Errorf("complete answer: %w", err)
	}

	if validationErr := ValidateLateOutput(protection, answer.Text, req.ResponseFormat); validationErr != nil {
		return answer, fmt.Errorf("validate raw answer: %w", validationErr)
	}

	corrected, sentReq, err := e.CorrectPromiseOnly(ctx, req, answer)
	if err != nil {
		return answer, fmt.Errorf("ensure complete answer: %w", err)
	}

	answer = corrected

	// 교정 호출이 있었으면 실제로 마지막에 보낸 교정 요청으로 입력 토큰을 센다.
	e.fillMissingInputTokens(ctx, meta, parse.CommandAsk, sentReq, &answer)

	return answer, nil
}
