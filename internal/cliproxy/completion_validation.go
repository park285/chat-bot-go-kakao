package cliproxy

import (
	"fmt"
	"strings"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"
	"github.com/park285/shared-go/v2/pkg/llm/openaipreset"
)

func validateCompletion(result CompletionResult) (CompletionResult, error) {
	text := strings.TrimSpace(result.Text)
	if result.WebSearchCalls > 0 {
		text = stripOpenAITrackingParams(text)
	}

	if text == "" || openaipreset.LooksLikeToolCallEnvelope(text) {
		return CompletionResult{}, fmt.Errorf("validate completion: %w", sharedllm.ErrOpenAIEmptyOutput)
	}

	result.Text = text

	return result, nil
}
