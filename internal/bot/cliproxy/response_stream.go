package cliproxy

import (
	"bufio"
	"bytes"
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"strings"

	"github.com/openai/openai-go/v3/responses"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/park285/shared-go/pkg/llm/openaipreset"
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
		return fmt.Errorf("stream text exceeds %d bytes: %w", maxTextStreamBytes, ErrMalformedProviderEnvelope)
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

func (c *Client) runStream(ctx context.Context, payload []byte, requestedModel string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	if c == nil || c.streamHTTP == nil {
		return CompletionResult{}, errors.New("streaming http client unavailable")
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodPost, c.baseURL+"/responses", bytes.NewReader(payload))
	if err != nil {
		return CompletionResult{}, fmt.Errorf("build streaming request: %w", err)
	}

	req.Header.Set("Authorization", "Bearer "+c.apiKey)
	req.Header.Set("Content-Type", "application/json")

	resp, err := c.streamHTTP.Do(req)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("do streaming request: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && c.logger != nil {
			c.logger.Warn("cliproxy_stream_body_close_failed", slog.Any("error", closeErr))
		}
	}()

	if resp.StatusCode != http.StatusOK {
		return CompletionResult{}, contentFreeProviderStatusError("streaming", resp.StatusCode)
	}

	result, err := c.consumeSSEStream(resp.Body, requestedModel, onFirstToken)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("consume sse stream: %w", err)
	}

	return result, nil
}

type responseCompletedEvent struct {
	Type     string                     `json:"type"`
	Response *responseCompletedResponse `json:"response"`
}

type responseCompletedResponse struct {
	Model  string                  `json:"model"`
	Status json.RawMessage         `json:"status"`
	Usage  responses.ResponseUsage `json:"usage"`
}

type responseDeltaEvent struct {
	Type  string `json:"type"`
	Delta string `json:"delta"`
}

type sseStreamPhase uint8

const (
	sseStreamOpen sseStreamPhase = iota
	sseStreamCompleted
	sseStreamFailed
)

type sseStreamState struct {
	buf      boundedTextAccumulator
	usage    TokenUsage
	model    string
	notified bool
	phase    sseStreamPhase
	done     bool
	failure  error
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
			return fmt.Errorf("sse event type exceeds %d bytes: %w", maxSSEEventTypeBytes, ErrMalformedProviderEnvelope)
		}

		event.eventType = strings.TrimSpace(value)

		return nil
	}

	value, ok := strings.CutPrefix(line, "data:")
	if !ok {
		return nil
	}

	if len(event.dataLines) >= maxSSEEventDataLines {
		return fmt.Errorf("sse event exceeds %d data lines: %w", maxSSEEventDataLines, ErrMalformedProviderEnvelope)
	}

	separatorBytes := 0

	if len(event.dataLines) > 0 {
		separatorBytes = 1
	}

	remaining := maxSSEEventBytes - event.dataBytes
	if separatorBytes > remaining || len(value) > remaining-separatorBytes {
		return fmt.Errorf("sse event data exceeds %d bytes: %w", maxSSEEventBytes, ErrMalformedProviderEnvelope)
	}

	event.dataLines = append(event.dataLines, strings.TrimSpace(value))

	event.dataBytes += separatorBytes + len(value)

	return nil
}

