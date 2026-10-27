package openaicompat

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestAppendPromptSchemaInstruction(t *testing.T) {
	t.Parallel()

	format := &ai.ResponseFormat{Name: "t", Schema: map[string]any{payloadFieldType: testSchemaTypeObject}}

	withSystem, err := appendPromptSchemaInstruction([]ai.Message{
		{Role: messageRoleSystem, Content: "rules\n"},
		{Role: messageRoleUser, Content: "hi"},
	}, format)
	if err != nil {
		t.Fatalf("appendPromptSchemaInstruction() error = %v", err)
	}

	if len(withSystem) != 2 || withSystem[1].Content != "hi" {
		t.Fatalf("messages = %#v, want user message untouched", withSystem)
	}

	if !strings.HasPrefix(withSystem[0].Content, "rules\n\n"+promptSchemaInstructionHeader) || !strings.HasSuffix(withSystem[0].Content, `{"type":"object"}`) {
		t.Fatalf("system content = %q, want schema appended", withSystem[0].Content)
	}

	withoutSystem, err := appendPromptSchemaInstruction([]ai.Message{{Role: messageRoleUser, Content: "hi"}}, format)
	if err != nil {
		t.Fatalf("appendPromptSchemaInstruction() error = %v", err)
	}

	if len(withoutSystem) != 2 || withoutSystem[0].Role != messageRoleSystem || withoutSystem[1].Content != "hi" {
		t.Fatalf("messages = %#v, want schema system message prepended", withoutSystem)
	}

	unchanged, err := appendPromptSchemaInstruction([]ai.Message{{Role: messageRoleUser, Content: "hi"}}, nil)
	if err != nil || len(unchanged) != 1 || unchanged[0].Content != "hi" {
		t.Fatalf("nil format: messages = %#v err = %v, want unchanged", unchanged, err)
	}
}

func TestCountInputTokensDeepSeekIncludesPromptSchema(t *testing.T) {
	t.Parallel()

	client := newTestClient(t, DeepSeekBaseURL, "api-key", testDeepSeekVisionModel, "", &ClientOptions{Timeout: time.Second, Provider: string(providerDeepSeekChatCompletions)})
	messages := []ai.Message{{Role: testRoleSystem, Content: testInstructions}, {Role: testRoleUser, Content: "hi"}}

	plain, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{Messages: messages})
	if err != nil {
		t.Fatalf("CountInputTokens() error = %v", err)
	}

	withSchema, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{
		Messages:       messages,
		ResponseFormat: &ai.ResponseFormat{Name: "t", Schema: map[string]any{"type": "object", "properties": map[string]any{"answer": map[string]any{"type": "string"}}}},
	})
	if err != nil {
		t.Fatalf("CountInputTokens() with schema error = %v", err)
	}

	if withSchema <= plain {
		t.Fatalf("CountInputTokens() with schema = %d, plain = %d; want schema counted", withSchema, plain)
	}
}
