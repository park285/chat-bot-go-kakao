package openaicompat

import (
	"bufio"
	"fmt"
	"io"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func (c *Client) consumeSSEStream(body io.Reader, requestedModel string) (ai.CompletionResult, error) {
	scanner := bufio.NewScanner(body)
	scanner.Buffer(make([]byte, 0, 64*1024), maxSSEScannerLineSize)

	state := &sseStreamState{model: strings.TrimSpace(requestedModel)}
	event := sseEventBuffer{}

	for scanner.Scan() {
		line := scanner.Text()
		if line == "" {
			if err := c.processSSEEvent(state, event.eventType, event.dataLines); err != nil {
				return streamPartialResult(state), fmt.Errorf("process sse event: %w", err)
			}

			event.reset()

			continue
		}

		if err := event.addLine(line); err != nil {
			return streamPartialResult(state), fmt.Errorf("buffer sse event: %w", err)
		}
	}

	if err := scanner.Err(); err != nil {
		return streamPartialResult(state), fmt.Errorf("scan streaming response: %w", err)
	}

	if err := c.processSSEEvent(state, event.eventType, event.dataLines); err != nil {
		return streamPartialResult(state), fmt.Errorf("process trailing sse event: %w", err)
	}

	result := streamPartialResult(state)
	if state.failure != nil {
		return result, fmt.Errorf("streaming response failed: %w", state.failure)
	}

	if state.phase != sseStreamCompleted {
		return result, ai.ErrStreamIncomplete
	}

	text := strings.TrimSpace(state.terminalText)
	if text == "" && state.webSearchCalls > 0 {
		return result, fmt.Errorf("missing canonical response.completed output after web search: %w", ai.ErrMalformedProviderEnvelope)
	}

	if text == "" {
		text = strings.TrimSpace(state.buf.String())
	}

	result.Text = text

	output, err := validateCompletion(result)
	if err != nil {
		return result, fmt.Errorf("validate response stream: %w", err)
	}

	return output, nil
}

func streamPartialResult(state *sseStreamState) ai.CompletionResult {
	if state == nil {
		return ai.CompletionResult{}
	}

	return ai.CompletionResult{
		Usage:                 state.usage,
		UsageReported:         state.usageReported,
		Billing:               state.billing,
		AdditionalCostUnknown: state.additionalCostUnknown,
		Model:                 state.model,
		WebSearchCalls:        state.webSearchCalls,
		Citations:             state.citations,
	}
}
