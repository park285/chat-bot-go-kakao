package generation

import (
	"context"
	"errors"
	"fmt"
	"regexp"
	"strings"
	"time"
	"unicode/utf8"

	sharedjson "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contextmessages"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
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

	if err := sharedjson.Unmarshal([]byte(trimmed), &payload); err == nil && strings.TrimSpace(payload.AnswerBody) != "" {
		return payload.AnswerBody
	}

	return trimmed
}

func (e Engine) CorrectPromiseOnly(
	ctx context.Context,
	req *cliproxy.CompletionRequest,
	answer cliproxy.CompletionResult,
) (cliproxy.CompletionResult, error) {
	if !PromiseOnly(answer.Text) {
		return answer, nil
	}

	if req != nil && req.AllowWebSearch {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{Status: answermetrics.PromiseCorrectionStatusUnavailable})

		return cliproxy.CompletionResult{}, ErrPromiseOnlyAnswer
	}

	if req == nil || e.Deps.Generator == nil {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{Status: answermetrics.PromiseCorrectionStatusUnavailable})

		return cliproxy.CompletionResult{}, ErrPromiseOnlyAnswer
	}

	corrective := cliproxy.Message{
		Role:    cliproxy.MessageRoleDeveloper,
		Content: promiseCorrectionInstruction,
	}
	correctedReq := *req

	correctedReq.Messages = contextmessages.Insert(req.Messages, corrective)
	correctedReq.AllowWebSearch = false

	correctedProtection, err := generationprotect.NewGenerationProtection(correctedReq.Messages)
	if err != nil {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{Status: answermetrics.PromiseCorrectionStatusUnavailable})

		return cliproxy.CompletionResult{}, fmt.Errorf("protect corrective answer request: %w", err)
	}

	startedAt := time.Now()
	corrected, err := e.Deps.Generator.Complete(ctx, &correctedReq)
	duration := time.Since(startedAt)

	if err != nil {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{
			Status: answermetrics.PromiseCorrectionStatusCallError, Called: true, Duration: duration,
		})

		return cliproxy.CompletionResult{}, fmt.Errorf("correct promise-only answer: %w", err)
	}

	if validationErr := correctedProtection.Validate(corrected.Text); validationErr != nil {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{
			Status: answermetrics.PromiseCorrectionStatusStillPromise, Called: true, Duration: duration,
		})

		return cliproxy.CompletionResult{}, fmt.Errorf("validate corrective answer: %w", validationErr)
	}

	if PromiseOnly(corrected.Text) {
		e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{
			Status: answermetrics.PromiseCorrectionStatusStillPromise, Called: true, Duration: duration,
		})

		return cliproxy.CompletionResult{}, ErrPromiseOnlyAnswer
	}

	e.observePromiseCorrection(answermetrics.PromiseCorrectionObservation{
		Status: answermetrics.PromiseCorrectionStatusSuccess, Called: true, Duration: duration,
	})

	return corrected, nil
}

func (e Engine) observePromiseCorrection(observation answermetrics.PromiseCorrectionObservation) {
	if metrics, ok := e.Deps.Metrics.(contracts.PromiseCorrectionMetrics); ok {
		metrics.ObservePromiseCorrection(observation)
	}
}
