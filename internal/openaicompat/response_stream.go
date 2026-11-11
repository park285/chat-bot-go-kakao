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
	"github.com/park285/shared-go/v2/pkg/llm/openaipreset"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	maxTextStreamBytes         = 1 << 20
	maxSSEEventBytes           = 10 << 20
	maxSSEEventTypeBytes       = 256
	maxSSEEventDataLines       = 1024
	maxSSEScannerLineSize      = maxSSEEventBytes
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

// responseStreamEnvelope은 이벤트마다 한 번만 푸는 공통 부분이다. 이벤트의 delta는 output_text.delta가 아니면
// 문자열이 아닐 수 있어 원문으로 받는다.
type responseStreamEnvelope struct {
	Type  string         `json:"type"`
	Delta jsontext.Value `json:"delta"`

	// 풀지 못한 payload를 header type으로만 정한 이벤트는 false다.
	decoded bool
}

type sseStreamPhase uint8

const (
	sseStreamOpen sseStreamPhase = iota
	sseStreamCompleted
	sseStreamFailed
)

type sseStreamState struct {
	buf                   boundedTextAccumulator
	usage                 ai.TokenUsage
	usageReported         bool
	billing               analytics.Billing
	additionalCostUnknown bool
	model                 string
	webSearchCalls        int
	citations             ai.CitationMetadata
	terminalText          string
	phase                 sseStreamPhase
	done                  bool
	failure               error
}

type sseEventBuffer struct {
	eventType string
	dataLines []string
	dataBytes int
}

func (event *sseEventBuffer) reset() {
	event.eventType = ""
	event.dataLines = nil
	event.dataBytes = 0
}

func (event *sseEventBuffer) addLine(line string) error {
	if value, ok := strings.CutPrefix(line, "event:"); ok {
		if len(value) > maxSSEEventTypeBytes {
			return fmt.Errorf("sse event type exceeds %d bytes: %w", maxSSEEventTypeBytes, ai.ErrMalformedProviderEnvelope)
		}

		event.eventType = strings.TrimSpace(value)

		return nil
	}

	value, ok := strings.CutPrefix(line, "data:")
	if !ok {
		return nil
	}

	if len(event.dataLines) >= maxSSEEventDataLines {
		return fmt.Errorf("sse event exceeds %d data lines: %w", maxSSEEventDataLines, ai.ErrMalformedProviderEnvelope)
	}

	separatorBytes := 0

	if len(event.dataLines) > 0 {
		separatorBytes = 1
	}

	remaining := maxSSEEventBytes - event.dataBytes
	if separatorBytes > remaining || len(value) > remaining-separatorBytes {
		return fmt.Errorf("sse event data exceeds %d bytes: %w", maxSSEEventBytes, ai.ErrMalformedProviderEnvelope)
	}

	event.dataLines = append(event.dataLines, strings.TrimSpace(value))

	event.dataBytes += separatorBytes + len(value)

	return nil
}

func (c *Client) processSSEEvent(state *sseStreamState, eventType string, dataLines []string) error {
	if len(dataLines) == 0 {
		return nil
	}

	payload := strings.Join(dataLines, "\n")
	isDone := payload == "[DONE]"

	if isDone && strings.TrimSpace(eventType) != "" {
		return fmt.Errorf("semantic header on [DONE] event: %w", ai.ErrMalformedProviderEnvelope)
	}

	if isDone {
		if state.phase == sseStreamOpen || state.done {
			return fmt.Errorf("invalid [DONE] event: %w", ai.ErrMalformedProviderEnvelope)
		}

		state.done = true

		return nil
	}

	if state.phase != sseStreamOpen {
		return fmt.Errorf("semantic event after stream terminal state: %w", ai.ErrMalformedProviderEnvelope)
	}

	effectiveType, envelope, err := resolveResponseStreamEvent(eventType, payload)
	if err != nil {
		return fmt.Errorf("resolve response stream event type: %w", err)
	}

	switch effectiveType {
	case "response.output_text.delta":
		if err := decodeOutputTextDelta(state, envelope); err != nil {
			return fmt.Errorf("output_text.delta event: %w", err)
		}

		return nil
	case responseCompletedEventType:
		if err := decodeCompletedEvent(state, payload); err != nil {
			return fmt.Errorf("completed event: %w", err)
		}

		state.phase = sseStreamCompleted

		return nil
	case bareErrorEventType, "response.error", "response.failed", "response.incomplete":
		captureFailureBilling(state, payload)

		state.failure = fmt.Errorf("%w: %s", ai.ErrStreamFailed, describeStreamFailure(effectiveType, payload))
		state.phase = sseStreamFailed

		return nil
	default:
		if err := decodeOpaqueStreamEvent(payload); err != nil {
			return fmt.Errorf("opaque stream event: %w", err)
		}

		return nil
	}
}

// resolveResponseStreamEvent는 payload를 한 번 풀어 이벤트 type을 정한다.
// 풀지 못한 payload도 header type이 있으면 그 type으로 정하고 decoded가 false인 envelope을 돌려준다.
func resolveResponseStreamEvent(eventType, payload string) (string, responseStreamEnvelope, error) {
	var envelope responseStreamEnvelope

	if err := jsonv2.Unmarshal([]byte(payload), &envelope); err != nil {
		if headerType := strings.TrimSpace(eventType); headerType != "" {
			return headerType, responseStreamEnvelope{}, nil
		}

		return "", responseStreamEnvelope{}, fmt.Errorf("decode response stream envelope: %w", ai.ErrMalformedProviderEnvelope)
	}

	envelope.decoded = true

	payloadType := strings.TrimSpace(envelope.Type)
	if payloadType == "" {
		return "", responseStreamEnvelope{}, fmt.Errorf("missing response stream event type: %w", ai.ErrMalformedProviderEnvelope)
	}

	headerType := strings.TrimSpace(eventType)
	if headerType != "" && headerType != payloadType {
		return "", responseStreamEnvelope{}, fmt.Errorf("response stream event type mismatch: %w", ai.ErrMalformedProviderEnvelope)
	}

	return payloadType, envelope, nil
}

func decodeOutputTextDelta(state *sseStreamState, envelope responseStreamEnvelope) error {
	if !envelope.decoded {
		return fmt.Errorf("decode output_text.delta: %w", ai.ErrMalformedProviderEnvelope)
	}

	var delta string

	if len(envelope.Delta) > 0 {
		if err := jsonv2.Unmarshal(envelope.Delta, &delta); err != nil {
			return fmt.Errorf("decode output_text.delta: %w", ai.ErrMalformedProviderEnvelope)
		}
	}

	if envelope.Type != "response.output_text.delta" {
		return fmt.Errorf("validate output_text.delta type: %w", ai.ErrMalformedProviderEnvelope)
	}

	if err := state.buf.writeDelta(delta); err != nil {
		return fmt.Errorf("append output_text.delta: %w", err)
	}

	return nil
}

func validateStreamEventType(eventType, payload string) error {
	var event struct {
		Type string `json:"type"`
	}

	if err := jsonv2.Unmarshal([]byte(payload), &event); err != nil || event.Type != eventType {
		return ai.ErrMalformedProviderEnvelope
	}

	return nil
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

	completion := openaipreset.CompletionFromResponse(&responses.Response{Output: event.Response.Output}, state.model)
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

func decodeOpaqueStreamEvent(payload string) error {
	var envelope map[string]any

	if err := jsonv2.Unmarshal([]byte(payload), &envelope); err != nil {
		return fmt.Errorf("decode stream event: %w", ai.ErrMalformedProviderEnvelope)
	}

	return nil
}
