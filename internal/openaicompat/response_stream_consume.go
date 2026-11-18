package openaicompat

import (
	"fmt"
	"io"
	"strings"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func (c *Client) consumeSSEStream(body io.Reader, requestedModel string) (ai.CompletionResult, error) {
	state := &sseStreamState{model: strings.TrimSpace(requestedModel)}

	if err := readResponseSSE(body, &state.sseStreamOrder, state.sseHandlers()); err != nil {
		return streamPartialResult(state), err
	}

	result := streamPartialResult(state)
	if !state.terminal {
		return result, ai.ErrStreamIncomplete
	}

	if state.refused {
		return result, fmt.Errorf("response completed with refusal: %w: %w", sharedllm.ErrOpenAIEmptyOutput, sharedllm.ErrOpenAIRefusalOutput)
	}

	text := strings.TrimSpace(state.terminalText)
	if text == "" && state.webSearchCalls > 0 {
		return result, fmt.Errorf("missing canonical response.completed output after web search: %w", ai.ErrMalformedProviderEnvelope)
	}

	if text == "" && state.terminalTextSuppressed {
		return result, fmt.Errorf("response.completed excludes message text: %w", sharedllm.ErrOpenAIEmptyOutput)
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
