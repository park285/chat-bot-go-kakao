package websearch

import (
	"context"
	"errors"
	"fmt"
	"io"
	"slices"
	"strings"
	"time"
	"unicode/utf8"

	sharedjson "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

const decisionResponseFormatName = "web_search_decision"

type decisionInput struct {
	Locale      string            `json:"locale"`
	CurrentDate string            `json:"current_date"`
	Messages    []decisionMessage `json:"messages"`
}

type decisionMessage struct {
	Role    string `json:"role"`
	Content string `json:"content"`
}

func (p *Pipeline) Decide(ctx context.Context, messages []cliproxy.Message) (Decision, error) {
	request, err := p.buildDecisionRequest(messages)
	if err != nil {
		p.observeDecision(DecisionObservation{Status: DecisionStatusInvalid})

		return Decision{}, ErrInvalidDecision
	}

	decisionCtx, cancel, ok := p.decisionContext(ctx)
	if !ok {
		p.observeDecision(DecisionObservation{Status: DecisionStatusTimeout})

		return Decision{}, ErrDecisionTimeout
	}

	defer cancel()

	startedAt := p.now()
	result, callErr := p.generator.Complete(decisionCtx, request)
	duration := max(time.Duration(0), p.now().Sub(startedAt))

	if callErr != nil {
		if errors.Is(decisionCtx.Err(), context.DeadlineExceeded) || errors.Is(callErr, context.DeadlineExceeded) {
			p.observeDecision(DecisionObservation{Status: DecisionStatusTimeout, Called: true, Duration: duration})

			return Decision{}, ErrDecisionTimeout
		}

		p.observeDecision(DecisionObservation{Status: DecisionStatusCallError, Called: true, Duration: duration})

		return Decision{}, ErrDecisionCall
	}

	decision, decodeErr := decodeDecision(result.Text)
	if decodeErr != nil || !validDecision(decision) {
		p.observeDecision(DecisionObservation{Status: DecisionStatusInvalid, Called: true, Duration: duration})

		return Decision{}, ErrInvalidDecision
	}

	p.observeDecision(DecisionObservation{
		Status:   DecisionStatusSuccess,
		Called:   true,
		Duration: duration,
		Selected: decision.NeedsSearch,
		Reason:   decision.Reason,
	})

	return decision, nil
}

func (p *Pipeline) buildDecisionRequest(messages []cliproxy.Message) (*cliproxy.CompletionRequest, error) {
	inputMessages := selectDecisionMessages(messages)
	currentDate := p.now().In(researchTimeZone).Format(time.DateOnly)

	// rune 예산 24000은 CJK(3byte/rune)에서 64KB 인코딩 한도를 넘을 수 있어,
	// marshal 결과가 한도에 들어올 때까지 오래된 메시지부터 덜어낸다.
	for len(inputMessages) > 0 {
		input, err := sharedjson.Marshal(decisionInput{
			Locale:      "ko-KR",
			CurrentDate: currentDate,
			Messages:    inputMessages,
		})
		if err != nil {
			return nil, ErrInvalidDecision
		}

		if len(input) <= MaxEncodedDecisionBytes {
			return p.decisionCompletionRequest(input), nil
		}

		if len(inputMessages) > 1 {
			inputMessages = inputMessages[1:]

			continue
		}

		shrunk, ok := shrinkDecisionMessage(inputMessages[0], len(input))
		if !ok {
			return nil, ErrInvalidDecision
		}

		inputMessages[0] = shrunk
	}

	return nil, ErrInvalidDecision
}

func (p *Pipeline) decisionCompletionRequest(input []byte) *cliproxy.CompletionRequest {
	return &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: cliproxy.MessageRoleSystem, Content: p.decisionInvariant},
			{Role: cliproxy.MessageRoleDeveloper, Content: p.decisionDeveloper},
			{Role: cliproxy.MessageRoleUser, Content: "search_decision_input_json:\n" + string(input)},
		},
		Model:                 p.model,
		ReasoningEffort:       "low",
		AllowWebSearch:        false,
		DisableRetries:        true,
		DisableCircuitBreaker: true,
		ResponseFormat: &cliproxy.ResponseFormat{
			Name:   decisionResponseFormatName,
			Schema: p.decisionSchema,
			Strict: true,
		},
	}
}

