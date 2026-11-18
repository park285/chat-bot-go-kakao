package openaicompat

import (
	"context"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"strings"

	"github.com/openai/openai-go/v3/responses"
	"github.com/park285/shared-go/openai/openaipreset"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	maxTextStreamBytes         = 1 << 20
	responseCompletedEventType = "response.completed"
)

type boundedTextAccumulator struct {
	buf strings.Builder
}

func (a *boundedTextAccumulator) writeDelta(delta string) error {
	if len(delta) > maxTextStreamBytes-a.buf.Len() {
		return fmt.Errorf("stream text exceeds %d bytes: %w", maxTextStreamBytes, ai.ErrResponseOutputTooLarge)
	}

	a.buf.WriteString(delta)

	return nil
}

func (a *boundedTextAccumulator) Len() int {
	return a.buf.Len()
}

func (a *boundedTextAccumulator) String() string {
	return a.buf.String()
}

// runStream은 응답 본문을 받기 전에만 awaitCompletionRetry 계약으로 재전송하고, 수신 시작 뒤 실패는 그대로 반환한다.
func (c *Client) runStream(ctx context.Context, req *ai.CompletionRequest, payload []byte, requestedModel string) (ai.CompletionResult, error) {
	if c == nil || c.openai == nil {
		return ai.CompletionResult{}, errors.New("streaming client unavailable")
	}

	var resp *http.Response

	for retry := 0; ; retry++ {
		err := c.openai.Post(ctx, "responses", payload, &resp)
		if err == nil {
			break
		}

		if err = c.awaitCompletionRetry(ctx, req, retry, err); err != nil {
			return ai.CompletionResult{}, fmt.Errorf("do streaming request: %w", sanitizeCompletionError("streaming", err))
		}
	}

	if resp == nil {
		return ai.CompletionResult{}, errors.New("streaming request returned nil response")
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("openaicompat_stream_body_close_failed", slog.Any("error", closeErr))
		}
	}()

	if resp.StatusCode != http.StatusOK {
		return ai.CompletionResult{}, &ai.ProviderStatusError{Operation: "streaming", StatusCode: resp.StatusCode}
	}

	result, err := c.consumeSSEStream(resp.Body, requestedModel)
	if err != nil {
		return result, fmt.Errorf("consume sse stream: %w", err)
	}

	return result, nil
}

type responseCompletedEvent struct {
	Type     string                     `json:"type"`
	Response *responseCompletedResponse `json:"response"`
}

type responseCompletedResponse struct {
	Model       string                              `json:"model"`
	Status      jsontext.Value                      `json:"status"`
	Usage       *responses.ResponseUsage            `json:"usage"`
	ServiceTier string                              `json:"service_tier"`
	Output      []responses.ResponseOutputItemUnion `json:"output"`
}

type sseStreamState struct {
	sseStreamOrder

	buf                    boundedTextAccumulator
	usage                  ai.TokenUsage
	usageReported          bool
	billing                analytics.Billing
	additionalCostUnknown  bool
	model                  string
	webSearchCalls         int
	citations              ai.CitationMetadata
	terminalText           string
	terminalTextSuppressed bool
	refused                bool
}

// 실패 이벤트에 사용량이 있으면 멈추기 전에 보존한다.
func (state *sseStreamState) sseHandlers() responseSSEHandlers {
	return responseSSEHandlers{
		semantic: map[string]sseEventHandler{
			outputTextDeltaEventType: func(envelope responseStreamEnvelope, _ string) (bool, error) {
				if err := appendOutputTextDelta(&state.buf, envelope); err != nil {
					return false, fmt.Errorf("output_text.delta event: %w", err)
				}

				return false, nil
			},
			responseCompletedEventType: func(_ responseStreamEnvelope, payload string) (bool, error) {
				if err := decodeCompletedEvent(state, payload); err != nil {
					return false, fmt.Errorf("completed event: %w", err)
				}

				return true, nil
			},
		},
		failure: func(payload string) { captureFailureBilling(state, payload) },
	}
}

func decodeCompletedEvent(state *sseStreamState, payload string) error {
	var event responseCompletedEvent

	if err := jsonv2.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode response.completed: %w", ai.ErrMalformedProviderEnvelope)
	}

	if event.Type != responseCompletedEventType || event.Response == nil {
		return fmt.Errorf("validate response.completed: %w", ai.ErrMalformedProviderEnvelope)
	}

	state.captureResponseBilling(event.Response)

	if len(event.Response.Status) > 0 {
		var status string

		if err := jsonv2.Unmarshal(event.Response.Status, &status); err != nil || status != responseStatusCompleted {
			return fmt.Errorf("validate response.completed status: %w", ai.ErrMalformedProviderEnvelope)
		}
	}

scanRefusal:
	for itemIndex := range event.Response.Output {
		item := &event.Response.Output[itemIndex]
		for contentIndex := range item.Content {
			if item.Content[contentIndex].Type == "refusal" {
				state.refused = true
				break scanRefusal
			}
		}
	}

	completion, provided := responseMessageCompletion(&responses.Response{Output: event.Response.Output}, state.model)

	state.terminalTextSuppressed = provided && strings.TrimSpace(completion.Text) == ""

	terminalText := strings.TrimSpace(completion.Text)

	state.citations = extractResponseCitations(event.Response.Output, terminalText)

	if len(terminalText) > maxTextStreamBytes {
		return fmt.Errorf("response.completed text exceeds %d bytes: %w", maxTextStreamBytes, ai.ErrResponseOutputTooLarge)
	}

	state.terminalText = terminalText

	return nil
}

// 실패 응답에 사용량이 있으면 보존하되 실패 상태와 본문 검증은 바꾸지 않습니다.
func captureFailureBilling(state *sseStreamState, payload string) {
	var event responseCompletedEvent

	if err := jsonv2.Unmarshal([]byte(payload), &event); err != nil || event.Response == nil {
		return
	}

	state.captureResponseBilling(event.Response)

	if event.Response.Output == nil {
		state.additionalCostUnknown = true
	}
}

func (state *sseStreamState) captureResponseBilling(response *responseCompletedResponse) {
	state.usage = tokenUsageFromPreset(openaipreset.UsageFromResponseUsage(response.Usage))
	state.usageReported = responseUsageReported(response.Usage)
	state.webSearchCalls = countCompletedWebSearchCalls(response.Output)
	state.billing, state.additionalCostUnknown = responseBilling(response.ServiceTier, response.Output)

	if model := strings.TrimSpace(response.Model); model != "" {
		state.model = model
	}
}
