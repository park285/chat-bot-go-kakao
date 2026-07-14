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
		body, readErr := io.ReadAll(io.LimitReader(resp.Body, 4096))
		if readErr != nil {
			return CompletionResult{}, fmt.Errorf("read streaming error body: %w", readErr)
		}

		return CompletionResult{}, fmt.Errorf("streaming status %d: %s", resp.StatusCode, strings.TrimSpace(string(body)))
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

type sseStreamState struct {
	buf       strings.Builder
	usage     TokenUsage
	model     string
	notified  bool
	completed bool
	failure   error
}

func (c *Client) consumeSSEStream(body io.Reader, requestedModel string, onFirstToken FirstTokenFunc) (CompletionResult, error) {
	scanner := bufio.NewScanner(body)
	scanner.Buffer(make([]byte, 0, 64*1024), 10*1024*1024)

	state := &sseStreamState{model: strings.TrimSpace(requestedModel)}

	var eventType string

	var dataLines []string

	for scanner.Scan() {
		line := scanner.Text()
		if line == "" {
			if err := c.processSSEEvent(state, eventType, dataLines, onFirstToken); err != nil {
				return CompletionResult{}, fmt.Errorf("process sse event: %w", err)
			}

			eventType = ""
			dataLines = nil

			continue
		}

		if value, ok := strings.CutPrefix(line, "event:"); ok {
			eventType = strings.TrimSpace(value)

			continue
		}

		if value, ok := strings.CutPrefix(line, "data:"); ok {
			dataLines = append(dataLines, strings.TrimSpace(value))
		}
	}

	if err := scanner.Err(); err != nil {
		return CompletionResult{}, fmt.Errorf("scan streaming response: %w", err)
	}

	if err := c.processSSEEvent(state, eventType, dataLines, onFirstToken); err != nil {
		return CompletionResult{}, fmt.Errorf("process trailing sse event: %w", err)
	}

	if state.failure != nil {
		return CompletionResult{}, fmt.Errorf("streaming response failed: %w", state.failure)
	}

	if !state.completed {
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
	if payload == "[DONE]" {
		return nil
	}

	switch eventType {
	case "response.output_text.delta":
		if err := decodeOutputTextDelta(state, payload, onFirstToken); err != nil {
			return fmt.Errorf("output_text.delta event: %w", err)
		}

		return nil
	case "response.completed":
		if err := decodeCompletedEvent(state, payload); err != nil {
			return fmt.Errorf("completed event: %w", err)
		}

		state.completed = true

		return nil
	case "response.error", "response.failed", "response.incomplete":
		state.failure = fmt.Errorf("%w: %s %s", ErrStreamFailed, eventType, truncateStreamError(payload))

		return nil
	default:
		if err := decodeOpaqueStreamEvent(state, eventType, payload); err != nil {
			return fmt.Errorf("opaque event %q: %w", eventType, err)
		}

		return nil
	}
}

func decodeOutputTextDelta(state *sseStreamState, payload string, onFirstToken FirstTokenFunc) error {
	var event responseDeltaEvent

	if err := json.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode output_text.delta: %w", ErrMalformedProviderEnvelope)
	}

	if !state.notified && onFirstToken != nil {
		onFirstToken()

		state.notified = true
	}

	state.buf.WriteString(event.Delta)

	return nil
}

func decodeCompletedEvent(state *sseStreamState, payload string) error {
	var event responseCompletedEvent

	if err := json.Unmarshal([]byte(payload), &event); err != nil {
		return fmt.Errorf("decode response.completed: %w", ErrMalformedProviderEnvelope)
	}

	if event.Type != "response.completed" || event.Response == nil {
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

func decodeOpaqueStreamEvent(state *sseStreamState, eventType, payload string) error {
	if state.buf.Len() > 0 {
		return nil
	}

	var envelope map[string]any

	if err := json.Unmarshal([]byte(payload), &envelope); err != nil {
		return fmt.Errorf("decode stream event %q: %w", eventType, ErrMalformedProviderEnvelope)
	}

	return nil
}

func truncateStreamError(payload string) string {
	const maxLen = 256

	trimmed := strings.TrimSpace(payload)
	if len(trimmed) > maxLen {
		return trimmed[:maxLen]
	}

	return trimmed
}
