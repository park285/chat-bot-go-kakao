package openaicompat

import (
	"errors"
	"testing"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestValidateCompletionRejectsEmptyAndToolEnvelopes(t *testing.T) {
	t.Parallel()

	for _, text := range []string{
		"",
		"\t",
		`{"tool_calls":[]}`,
		`{"function_call":{}}`,
		`{"tool_call":{}}`,
		"{\n  \"metadata\": {},\n  \"tool_calls\": []\n}",
	} {
		t.Run(text, func(t *testing.T) {
			t.Parallel()

			_, err := validateCompletion(ai.CompletionResult{Text: text})
			if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
				t.Fatalf("validateCompletion() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
			}
		})
	}
}

func TestValidateCompletionReturnsTrimmedText(t *testing.T) {
	t.Parallel()

	got, err := validateCompletion(ai.CompletionResult{Text: "  answer  ", Model: "validation-model"})
	if err != nil {
		t.Fatalf("validateCompletion() error = %v", err)
	}

	if got.Text != "answer" || got.Model != "validation-model" {
		t.Fatalf("validateCompletion() = %#v, want trimmed text with metadata preserved", got)
	}
}

func TestValidateCompletionRemovesOpenAITrackingParamFromText(t *testing.T) {
	t.Parallel()

	got, err := validateCompletion(ai.CompletionResult{
		Text: "source: https://example.com/doc?topic=go&utm_source=openai", WebSearchCalls: 1,
	})
	if err != nil {
		t.Fatalf("validateCompletion() error = %v", err)
	}

	want := "source: https://example.com/doc?topic=go"
	if got.Text != want {
		t.Fatalf("validateCompletion().Text = %q, want %q", got.Text, want)
	}
}

func TestValidateCompletionPreservesTrackingParamWithoutWebSearch(t *testing.T) {
	t.Parallel()

	const text = "source: https://example.com/doc?utm_source=openai"

	got, err := validateCompletion(ai.CompletionResult{Text: text})
	if err != nil {
		t.Fatalf("validateCompletion() error = %v", err)
	}

	if got.Text != text {
		t.Fatalf("validateCompletion().Text = %q, want %q", got.Text, text)
	}
}
