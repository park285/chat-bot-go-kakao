package answer

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func validateLateOutput(
	protection prompt.GenerationProtection,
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

// CompletionSteps는 생성 직후 적용할 후처리 단계다. 이미지 분석은 지금까지 어느 단계도 거치지 않았고,
// 단계별 적용 여부는 ledger 입력 토큰과 추가 LLM 호출을 바꾸므로 별도로 결정한다.
type CompletionSteps struct {
	ValidateLateOutput bool
	CorrectPromiseOnly bool
	FillInputTokens    bool
}

// Complete는 답변 생성 호출과 steps가 켠 후처리를 순서대로 수행하는 유일한 생성 완료 경로다.
func (e GenerationEngine) Complete(
	ctx context.Context,
	meta *types.MessageContext,
	commandKind parse.CommandKind,
	req *ai.CompletionRequest,
	protection prompt.GenerationProtection,
	steps CompletionSteps,
) (ai.CompletionResult, error) {
	answer, err := e.Deps.Generator.Complete(ctx, req)
	if err != nil {
		return answer, fmt.Errorf("complete answer: %w", err)
	}

	if steps.ValidateLateOutput {
		if validationErr := validateLateOutput(protection, answer.Text, req.ResponseFormat); validationErr != nil {
			return answer, fmt.Errorf("validate raw answer: %w", validationErr)
		}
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
		// 교정 호출이 있었으면 실제로 마지막에 보낸 교정 요청으로 입력 토큰을 센다.
		e.fillMissingInputTokens(ctx, meta, commandKind, sentReq, &answer)
	}

	return answer, nil
}
