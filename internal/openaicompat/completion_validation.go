package openaicompat

import (
	"fmt"
	"strings"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"
	"github.com/park285/shared-go/v2/pkg/llm/openaipreset"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func validateCompletion(result ai.CompletionResult) (ai.CompletionResult, error) {
	text := strings.TrimSpace(result.Text)
	if result.WebSearchCalls > 0 {
		text = stripOpenAITrackingParams(text)
	}

	if text == "" || openaipreset.LooksLikeToolCallEnvelope(text) {
		return ai.CompletionResult{}, fmt.Errorf("validate completion: %w", sharedllm.ErrOpenAIEmptyOutput)
	}

	result.Text = text

	return result, nil
}
