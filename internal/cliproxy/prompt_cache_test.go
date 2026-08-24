package cliproxy

import (
	jsonv2 "encoding/json/v2"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	promptCacheTestPreviousAnswer = "이전 답변"
	promptCacheTestNewQuestion    = "새 질문"
	promptCacheTestCacheKey       = "session-1"
)

func TestPresetCompletionRequestExplicitPromptCacheOnSupportedModel(t *testing.T) {
	t.Parallel()

	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.6-terra", "", 0, nil)
	got := client.presetCompletionRequest(&CompletionRequest{
		Messages: []Message{
			{Role: messageRoleDeveloper, Content: "고정 지침", CacheBreakpoint: true},
			{Role: messageRoleAssistant, Content: promptCacheTestPreviousAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: promptCacheTestNewQuestion},
		},
		CacheKey: promptCacheTestCacheKey,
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
			{Role: messageRoleUser, Content: promptCacheTestNewQuestion},
		},
		CacheKey: promptCacheTestCacheKey,
	})
	if err != nil {
		t.Fatalf("buildResponseParams error = %v", err)
	}

	raw, err := jsonv2.Marshal(params)
	if err != nil {
		t.Fatalf("Marshal(params) error = %v", err)
	}

	payload := marshalToStructure(t, raw)

	options, ok := payload[payloadFieldPromptCacheOpts].(map[string]any)
	if !ok || options[payloadFieldMode] != promptCacheModeExplicit {
		t.Fatalf("prompt_cache_options = %#v, want mode explicit", payload[payloadFieldPromptCacheOpts])
	}

	if payload["prompt_cache_key"] != promptCacheTestCacheKey {
		t.Fatalf("prompt_cache_key = %#v, want session-1", payload["prompt_cache_key"])
	}

	input, ok := payload[payloadFieldInput].([]any)
	if !ok || len(input) != 3 {
		t.Fatalf("input = %#v, want 3 messages", payload[payloadFieldInput])
	}

	first := testutil.AssertType[map[string]any](t, "first", input[0])

	blocks, ok := first[payloadFieldContent].([]any)
	if !ok || len(blocks) != 1 {
		t.Fatalf("instruction content = %#v, want one input block", first[payloadFieldContent])
	}

	block := testutil.AssertType[map[string]any](t, "block", blocks[0])

	if block[payloadFieldType] != payloadTypeInputText {
		t.Fatalf("instruction block type = %#v, want input_text", block[payloadFieldType])
	}

	breakpoint, ok := block[payloadFieldPromptCacheBreak].(map[string]any)
	if !ok || breakpoint[payloadFieldMode] != promptCacheModeExplicit {
		t.Fatalf("instruction breakpoint = %#v, want mode explicit", block[payloadFieldPromptCacheBreak])
	}

	assistant := testutil.AssertType[map[string]any](t, "assistant", input[1])

	if _, structured := assistant[payloadFieldContent].([]any); structured {
		t.Fatalf("assistant content = %#v, want plain unsupported output", assistant[payloadFieldContent])
	}
}

func TestBuildResponseParamsPreservesMultipleDeveloperBreakpoints(t *testing.T) {
	t.Parallel()

	client := NewClient("https://cliproxy.example", "api-key", goldenPromptCacheModel, "", 0, nil)

	params, err := client.buildResponseParams(&CompletionRequest{
		Messages: []Message{
			{Role: messageRoleDeveloper, Content: "persona-independent", CacheBreakpoint: true},
			{Role: messageRoleDeveloper, Content: "persona-specific", CacheBreakpoint: true},
			{Role: messageRoleDeveloper, Content: "runtime context"},
			{Role: messageRoleAssistant, Content: promptCacheTestPreviousAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: promptCacheTestNewQuestion},
		},
		CacheKey: promptCacheTestCacheKey,
	})
	if err != nil {
		t.Fatalf("buildResponseParams error = %v", err)
	}

	raw, err := jsonv2.Marshal(params)
	if err != nil {
		t.Fatalf("Marshal(params) error = %v", err)
	}

	payload := marshalToStructure(t, raw)

	options, ok := payload[payloadFieldPromptCacheOpts].(map[string]any)

	if !ok || options[payloadFieldMode] != promptCacheModeExplicit {
		t.Fatalf("prompt_cache_options = %#v, want mode explicit", payload[payloadFieldPromptCacheOpts])
	}

	input, ok := payload[payloadFieldInput].([]any)
	if !ok || len(input) != 5 {
		t.Fatalf("input = %#v, want 5 messages", payload[payloadFieldInput])
	}

	assertResponseParamsBreakpoint(t, input, 0, testDeveloperLabel+"\npersona-independent")
	assertResponseParamsBreakpoint(t, input, 1, "persona-specific")

	suffix := responseParamsMessage(t, input, 2)
	if suffix[payloadFieldRole] != messageRoleDeveloper || suffix[payloadFieldContent] != "runtime context" {
		t.Fatalf("input[2] = %#v, want unmarked developer suffix after breakpoints", input[2])
	}

	assistant := responseParamsMessage(t, input, 3)
	if assistant[payloadFieldRole] != messageRoleAssistant || assistant[payloadFieldContent] != promptCacheTestPreviousAnswer {
		t.Fatalf("input[3] = %#v, want plain assistant output without breakpoint", input[3])
	}

	if _, structured := assistant[payloadFieldContent].([]any); structured {
		t.Fatalf("assistant content = %#v, want plain unsupported output", assistant[payloadFieldContent])
	}

	user := responseParamsMessage(t, input, 4)
	if user[payloadFieldRole] != messageRoleUser || user[payloadFieldContent] != promptCacheTestNewQuestion {
		t.Fatalf("input[4] = %#v, want user suffix after assistant", input[4])
	}
}

func responseParamsMessage(t *testing.T, input []any, index int) map[string]any {
	t.Helper()

	message, ok := input[index].(map[string]any)
	if !ok {
		t.Fatalf("input[%d] = %#v, want message", index, input[index])
	}

	return message
}

func assertResponseParamsBreakpoint(t *testing.T, input []any, index int, wantText string) {
	t.Helper()

	message := responseParamsMessage(t, input, index)
	if message[payloadFieldRole] != messageRoleDeveloper {
		t.Fatalf("input[%d] = %#v, want developer message", index, message)
	}

	blocks, ok := message[payloadFieldContent].([]any)
	if !ok || len(blocks) != 1 {
		t.Fatalf("input[%d].content = %#v, want one input_text block", index, message[payloadFieldContent])
	}

	block, ok := blocks[0].(map[string]any)
	if !ok || block[payloadFieldType] != payloadTypeInputText || block["text"] != wantText {
		t.Fatalf("input[%d].content[0] = %#v, want input_text %q", index, blocks[0], wantText)
	}

	breakpoint, ok := block[payloadFieldPromptCacheBreak].(map[string]any)
	if !ok || breakpoint[payloadFieldMode] != promptCacheModeExplicit {
		t.Fatalf("input[%d].content[0].prompt_cache_breakpoint = %#v, want mode explicit", index, block[payloadFieldPromptCacheBreak])
	}
}

func TestPresetCompletionRequestStripsPromptCacheOnUnsupportedModel(t *testing.T) {
	t.Parallel()

	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.5", "", 0, nil)
	got := client.presetCompletionRequest(&CompletionRequest{
		Messages: []Message{
			{Role: messageRoleAssistant, Content: promptCacheTestPreviousAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: promptCacheTestNewQuestion},
		},
		CacheKey: promptCacheTestCacheKey,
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