func (c *Client) consumeSSEStream(body io.Reader, requestedModel string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	scanner := bufio.NewScanner(body)
	scanner.Buffer(make([]byte, 0, 64*1024), maxSSEScannerLineSize)

	state := &sseStreamState{model: strings.TrimSpace(requestedModel)}
	event := sseEventBuffer{}

	for scanner.Scan() {
		line := scanner.Text()
		if line == "" {
			if err := c.processSSEEvent(state, event.eventType, event.dataLines, onFirstToken); err != nil {
				return CompletionResult{}, fmt.Errorf("process sse event: %w", err)
			}

			event.reset()

			continue
		}

		if err := event.addLine(line); err != nil {
			return CompletionResult{}, fmt.Errorf("buffer sse event: %w", err)
		}
	}

	if err := scanner.Err(); err != nil {
		return CompletionResult{}, fmt.Errorf("scan streaming response: %w", err)
	}

	if err := c.processSSEEvent(state, event.eventType, event.dataLines, onFirstToken); err != nil {
		return CompletionResult{}, fmt.Errorf("process trailing sse event: %w", err)
	}

	if state.failure != nil {
		return CompletionResult{}, fmt.Errorf("streaming response failed: %w", state.failure)
	}

	if state.phase != sseStreamCompleted {
		return CompletionResult{}, ErrStreamIncomplete
	}

	output, err := validateCompletion(CompletionResult{
		Text:  strings.TrimSpace(state.buf.String()),
		Usage: state.usage,
		Model: state.model,
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("validate response stream: %w", err)
	}

	return output, nil
}

func (c *Client) processSSEEvent(state *sseStreamState, eventType string, dataLines []string, onFirstToken FirstTokenFunc) error {
	if len(dataLines) == 0 {
		return nil
	}

	payload := strings.Join(dataLines, "\n")
	isDone := payload == "[DONE]"

	if isDone && strings.TrimSpace(eventType) != "" {
		return fmt.Errorf("semantic header on [DONE] event: %w", ErrMalformedProviderEnvelope)
	}

	if isDone {
		if state.phase == sseStreamOpen || state.done {
			return fmt.Errorf("invalid [DONE] event: %w", ErrMalformedProviderEnvelope)
		}

		state.done = true

		return nil
	}

	if state.phase != sseStreamOpen {
		return fmt.Errorf("semantic event after stream terminal state: %w", ErrMalformedProviderEnvelope)
	}

	effectiveType, err := resolveResponseStreamEventType(eventType, payload)
	if err != nil {
		return fmt.Errorf("resolve response stream event type: %w", err)
	}

	switch effectiveType {
	case "response.output_text.delta":
		if err := decodeOutputTextDelta(state, payload, onFirstToken); err != nil {
			return fmt.Errorf("output_text.delta event: %w", err)
		}

		return nil
	case responseCompletedEventType:
		if err := decodeCompletedEvent(state, payload); err != nil {
			return fmt.Errorf("completed event: %w", err)
		}

		state.phase = sseStreamCompleted

		return nil
	case "response.error", "response.failed", "response.incomplete":
		state.failure = fmt.Errorf("%w: %s", ErrStreamFailed, effectiveType)
		state.phase = sseStreamFailed

		return nil
	default:
		if err := decodeOpaqueStreamEvent(state, payload); err != nil {
			return fmt.Errorf("opaque stream event: %w", err)
		}

		return nil
	}
}

func resolveResponseStreamEventType(eventType, payload string) (string, error) {
	var envelope struct {
		Type string `json:"type"`
	}

	if err := json.Unmarshal([]byte(payload), &envelope); err != nil {
		if headerType := strings.TrimSpace(eventType); headerType != "" {
			return headerType, nil
		}

		return "", fmt.Errorf("decode response stream envelope: %w", ErrMalformedProviderEnvelope)
	}

	payloadType := strings.TrimSpace(envelope.Type)
	if payloadType == "" {
		return "", fmt.Errorf("missing response stream event type: %w", ErrMalformedProviderEnvelope)
	}

	headerType := strings.TrimSpace(eventType)
	if headerType != "" && headerType != payloadType {
		return "", fmt.Errorf("response stream event type mismatch: %w", ErrMalformedProviderEnvelope)
	}

	return payloadType, nil
}

func decodeOutputTextDelta(state *sseStreamState, payload string, onFirstToken FirstTokenFunc) error {
	var event responseDeltaEvent

	if err := json.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode output_text.delta: %w", ErrMalformedProviderEnvelope)
	}

	if event.Type != "response.output_text.delta" {
		return fmt.Errorf("validate output_text.delta type: %w", ErrMalformedProviderEnvelope)
	}

	if err := state.buf.writeDelta(event.Delta); err != nil {
		return fmt.Errorf("append output_text.delta: %w", err)
	}

	if event.Delta != "" && !state.notified && onFirstToken != nil {
		onFirstToken()

		state.notified = true
	}

	return nil
}

func validateStreamEventType(eventType, payload string) error {
	var event struct {
		Type string `json:"type"`
	}

	if err := json.Unmarshal([]byte(payload), &event); err != nil || event.Type != eventType {
		return ErrMalformedProviderEnvelope
	}

	return nil
}

func decodeCompletedEvent(state *sseStreamState, payload string) error {
	var event responseCompletedEvent

	if err := json.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode response.completed: %w", ErrMalformedProviderEnvelope)
	}

	if event.Type != responseCompletedEventType || event.Response == nil {
		return fmt.Errorf("validate response.completed: %w", ErrMalformedProviderEnvelope)
	}

	if len(event.Response.Status) > 0 {
		var status string

		if err := json.Unmarshal(event.Response.Status, &status); err != nil || status != "completed" {
			return fmt.Errorf("validate response.completed status: %w", ErrMalformedProviderEnvelope)
		}
	}

	state.usage = tokenUsageFromPreset(openaipreset.UsageFromResponseUsage(&event.Response.Usage))
	if completedModel := strings.TrimSpace(event.Response.Model); completedModel != "" {
		state.model = completedModel
	}

	return nil
}

func decodeOpaqueStreamEvent(_ *sseStreamState, payload string) error {
	var envelope map[string]any

	if err := json.Unmarshal([]byte(payload), &envelope); err != nil {
		return fmt.Errorf("decode stream event: %w", ErrMalformedProviderEnvelope)
	}

	return nil
}
