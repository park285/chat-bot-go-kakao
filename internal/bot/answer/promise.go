package answer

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
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

var errPromiseOnlyAnswer = errors.New("generated answer contains only a future-action promise")

const promiseCorrectionInstruction = "이전 출력은 미래 행동 약속뿐이어서 사용할 수 없습니다. 제공된 컨텍스트만 사용해 지금 이 응답 안에서 완결된 답변을 작성하세요. 검색 도구를 호출하거나 나중에 확인하겠다고 약속하지 마세요."

var promiseOnlyPatterns = []*regexp.Regexp{
	regexp.MustCompile(`(?i)^\s*(?:관련\s*)?(?:출처를\s*)?(?:먼저\s*)?(?:찾아|검색|확인)(?:해|하여)?\s*(?:볼게요|보겠습니다|하겠습니다|할게요|드리겠습니다)[.!…\s]*$`),
	regexp.MustCompile(`(?i)^\s*(?:제가\s*)?(?:먼저\s*)?(?:찾아|검색|확인)\s*보도록\s*하겠습니다[.!…\s]*$`),
	regexp.MustCompile(`(?i)^\s*(?:i(?:'|’)ll|i will|let me)\s+(?:look it up|search|check|verify)(?:\s+(?:first|for you))?[.!…\s]*$`),
}

func promiseOnly(raw string) bool {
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

func (e GenerationEngine) correctPromiseOnly(
	ctx context.Context,
	req *ai.CompletionRequest,
	answer ai.CompletionResult,
) (ai.CompletionResult, *ai.CompletionRequest, error) {
	if !promiseOnly(answer.Text) {
		return answer, req, nil
	}

	if req == nil || e.Deps.Generator == nil || req.AllowWebSearch || len(req.InputVideoURLs) > 0 {
		e.Deps.Metrics.ObservePromiseCorrection(answermetrics.PromiseCorrectionObservation{Status: answermetrics.PromiseCorrectionStatusUnavailable})

		return ai.CompletionResult{}, nil, errPromiseOnlyAnswer
	}

	corrective := ai.Message{
		Role:    ai.MessageRoleDeveloper,
		Content: promiseCorrectionInstruction,
	}
	correctedReq := *req

	correctedReq.Messages = insertContextMessages(req.Messages, corrective)
	correctedReq.AllowWebSearch = false

	correctedProtection, err := prompt.NewGenerationProtection(correctedReq.Messages)
	if err != nil {
		e.Deps.Metrics.ObservePromiseCorrection(answermetrics.PromiseCorrectionObservation{Status: answermetrics.PromiseCorrectionStatusUnavailable})

		return ai.CompletionResult{}, nil, fmt.Errorf("protect corrective answer request: %w", err)
	}

	startedAt := time.Now()
	corrected, err := e.Deps.Generator.Complete(ctx, &correctedReq)
	duration := time.Since(startedAt)

	if err != nil {
		e.Deps.Metrics.ObservePromiseCorrection(answermetrics.PromiseCorrectionObservation{
			Status: answermetrics.PromiseCorrectionStatusCallError, Called: true, Duration: duration,
		})

		return ai.CompletionResult{}, nil, fmt.Errorf("correct promise-only answer: %w", err)
	}

	status, checkErr := checkCorrectedAnswer(correctedProtection, corrected.Text)
	e.Deps.Metrics.ObservePromiseCorrection(answermetrics.PromiseCorrectionObservation{Status: status, Called: true, Duration: duration})

	if checkErr != nil {
		return ai.CompletionResult{}, nil, checkErr
	}

	corrected.Usage = answer.Usage.Plus(corrected.Usage)

	return corrected, &correctedReq, nil
}

func checkCorrectedAnswer(protection prompt.GenerationProtection, text string) (answermetrics.PromiseCorrectionStatus, error) {
	if err := validateCorrectedAnswerText(protection, text); err != nil {
		return answermetrics.PromiseCorrectionStatusStillPromise, err
	}

	if promiseOnly(text) {
		return answermetrics.PromiseCorrectionStatusStillPromise, errPromiseOnlyAnswer
	}

	return answermetrics.PromiseCorrectionStatusSuccess, nil
}

func validateCorrectedAnswerText(protection prompt.GenerationProtection, raw string) error {
	trimmed := strings.TrimSpace(raw)
	if !strings.HasPrefix(trimmed, "{") {
		if err := protection.Validate(raw); err != nil {
			return fmt.Errorf("validate corrective answer: %w", err)
		}

		return nil
	}

	var payload struct {
		AnswerBody string `json:"answer_body"`
		Artifact   *struct {
			Content string `json:"content"`
		} `json:"artifact"`
	}

	if err := jsonv2.Unmarshal([]byte(trimmed), &payload); err != nil || strings.TrimSpace(payload.AnswerBody) == "" {
		if validateErr := protection.Validate(raw); validateErr != nil {
			return fmt.Errorf("validate corrective answer: %w", validateErr)
		}

		return nil
	}

	if err := validateStructuredText(protection, payload.AnswerBody); err != nil {
		return fmt.Errorf("validate corrective answer body: %w", err)
	}

	if payload.Artifact != nil && strings.TrimSpace(payload.Artifact.Content) != "" {
		if err := validateStructuredText(protection, payload.Artifact.Content); err != nil {
			return fmt.Errorf("validate corrective artifact content: %w", err)
		}
	}

	return nil
}