func selectDecisionMessages(messages []cliproxy.Message) []decisionMessage {
	selected := make([]decisionMessage, 0, len(messages))
	remaining := MaxDecisionInputRunes

	for _, message := range slices.Backward(messages) {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		runes := utf8.RuneCountInString(content)
		if runes > remaining {
			if len(selected) == 0 {
				if tail := tailRunes(content, remaining); tail != "" {
					selected = append(selected, decisionMessage{Role: message.Role, Content: tail})
				}
			}

			break
		}

		remaining -= runes

		selected = append(selected, decisionMessage{Role: message.Role, Content: content})
	}

	slices.Reverse(selected)

	return selected
}

func tailRunes(content string, budget int) string {
	skip := utf8.RuneCountInString(content) - budget
	if skip <= 0 {
		return content
	}

	offset := 0

	for range skip {
		_, size := utf8.DecodeRuneInString(content[offset:])

		offset += size
	}

	return strings.TrimSpace(content[offset:])
}

func shrinkDecisionMessage(message decisionMessage, encodedBytes int) (decisionMessage, bool) {
	runes := utf8.RuneCountInString(message.Content)

	budget := runes * MaxEncodedDecisionBytes / encodedBytes
	if budget >= runes {
		budget = runes - 1
	}

	if budget <= 0 {
		return decisionMessage{}, false
	}

	message.Content = tailRunes(message.Content, budget)
	if message.Content == "" {
		return decisionMessage{}, false
	}

	return message, true
}

func (p *Pipeline) decisionContext(ctx context.Context) (context.Context, context.CancelFunc, bool) {
	timeout := p.decisionTimeout
	if timeout <= 0 {
		timeout = DefaultDecisionTimeout
	}

	if deadline, ok := ctx.Deadline(); ok {
		remaining := deadline.Sub(p.now())
		if remaining <= 0 {
			return nil, nil, false
		}

		timeout = min(timeout, remaining)
	}

	if timeout <= 0 {
		return nil, nil, false
	}

	decisionCtx, cancel := context.WithTimeout(ctx, timeout)

	return decisionCtx, cancel, true
}

func decodeDecision(raw string) (Decision, error) {
	if len(raw) == 0 || len(raw) > MaxEncodedDecisionBytes {
		return Decision{}, ErrInvalidDecision
	}

	decoder := sharedjson.NewDecoder(strings.NewReader(raw))
	decoder.DisallowUnknownFields()

	var decision Decision

	if err := decoder.Decode(&decision); err != nil {
		return Decision{}, fmt.Errorf("decode search decision: %w", err)
	}

	if err := decoder.Decode(&struct{}{}); !errors.Is(err, io.EOF) {
		return Decision{}, ErrInvalidDecision
	}

	return decision, nil
}

func validDecision(decision Decision) bool {
	decision.Query = strings.TrimSpace(decision.Query)
	if _, ok := allowedDecisionReasons[decision.Reason]; !ok {
		return false
	}

	if utf8.RuneCountInString(decision.Query) > MaxDecisionQueryRunes {
		return false
	}

	if decision.NeedsSearch {
		return decision.Query != "" && decision.Reason != DecisionReasonStable && decision.Reason != DecisionReasonExplicitNoSearch
	}

	return decision.Query == ""
}

func (p *Pipeline) observeDecision(observation DecisionObservation) {
	if p == nil || p.metrics == nil {
		return
	}

	if metrics, ok := p.metrics.(DecisionMetrics); ok {
		metrics.ObserveWebSearchDecision(observation)
	}
}
