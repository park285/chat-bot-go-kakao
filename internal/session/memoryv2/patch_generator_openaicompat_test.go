package memoryv2

import (
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/openaicompattest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const openaicompatStructuredOutputResponse = `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{}","annotations":[]}]}],"usage":{"input_tokens":123,"input_tokens_details":{"cached_tokens":7},"output_tokens":45,"output_tokens_details":{"reasoning_tokens":11},"total_tokens":168}}`

func TestStructuredPatchGeneratorSendsStrictSchemaThroughOpenAIClient(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertStructuredOutputRequest(t, r)

		testutil.WriteResponsesCompleted(t, w, openaicompatStructuredOutputResponse)
	}))
	defer server.Close()

	client := openaicompattest.NewClient(t, server.URL+"/v1", "api-key", "gpt-test", "low", &openaicompat.ClientOptions{Timeout: time.Second})
	generator := newTestPatchGenerator(t, client, EmbeddedPromptRenderer{}, "gpt-test", PatchSchemaJSON)

	if _, err := generator.GeneratePatch(t.Context(), PatchGenInput{}); err != nil {
		t.Fatalf("GeneratePatch() error = %v", err)
	}
}

func assertStructuredOutputRequest(t *testing.T, r *http.Request) {
	t.Helper()

	var body map[string]any

	if err := jsonv2.UnmarshalRead(r.Body, &body); err != nil {
		t.Fatalf("Decode(request body) error = %v", err)
	}

	text, ok := body["text"].(map[string]any)
	if !ok {
		t.Fatalf("text = %#v, want object", body["text"])
	}

	format, ok := text["format"].(map[string]any)
	if !ok {
		t.Fatalf("text.format = %#v, want object", text["format"])
	}

	if got := format["name"]; got != "session_memory_patch" {
		t.Fatalf("text.format.name = %#v, want %#v", got, "session_memory_patch")
	}

	if got := format["strict"]; got != true {
		t.Fatalf("text.format.strict = %#v, want %#v", got, true)
	}

	schema, ok := format["schema"].(map[string]any)
	if !ok || schema["type"] != "object" {
		t.Fatalf("text.format.schema = %#v, want object schema", format["schema"])
	}
}
