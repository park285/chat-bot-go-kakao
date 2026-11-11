package answer

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// 단계별 적용 여부는 ledger 입력 토큰과 추가 LLM 호출 수를 바꾼다.
// 질문 답변은 생성자가 강제한 strict structured output이라 생성 원문의 출력 보호 검사는 최종 출력 검증이 맡는다.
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
		// 교정 호출이 있었으면 실제로 마지막에 보낸 교정 요청으로 입력 토큰을 센다.
		e.fillMissingInputTokens(ctx, meta, commandKind, sentReq, &answer)
	}

	return answer, nil
}
