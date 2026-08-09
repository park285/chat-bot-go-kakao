package cliproxy

import (
	"strings"
	"testing"
)

func TestBuildStreamRequestBodyGoldenExplicitPromptCache(t *testing.T) {
	client := newGoldenStreamClient(t)

	req := &CompletionRequest{
		Model: goldenPromptCacheModel,
		Messages: []Message{
			{Role: messageRoleSystem, Content: "you are a bot", CacheBreakpoint: true},
			{Role: messageRoleAssistant, Content: goldenPrevAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: goldenNewQuestion},
		},
	}

	raw, err := client.buildStreamRequestBody(req)
	if err != nil {
		t.Fatalf("buildStreamRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	want := map[string]any{
		payloadFieldModel:           goldenPromptCacheModel,
		goldenFieldTemperature:      fixedCompletionTemperature,
		payloadFieldStream:          true,
		goldenFieldReasoning:        map[string]any{goldenFieldEffort: goldenReasoning},
		payloadFieldPromptCacheOpts: map[string]any{payloadFieldMode: promptCacheModeExplicit},
		payloadFieldInput: []any{
			map[string]any{
				payloadFieldRole: messageRoleDeveloper,
				payloadFieldContent: []any{
					map[string]any{
						payloadFieldType:             payloadTypeInputText,
						payloadFieldText:             testInvariantLabel + "\nyou are a bot",
						payloadFieldPromptCacheBreak: map[string]any{payloadFieldMode: promptCacheModeExplicit},
					},
				},
			},
			map[string]any{payloadFieldRole: messageRoleAssistant, payloadFieldContent: goldenPrevAnswer},
			map[string]any{payloadFieldRole: messageRoleUser, payloadFieldContent: goldenNewQuestion},
		},
	}

	assertStructureEqual(t, got, want)
}

func TestBuildStreamRequestBodyGoldenMultipleDeveloperBreakpoints(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw, err := client.buildStreamRequestBody(&CompletionRequest{
		Model: goldenPromptCacheModel,
		Messages: []Message{
			{Role: messageRoleDeveloper, Content: "persona-independent", CacheBreakpoint: true},
			{Role: messageRoleDeveloper, Content: "persona-specific", CacheBreakpoint: true},
			{Role: messageRoleDeveloper, Content: "runtime context"},
			{Role: messageRoleAssistant, Content: goldenPrevAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: goldenNewQuestion},
		},
	})
	if err != nil {
		t.Fatalf("buildStreamRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	want := map[string]any{
		payloadFieldModel:           goldenPromptCacheModel,
		goldenFieldTemperature:      fixedCompletionTemperature,
		payloadFieldStream:          true,
		goldenFieldReasoning:        map[string]any{goldenFieldEffort: goldenReasoning},
		payloadFieldPromptCacheOpts: map[string]any{payloadFieldMode: promptCacheModeExplicit},
		payloadFieldInput: []any{
			map[string]any{
				payloadFieldRole: messageRoleDeveloper,
				payloadFieldContent: []any{
					map[string]any{
						payloadFieldType:             payloadTypeInputText,
						payloadFieldText:             testDeveloperLabel + "\npersona-independent",
						payloadFieldPromptCacheBreak: map[string]any{payloadFieldMode: promptCacheModeExplicit},
					},
				},
			},
			map[string]any{
				payloadFieldRole: messageRoleDeveloper,
				payloadFieldContent: []any{
					map[string]any{
						payloadFieldType:             payloadTypeInputText,
						payloadFieldText:             "persona-specific",
						payloadFieldPromptCacheBreak: map[string]any{payloadFieldMode: promptCacheModeExplicit},
					},
				},
			},
			map[string]any{payloadFieldRole: messageRoleDeveloper, payloadFieldContent: "runtime context"},
			map[string]any{payloadFieldRole: messageRoleAssistant, payloadFieldContent: goldenPrevAnswer},
			map[string]any{payloadFieldRole: messageRoleUser, payloadFieldContent: goldenNewQuestion},
		},
	}

	assertStructureEqual(t, got, want)
}

func TestBuildStreamRequestBodyGoldenNoPromptCacheOnUnsupportedModel(t *testing.T) {
	client := newGoldenStreamClient(t)

	req := &CompletionRequest{
		Messages: []Message{
			{Role: messageRoleSystem, Content: "you are a bot"},
			{Role: messageRoleAssistant, Content: goldenPrevAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: goldenNewQuestion},
		},
	}

	raw, err := client.buildStreamRequestBody(req)
	if err != nil {
		t.Fatalf("buildStreamRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	want := map[string]any{
		payloadFieldModel:      goldenDefaultModel,
		goldenFieldTemperature: fixedCompletionTemperature,
		payloadFieldStream:     true,
		goldenFieldReasoning:   map[string]any{goldenFieldEffort: goldenReasoning},
		payloadFieldInput: []any{
			map[string]any{payloadFieldRole: messageRoleDeveloper, payloadFieldContent: testInvariantLabel + "\nyou are a bot"},
			map[string]any{payloadFieldRole: messageRoleAssistant, payloadFieldContent: goldenPrevAnswer},
			map[string]any{payloadFieldRole: messageRoleUser, payloadFieldContent: goldenNewQuestion},
		},
	}

	assertStructureEqual(t, got, want)
}

func TestBuildInputTokenRequestBodyOmitsPromptCache(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw, err := client.buildInputTokenRequestBody(&CompletionRequest{
		Model: goldenPromptCacheModel,
		Messages: []Message{
			{Role: messageRoleAssistant, Content: goldenPrevAnswer, CacheBreakpoint: true},
			{Role: messageRoleUser, Content: goldenNewQuestion},
		},
	})
	if err != nil {
		t.Fatalf("buildInputTokenRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	if _, exists := got[payloadFieldPromptCacheOpts]; exists {
		t.Fatalf("input token payload carries %q = %#v, want absent", payloadFieldPromptCacheOpts, got[payloadFieldPromptCacheOpts])
	}

	if encoded := string(raw); strings.Contains(encoded, payloadFieldPromptCacheBreak) {
		t.Fatalf("input token payload carries %q, want absent: %s", payloadFieldPromptCacheBreak, encoded)
	}
}

func TestConvertRawCacheAwareMessagesMergesBreakpointWithImages(t *testing.T) {
	messages := []Message{
		{Role: messageRoleUser, Content: goldenBlankContent},
		{Role: messageRoleUser, Content: "latest", CacheBreakpoint: true},
	}

	out := convertRawCacheAwareMessages(messages, true, []ImageGenerationInputImage{{URL: "https://img.example/a.png"}})
	if len(out) != 1 {
		t.Fatalf("len(out) = %d, want 1 after dropping blank content", len(out))
	}

	content, ok := out[0][payloadFieldContent].([]map[string]any)
	if !ok || len(content) != 2 {
		t.Fatalf("content = %#v, want text+image items", out[0][payloadFieldContent])
	}

	if content[0][payloadFieldText] != "latest" {
		t.Fatalf("text block = %#v, want 'latest' — breakpoint flags misaligned with IR", content[0])
	}

	breakpoint, ok := content[0][payloadFieldPromptCacheBreak].(map[string]any)
	if !ok || breakpoint[payloadFieldMode] != promptCacheModeExplicit {
		t.Fatalf("text block breakpoint = %#v, want mode explicit", content[0][payloadFieldPromptCacheBreak])
	}

	if _, exists := content[1][payloadFieldPromptCacheBreak]; exists {
		t.Fatal("image block carries a prompt cache breakpoint, want text block only")
	}
}
