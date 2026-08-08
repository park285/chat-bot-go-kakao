package cliproxy

import (
	"testing"

	json "github.com/park285/shared-go/pkg/json"
)

const promptCacheTestPreviousAnswer = "이전 답변"

func TestPresetCompletionRequestExplicitPromptCacheOnSupportedModel(t *testing.T) {
	t.Parallel()

	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.6-terra", "", 0, nil)
	got := client.presetCompletionRequest(&CompletionRequest{
		Messages: []Message{
			{Role: messageRoleDeveloper, Content: "고정 지침", CacheBreakpoint: true},
			{Role: messageRoleAssistant, Content: promptCacheTestPreviousAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: "새 질문"},
		},
		CacheKey: "session-1",
	})

	if got.CacheMode != "explicit" {
		t.Fatalf("CacheMode = %q, want explicit", got.CacheMode)
	}

	if !got.Messages[0].CacheBreakpoint {
		t.Fatal("stable instruction breakpoint dropped, want propagated")
	}

	if got.Messages[1].CacheBreakpoint || got.Messages[2].CacheBreakpoint {
		t.Fatal("unexpected breakpoint on assistant or non-marked message")
	}
}

func TestPresetMessagesOmitUnsupportedAssistantBreakpoint(t *testing.T) {
	t.Parallel()

	got := presetMessages([]Message{{
		Role:            messageRoleAssistant,
		Content:         promptCacheTestPreviousAnswer,
		CacheBreakpoint: true,
	}}, true)

	if len(got) != 1 {
		t.Fatalf("len(Messages) = %d, want 1", len(got))
	}

	if got[0].CacheBreakpoint {
		t.Fatal("assistant breakpoint propagated, want omitted for unsupported output_text")
	}
}

func TestBuildResponseParamsEmitsOnlySupportedInstructionBreakpoint(t *testing.T) {
	t.Parallel()

	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.6-terra", "", 0, nil)

	params, err := client.buildResponseParams(&CompletionRequest{
		Messages: []Message{
			{Role: messageRoleSystem, Content: "고정 지침", CacheBreakpoint: true},
			{Role: messageRoleAssistant, Content: promptCacheTestPreviousAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: "새 질문"},
		},
		CacheKey: "session-1",
	})
	if err != nil {
		t.Fatalf("buildResponseParams error = %v", err)
	}

	raw, err := json.Marshal(params)
	if err != nil {
		t.Fatalf("Marshal(params) error = %v", err)
	}

	payload := marshalToStructure(t, raw)

	options, ok := payload[payloadFieldPromptCacheOpts].(map[string]any)
	if !ok || options[payloadFieldMode] != promptCacheModeExplicit {
		t.Fatalf("prompt_cache_options = %#v, want mode explicit", payload[payloadFieldPromptCacheOpts])
	}

	if payload["prompt_cache_key"] != "session-1" {
		t.Fatalf("prompt_cache_key = %#v, want session-1", payload["prompt_cache_key"])
	}

	input, ok := payload[payloadFieldInput].([]any)
	if !ok || len(input) != 3 {
		t.Fatalf("input = %#v, want 3 messages", payload[payloadFieldInput])
	}

	first := input[0].(map[string]any)

	blocks, ok := first[payloadFieldContent].([]any)
	if !ok || len(blocks) != 1 {
		t.Fatalf("instruction content = %#v, want one input block", first[payloadFieldContent])
	}

	block := blocks[0].(map[string]any)

	if block[payloadFieldType] != payloadTypeInputText {
		t.Fatalf("instruction block type = %#v, want input_text", block[payloadFieldType])
	}

	breakpoint, ok := block[payloadFieldPromptCacheBreak].(map[string]any)
	if !ok || breakpoint[payloadFieldMode] != promptCacheModeExplicit {
		t.Fatalf("instruction breakpoint = %#v, want mode explicit", block[payloadFieldPromptCacheBreak])
	}

	assistant := input[1].(map[string]any)
	if _, structured := assistant[payloadFieldContent].([]any); structured {
		t.Fatalf("assistant content = %#v, want plain unsupported output", assistant[payloadFieldContent])
	}
}

func TestPresetCompletionRequestStripsPromptCacheOnUnsupportedModel(t *testing.T) {
	t.Parallel()

	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.5", "", 0, nil)
	got := client.presetCompletionRequest(&CompletionRequest{
		Messages: []Message{
			{Role: messageRoleAssistant, Content: promptCacheTestPreviousAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: "새 질문"},
		},
		CacheKey: "session-1",
	})

	if got.CacheMode != "" {
		t.Fatalf("CacheMode = %q, want empty for pre-5.6 model", got.CacheMode)
	}

	for i, message := range got.Messages {
		if message.CacheBreakpoint {
			t.Fatalf("Messages[%d].CacheBreakpoint = true, want stripped for pre-5.6 model", i)
		}
	}
}

func TestModelSupportsExplicitPromptCacheAcrossGenerations(t *testing.T) {
	t.Parallel()

	cases := []struct {
		model string
		want  bool
	}{
		{"gpt-5.6", true},
		{"gpt-5.6-terra", true},
		{"GPT-5.6-Sol", true},
		{"gpt-5.7", true},
		{"gpt-5.10-luna", true},
		{"gpt-6", true},
		{"gpt-6.0-alpha", true},
		{"gpt-5.5", false},
		{"gpt-5", false},
		{"gpt-4o", false},
		{"gpt-image-2", false},
		{"claude-fable-5", false},
		{"", false},
	}
	for _, tc := range cases {
		if got := modelSupportsExplicitPromptCache(tc.model); got != tc.want {
			t.Errorf("modelSupportsExplicitPromptCache(%q) = %v, want %v", tc.model, got, tc.want)
		}
	}
}

func TestPresetCompletionRequestModelOverrideControlsPromptCache(t *testing.T) {
	t.Parallel()

	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.6-terra", "", 0, nil)
	got := client.presetCompletionRequest(&CompletionRequest{
		Messages: []Message{{Role: messageRoleAssistant, Content: promptCacheTestPreviousAnswer, CacheBreakpoint: true}},
		Model:    " gpt-5.5 ",
	})

	if got.CacheMode != "" || got.Messages[0].CacheBreakpoint {
		t.Fatalf("request-model override must gate prompt cache: mode=%q breakpoint=%v", got.CacheMode, got.Messages[0].CacheBreakpoint)
	}
}
