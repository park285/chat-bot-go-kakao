package cliproxy

import (
	"fmt"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
	sharedllm "github.com/park285/shared-go/pkg/llm"
)

func validateCompletion(result CompletionResult) (CompletionResult, error) {
	text := strings.TrimSpace(result.Text)
	if result.WebSearchCalls > 0 {
		text = stripOpenAITrackingParams(text)
	}

	if text == "" || looksLikeToolCallEnvelope(text) {
		return CompletionResult{}, fmt.Errorf("validate completion: %w", sharedllm.ErrOpenAIEmptyOutput)
	}

	result.Text = text

	return result, nil
}

func looksLikeToolCallEnvelope(text string) bool {
	trimmed := strings.TrimSpace(text)
	if trimmed == "" || trimmed[0] != '{' {
		return false
	}

	var envelope map[string]json.RawMessage

	if err := json.Unmarshal([]byte(trimmed), &envelope); err != nil {
		return false
	}

	for _, key := range []string{"tool_calls", "function_call", "tool_call"} {
		if _, ok := envelope[key]; ok {
			return true
		}
	}

	return false
}
