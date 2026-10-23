package openaicompat

import (
	"bytes"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"os"
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestResponsePayloadKeepsSchemaOrderingStable(t *testing.T) {
	t.Parallel()

	// JSON 구조 비교는 스키마 속성 순서 변화를 놓치므로 실제 운영 스키마의 전송 바이트를 비교한다.
	raw, err := os.ReadFile("../../configs/schemas/bot.json")
	if err != nil {
		t.Fatal(err)
	}

	var schema map[string]any

	require.NoError(t, jsonv2.Unmarshal(raw, &schema))

	client := newGoldenStreamClient(t)
	req := &ai.CompletionRequest{
		Model: goldenPromptCacheModel,
		Messages: []ai.Message{
			{Role: messageRoleDeveloper, Content: "Stable application instructions", CacheBreakpoint: true},
			{Role: messageRoleUser, Content: "Return a short answer."},
		},
		CacheKey:       goldenCacheKey,
		AllowWebSearch: true,
		ResponseFormat: &ai.ResponseFormat{Name: "bot_response", Schema: schema, Strict: true},
	}

	reference, err := client.buildStreamRequestBody(req)
	require.NoError(t, err)

	referenceSchema := responsePayloadSchema(t, reference)

	for _, build := range []struct {
		name string
		body func(*ai.CompletionRequest) ([]byte, error)
	}{
		{name: payloadFieldStream, body: client.buildStreamRequestBody},
		{name: "input_tokens", body: client.buildInputTokenRequestBody},
	} {
		t.Run(build.name, func(t *testing.T) {
			t.Parallel()

			first, err := build.body(req)
			require.NoError(t, err)
			require.Equal(t, referenceSchema, responsePayloadSchema(t, first), "preflight and generation must send the same serialized schema")

			for range 32 {
				body, err := build.body(req)
				if err != nil {
					t.Fatal(err)
				}

				if !bytes.Equal(first, body) {
					t.Fatal("identical requests must preserve serialized schema and prompt ordering")
				}
			}
		})
	}
}

func responsePayloadSchema(t *testing.T, body []byte) jsontext.Value {
	t.Helper()

	var decoded struct {
		Text struct {
			Format struct {
				Schema jsontext.Value `json:"schema"`
			} `json:"format"`
		} `json:"text"`
	}

	require.NoError(t, jsonv2.Unmarshal(body, &decoded))
	require.NotEmpty(t, decoded.Text.Format.Schema, "request must include the production response schema")

	return decoded.Text.Format.Schema
}
