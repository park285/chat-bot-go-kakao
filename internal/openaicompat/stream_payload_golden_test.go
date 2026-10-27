package openaicompat

import (
	jsonv2 "encoding/json/v2"
	"reflect"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	goldenBaseURL      = "https://openaicompat.example/v1"
	goldenAPIKey       = "sk-golden-test"
	goldenDefaultModel = "gpt-5.5"
	goldenReasoning    = "medium"

	goldenModelOverride      = "kimi-k2.6"
	goldenPromptCacheModel   = "gpt-5.6-terra"
	goldenPrevAnswer         = "previous answer"
	goldenNewQuestion        = "new question"
	goldenBlankContent       = "   "
	goldenCacheKey           = "kakao:golden"
	goldenFieldTemperature   = "temperature"
	goldenFieldReasoning     = "reasoning"
	goldenFieldEffort        = "effort"
	goldenEffortHigh         = "high"
	goldenDeltaEventLine     = "event: response.output_text.delta"
	goldenCompletedEventLine = "event: response.completed"
	goldenCompletedDataLine  = `data: {"type":"response.completed","response":{"model":"gpt-test"}}`
	goldenDoneDataLine       = "data: [DONE]"
)

func newGoldenStreamClient(t *testing.T) *Client {
	t.Helper()

	client := newTestClient(t, goldenBaseURL, goldenAPIKey, goldenDefaultModel, goldenReasoning, nil)
	if client == nil {
		t.Fatal("NewClient returned nil")
	}

	if client.provider != providerOpenAIResponses {
		t.Fatalf("provider = %q, want %q", client.provider, providerOpenAIResponses)
	}

	return client
}

func marshalToStructure(t *testing.T, raw []byte) map[string]any {
	t.Helper()

	var decoded map[string]any

	if err := jsonv2.Unmarshal(raw, &decoded); err != nil {
		t.Fatalf("Unmarshal(streaming payload) error = %v", err)
	}

	return decoded
}

func assertStructureEqual(t *testing.T, got, want map[string]any) {
	t.Helper()

	if !reflect.DeepEqual(got, want) {
		t.Fatalf("payload structure mismatch:\n got = %#v\nwant = %#v", got, want)
	}
}

func TestBuildStreamRequestBodyGoldenBasic(t *testing.T) {
	client := newGoldenStreamClient(t)

	req := &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: messageRoleSystem, Content: "you are a bot"},
			{Role: messageRoleUser, Content: "hello"},
		},
	}

	raw, err := client.buildStreamRequestBody(req)
	if err != nil {
		t.Fatalf("buildStreamRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	want := map[string]any{
		"model":       goldenDefaultModel,
		"temperature": fixedCompletionTemperature,
		"stream":      true,
		"reasoning":   map[string]any{"effort": goldenReasoning},
		"input": []any{
			map[string]any{payloadFieldRole: messageRoleDeveloper, payloadFieldContent: testInvariantLabel + "\nyou are a bot"},
			map[string]any{payloadFieldRole: messageRoleUser, payloadFieldContent: "hello"},
		},
	}

	assertStructureEqual(t, got, want)
}

func TestBuildStreamRequestBodyGoldenAllOptions(t *testing.T) {
	client := newGoldenStreamClient(t)

	req := &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: messageRoleUser, Content: "search please"},
		},
		Model:           goldenModelOverride,
		CacheKey:        "  golden-cache  ",
		AllowWebSearch:  true,
		ReasoningEffort: goldenEffortHigh,
		ResponseFormat: &ai.ResponseFormat{
			Name:   "  answer_schema  ",
			Schema: map[string]any{payloadFieldType: "object"},
			Strict: true,
		},
	}

	raw, err := client.buildStreamRequestBody(req)
	if err != nil {
		t.Fatalf("buildStreamRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	want := map[string]any{
		"model":               goldenModelOverride,
		"temperature":         fixedCompletionTemperature,
		"stream":              true,
		"tool_choice":         toolChoiceAuto,
		"tools":               []any{map[string]any{"type": responseToolTypeWebSearch}},
		"parallel_tool_calls": false,
		"prompt_cache_key":    "golden-cache",
		"reasoning":           map[string]any{"effort": goldenEffortHigh},
		payloadFieldText: map[string]any{
			"format": map[string]any{
				payloadFieldType: "json_schema",
				"name":           "answer_schema",
				"schema":         map[string]any{payloadFieldType: "object"},
				"strict":         true,
			},
		},
		"input": []any{
			map[string]any{payloadFieldRole: messageRoleUser, payloadFieldContent: "search please"},
		},
	}

	assertStructureEqual(t, got, want)
}

func TestBuildStreamRequestBodyMapsDeveloperAndUnknownRole(t *testing.T) {
	client := newGoldenStreamClient(t)

	req := &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: "Developer", Content: "stay terse"},
			{Role: "TOOL", Content: "tool output"},
		},
	}

	raw, err := client.buildStreamRequestBody(req)
	if err != nil {
		t.Fatalf("buildStreamRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	input, ok := got["input"].([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want 2 items", got["input"])
	}

	first := testutil.AssertType[map[string]any](t, "first", input[0])

	if first[payloadFieldRole] != messageRoleDeveloper {
		t.Fatalf("first role = %#v, want %q", first[payloadFieldRole], messageRoleDeveloper)
	}

	second := testutil.AssertType[map[string]any](t, "second", input[1])

	if second[payloadFieldRole] != messageRoleUser {
		t.Fatalf("second role = %#v, want %q", second[payloadFieldRole], messageRoleUser)
	}
}

