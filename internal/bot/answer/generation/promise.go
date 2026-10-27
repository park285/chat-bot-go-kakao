package generation

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"regexp"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contextmessages"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

var ErrPromiseOnlyAnswer = errors.New("generated answer contains only a future-action promise")

const promiseCorrectionInstruction = "이전 출력은 미래 행동 약속뿐이어서 사용할 수 없습니다. 제공된 컨텍스트만 사용해 지금 이 응답 안에서 완결된 답변을 작성하세요. 검색 도구를 호출하거나 나중에 확인하겠다고 약속하지 마세요."

var promiseOnlyPatterns = []*regexp.Regexp{
	regexp.MustCompile(`(?i)^\s*(?:관련\s*)?(?:출처를\s*)?(?:먼저\s*)?(?:찾아|검색|확인)(?:해|하여)?\s*(?:볼게요|보겠습니다|하겠습니다|할게요|드리겠습니다)[.!…\s]*$`),
	regexp.MustCompile(`(?i)^\s*(?:제가\s*)?(?:먼저\s*)?(?:찾아|검색|확인)\s*보도록\s*하겠습니다[.!…\s]*$`),
	regexp.MustCompile(`(?i)^\s*(?:i(?:'|’)ll|i will|let me)\s+(?:look it up|search|check|verify)(?:\s+(?:first|for you))?[.!…\s]*$`),
}

func PromiseOnly(raw string) bool {
	text := strings.TrimSpace(extractAnswerBody(raw))
	if text == "" || utf8.RuneCountInString(text) > 180 || strings.Contains(text, "\n\n") {
		return false
	}

	for _, pattern := range promiseOnlyPatterns {
		if pattern.MatchString(text) {
			return true
		}
	}

	return false
}

func extractAnswerBody(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if !strings.HasPrefix(trimmed, "{") {
		return trimmed
	}

	var payload struct {
		AnswerBody string `json:"answer_body"`
	}

	if err := jsonv2.Unmarshal([]byte(trimmed), &payload); err == nil && strings.TrimSpace(payload.AnswerBody) != "" {
		return payload.AnswerBody
	}

	return trimmed
}

// CorrectPromiseOnly는 미래 약속뿐인 답변에 교정 지시를 덧붙여 생성을 한 번 더 호출한다. web search·영상 요청은
// 교정하지 않는다. 교정에 성공하면 두 호출의 사용량을 합산한 결과와 마지막으로 보낸 요청을 돌려준다.
func (e Engine) CorrectPromiseOnly(
	ctx context.Context,
	req *ai.CompletionRequest,
	answer ai.CompletionResult,
) (ai.CompletionResult, *ai.CompletionRequest, error) {
	if !PromiseOnly(answer.Text) {
		return answer, req, nil
	}

	if req != nil && (req.AllowWebSearch || len(req.InputVideoURLs) > 0) {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{Status: answermetrics.PromiseCorrectionStatusUnavailable})

		return ai.CompletionResult{}, nil, ErrPromiseOnlyAnswer
	}

	if req == nil || e.Deps.Generator == nil {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{Status: answermetrics.PromiseCorrectionStatusUnavailable})

		return ai.CompletionResult{}, nil, ErrPromiseOnlyAnswer
	}

	corrective := ai.Message{
		Role:    ai.MessageRoleDeveloper,
		Content: promiseCorrectionInstruction,
	}
	correctedReq := *req

	correctedReq.Messages = contextmessages.Insert(req.Messages, corrective)
	correctedReq.AllowWebSearch = false

	correctedProtection, err := bottypes.NewGenerationProtection(correctedReq.Messages)
	if err != nil {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{Status: answermetrics.PromiseCorrectionStatusUnavailable})

		return ai.CompletionResult{}, nil, fmt.Errorf("protect corrective answer request: %w", err)
	}

	startedAt := time.Now()
	corrected, err := e.Deps.Generator.Complete(ctx, &correctedReq)
	duration := time.Since(startedAt)

	if err != nil {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{
			Status: answermetrics.PromiseCorrectionStatusCallError, Called: true, Duration: duration,
		})

		return ai.CompletionResult{}, nil, fmt.Errorf("correct promise-only answer: %w", err)
	}

	if validationErr := correctedProtection.Validate(corrected.Text); validationErr != nil {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{
			Status: answermetrics.PromiseCorrectionStatusStillPromise, Called: true, Duration: duration,
		})

		return ai.CompletionResult{}, nil, fmt.Errorf("validate corrective answer: %w", validationErr)
	}

	if PromiseOnly(corrected.Text) {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{
			Status: answermetrics.PromiseCorrectionStatusStillPromise, Called: true, Duration: duration,
		})

		return ai.CompletionResult{}, nil, ErrPromiseOnlyAnswer
	}

	e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{
		Status: answermetrics.PromiseCorrectionStatusSuccess, Called: true, Duration: duration,
	})

	// 첫 호출도 과금됐으므로 staged usage와 일일 사용량에 두 호출을 함께 남긴다.
	corrected.Usage = answer.Usage.Plus(corrected.Usage)

	return corrected, &correctedReq, nil
}

func (e Engine) observePromiseCorrection(observation answermetrics.PromiseCorrectionObservation) {
	if metrics, ok := e.Deps.Metrics.(contracts.PromiseCorrectionMetrics); ok {
		metrics.ObservePromiseCorrection(observation)
	}
}
