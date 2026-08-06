package cliproxy

import "testing"

func TestPresetCompletionRequestExplicitPromptCacheOnSupportedModel(t *testing.T) {
	t.Parallel()

	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.6-terra", "", 0, nil)
	got := client.presetCompletionRequest(&CompletionRequest{
		Messages: []Message{
			{Role: messageRoleUser, Content: "이전 질문"},
			{Role: messageRoleAssistant, Content: "이전 답변", CacheBreakpoint: true},
			{Role: messageRoleUser, Content: "새 질문"},
		},
		CacheKey: "session-1",
	})

	if got.CacheMode != "explicit" {
		t.Fatalf("CacheMode = %q, want explicit", got.CacheMode)
	}

	if !got.Messages[1].CacheBreakpoint {
		t.Fatal("history breakpoint dropped, want propagated")
	}

	if got.Messages[0].CacheBreakpoint || got.Messages[2].CacheBreakpoint {
		t.Fatal("unexpected breakpoint on non-marked messages")
	}
}

func TestPresetCompletionRequestStripsPromptCacheOnUnsupportedModel(t *testing.T) {
	t.Parallel()

	client := NewClient("https://cliproxy.example", "api-key", "gpt-5.5", "", 0, nil)
	got := client.presetCompletionRequest(&CompletionRequest{
		Messages: []Message{
			{Role: messageRoleAssistant, Content: "이전 답변", CacheBreakpoint: true},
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
		Messages: []Message{{Role: messageRoleAssistant, Content: "이전 답변", CacheBreakpoint: true}},
		Model:    " gpt-5.5 ",
	})

	if got.CacheMode != "" || got.Messages[0].CacheBreakpoint {
		t.Fatalf("request-model override must gate prompt cache: mode=%q breakpoint=%v", got.CacheMode, got.Messages[0].CacheBreakpoint)
	}
}
