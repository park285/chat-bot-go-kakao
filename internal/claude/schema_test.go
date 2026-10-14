package claude

import (
	jsonv2 "encoding/json/v2"
	"fmt"
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestOutputSchemaAcceptsProductionSchemas(t *testing.T) {
	t.Parallel()

	botSchema, err := os.ReadFile(filepath.Join("..", "..", "configs", "schemas", "bot.json"))
	if err != nil {
		t.Fatalf("read bot schema: %v", err)
	}

	for name, raw := range map[string][]byte{"bot": botSchema, "memoryv2 patch": memoryv2.PatchSchemaJSON} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			var schema map[string]any

			if err := jsonv2.Unmarshal(raw, &schema); err != nil {
				t.Fatalf("decode schema: %v", err)
			}

			got, err := outputSchema(schema)
			if err != nil {
				t.Fatalf("outputSchema() error = %v", err)
			}

			encoded, err := jsonv2.Marshal(got)
			if err != nil {
				t.Fatalf("encode transformed schema: %v", err)
			}

			// Claude가 400으로 거절하는 키워드와 SDK가 파싱하지 못하는 타입 배열이 남으면 안 된다.
			for _, rejected := range []string{`"maxItems":`, `"maxLength":`, `"minLength":`, `"minimum":`, `"type":[`} {
				if strings.Contains(string(encoded), rejected) {
					t.Fatalf("transformed schema still contains %s: %s", rejected, encoded)
				}
			}
		})
	}
}

func TestTypeUnionsToAnyOfSplitsNullableObject(t *testing.T) {
	t.Parallel()

	original := map[string]any{
		"description": "goal",
		typeKey:       []any{"object", "null"},
		"required":    []any{textKey},
		"properties":  map[string]any{textKey: map[string]any{typeKey: []any{"string", "null"}}},
	}

	got := fmt.Sprint(typeUnionsToAnyOf(original))
	want := "map[anyOf:[map[properties:map[text:map[anyOf:[map[type:string] map[type:null]]]] required:[text] type:object] map[type:null]] description:goal]"

	if got != want {
		t.Fatalf("typeUnionsToAnyOf() = %s\nwant %s", got, want)
	}

	if _, ok := original[typeKey].([]any); !ok {
		t.Fatal("typeUnionsToAnyOf mutated the shared schema")
	}
}
