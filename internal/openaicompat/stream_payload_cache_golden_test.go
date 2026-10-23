package openaicompat

import (
	"slices"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestBuildStreamRequestBodyGoldenExplicitPromptCache(t *testing.T) {
	client := newGoldenStreamClient(t)

	req := &ai.CompletionRequest{
		Model: goldenPromptCacheModel,
		Messages: []ai.Message{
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

	raw, err := client.buildStreamRequestBody(&ai.CompletionRequest{
		Model: goldenPromptCacheModel,
		Messages: []ai.Message{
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

	req := &ai.CompletionRequest{
		Messages: []ai.Message{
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

	raw, err := client.buildInputTokenRequestBody(&ai.CompletionRequest{
		Model: goldenPromptCacheModel,
		Messages: []ai.Message{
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
	messages := []ai.Message{
		{Role: messageRoleUser, Content: goldenBlankContent},
		{Role: messageRoleUser, Content: "latest", CacheBreakpoint: true},
	}

	out := convertRawCacheAwareMessages(messages, true, []ai.ImageGenerationInputImage{{URL: "https://img.example/a.png"}})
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

// inputTokenSchemaFields는 OpenAI /responses/input_tokens가 받아들이는 최상위 요청 인자다.
// 2026-09-04 api.openai.com 실측: temperature·prompt_cache_key·max_tool_calls·prompt_cache_options·store를
// 실으면 400 unknown_parameter로 거부되고, 아래 필드만 200으로 통과한다.
var inputTokenSchemaFields = []string{
	payloadFieldModel,
	payloadFieldInput,
	goldenFieldReasoning,
	payloadFieldText,
	payloadFieldTools,
	payloadFieldToolChoice,
	payloadFieldParallelToolCalls,
}

// 스트리밍 전용 인자가 input_tokens 본문으로 새면 OpenAI가 400 unknown_parameter로 거부한다.
// CountInputTokens는 그 400을 ErrInputTokenCountUnsupported로 접어 compaction만 건너뛰므로
// 생성은 계속되지만 예산 preflight가 빠진다.
func TestBuildInputTokenRequestBodyOmitsNonSchemaParams(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw, err := client.buildInputTokenRequestBody(&ai.CompletionRequest{
		Model:          goldenPromptCacheModel,
		CacheKey:       goldenCacheKey,
		AllowWebSearch: true,
		MaxToolCalls:   3,
		Messages: []ai.Message{
			{Role: messageRoleSystem, Content: "you are a bot", CacheBreakpoint: true},
			{Role: messageRoleUser, Content: goldenNewQuestion},
		},
	})
	if err != nil {
		t.Fatalf("buildInputTokenRequestBody error = %v", err)
	}

	for field := range marshalToStructure(t, raw) {
		if !slices.Contains(inputTokenSchemaFields, field) {
			t.Errorf("input token payload carries %q, want absent: /responses/input_tokens rejects it with 400 unknown_parameter", field)
		}
	}
}

// tools·tool_choice·parallel_tool_calls는 input_tokens 계약에 있으므로 계속 실려야 한다.
// 위 테스트만으로는 전량 제거해도 통과하므로 존재 방향을 함께 고정한다.
func TestBuildInputTokenRequestBodyKeepsSchemaParams(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw, err := client.buildInputTokenRequestBody(&ai.CompletionRequest{
		Model:          goldenPromptCacheModel,
		AllowWebSearch: true,
		Messages:       []ai.Message{{Role: messageRoleUser, Content: goldenNewQuestion}},
	})
	if err != nil {
		t.Fatalf("buildInputTokenRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	for _, field := range []string{payloadFieldModel, payloadFieldInput, goldenFieldReasoning, payloadFieldTools, payloadFieldToolChoice, payloadFieldParallelToolCalls} {
		if _, exists := got[field]; !exists {
			t.Errorf("input token payload omits %q, want present", field)
		}
	}
}