func TestBuildStreamRequestBodyEmptyRoleDefaultsToUser(t *testing.T) {
	client := newGoldenStreamClient(t)

	req := &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: "   ", Content: "no role"},
		},
	}

	raw, err := client.buildStreamRequestBody(req)
	if err != nil {
		t.Fatalf("buildStreamRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	input := testutil.AssertType[[]any](t, "input", got["input"])

	if len(input) != 1 {
		t.Fatalf("input = %#v, want single item", got["input"])
	}

	item := testutil.AssertType[map[string]any](t, "item", input[0])

	if item[payloadFieldRole] != messageRoleUser {
		t.Fatalf("role = %#v, want %q", item[payloadFieldRole], messageRoleUser)
	}
}

func TestBuildStreamRequestBodyDropsEmptyContent(t *testing.T) {
	client := newGoldenStreamClient(t)

	req := &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: messageRoleUser, Content: "   "},
			{Role: messageRoleAssistant, Content: "kept"},
		},
	}

	raw, err := client.buildStreamRequestBody(req)
	if err != nil {
		t.Fatalf("buildStreamRequestBody error = %v", err)
	}

	got := marshalToStructure(t, raw)

	input := testutil.AssertType[[]any](t, "input", got["input"])

	if len(input) != 1 {
		t.Fatalf("input = %#v, want single item after dropping blank content", got["input"])
	}

	item := testutil.AssertType[map[string]any](t, "item", input[0])

	if item[payloadFieldContent] != "kept" {
		t.Fatalf("content = %#v, want %q", item[payloadFieldContent], "kept")
	}
}

func TestBuildStreamRequestBodyNilClient(t *testing.T) {
	var client *Client

	if _, err := client.buildStreamRequestBody(&ai.CompletionRequest{}); err == nil {
		t.Fatal("buildStreamRequestBody(nil client) error = nil, want error")
	}
}

func TestBuildStreamRequestBodyNilRequest(t *testing.T) {
	client := newGoldenStreamClient(t)

	raw, err := client.buildStreamRequestBody(nil)
	if err != nil {
		t.Fatalf("buildStreamRequestBody(nil req) error = %v", err)
	}

	got := marshalToStructure(t, raw)

	input, ok := got["input"].([]any)
	if !ok || len(input) != 0 {
		t.Fatalf("input = %#v, want empty list for nil request", got["input"])
	}

	if got["model"] != goldenDefaultModel {
		t.Fatalf("model = %#v, want default %q", got["model"], goldenDefaultModel)
	}
}

func TestConvertRawMessagesAttachesImagesToLastUser(t *testing.T) {
	messages := []ai.Message{
		{Role: messageRoleUser, Content: "earlier"},
		{Role: messageRoleAssistant, Content: "reply"},
		{Role: messageRoleUser, Content: "latest"},
	}

	out := convertRawMessages(messages, ai.ImageGenerationInputImage{URL: "https://img.example/a.png"})
	if len(out) != 3 {
		t.Fatalf("len(out) = %d, want 3", len(out))
	}

	last := out[2]
	if last[payloadFieldRole] != messageRoleUser {
		t.Fatalf("last role = %#v, want %q", last[payloadFieldRole], messageRoleUser)
	}

	content, ok := last[payloadFieldContent].([]map[string]any)
	if !ok || len(content) != 2 {
		t.Fatalf("last content = %#v, want text+image items", last[payloadFieldContent])
	}

	if content[0][payloadFieldType] != payloadTypeInputText || content[0]["text"] != "latest" {
		t.Fatalf("first content item = %#v, want input_text 'latest'", content[0])
	}

	for i := range 2 {
		if _, isList := out[i][payloadFieldContent].([]map[string]any); isList {
			t.Fatalf("message %d should keep plain string content, got %#v", i, out[i][payloadFieldContent])
		}
	}
}

func TestConvertRawMessagesImageOnlyFallback(t *testing.T) {
	out := convertRawMessages(nil, ai.ImageGenerationInputImage{URL: "https://img.example/only.png"})
	if len(out) != 1 {
		t.Fatalf("len(out) = %d, want single image-only message", len(out))
	}

	item := out[0]
	if item[payloadFieldRole] != messageRoleUser {
		t.Fatalf("role = %#v, want %q", item[payloadFieldRole], messageRoleUser)
	}

	content, ok := item[payloadFieldContent].([]map[string]any)
	if !ok || len(content) != 1 {
		t.Fatalf("content = %#v, want single image item", item[payloadFieldContent])
	}
}

func TestConvertRawMessagesNoImagesNoFallback(t *testing.T) {
	out := convertRawMessages([]ai.Message{{Role: messageRoleUser, Content: "text only"}})
	if len(out) != 1 {
		t.Fatalf("len(out) = %d, want 1", len(out))
	}

	if _, isList := out[0][payloadFieldContent].([]map[string]any); isList {
		t.Fatalf("content = %#v, want plain string", out[0][payloadFieldContent])
	}
}
