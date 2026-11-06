package media

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"strings"
	"testing"

	"github.com/park285/iris-client-go/v5/webhook"
)

func TestChunkResponseAcceptsOnlyCanonicalLiteralJSON(t *testing.T) {
	data := []byte("GIF89a")
	raw := `{"chunkBase64":"R0lGODlh","totalLength":6,"mimeType":"image/gif","sha256":"` + sha256Hex(data) + `","eof":true,"mediaCount":1}`

	var response ChunkResponse

	if err := jsonv2.Unmarshal([]byte(raw), &response); err != nil {
		t.Fatalf("Unmarshal(canonical) error = %v", err)
	}

	encoded, err := jsonv2.Marshal(response)
	if err != nil {
		t.Fatalf("Marshal() error = %v", err)
	}

	if string(encoded) != raw {
		t.Fatalf("Marshal() = %s, want literal canonical JSON %s", encoded, raw)
	}

	for _, invalid := range []string{
		`{"base64":"R0lGODlh","totalLength":6,"mimeType":"image/gif","sha256":"` + sha256Hex(data) + `","eof":true,"mediaCount":1}`,
		`{"chunkBase64":"R0lGODlh","totalLength":6,"mimeType":"image/gif","sha256":"` + sha256Hex(data) + `","eof":true}`,
		`{"chunkBase64":"R0lGODlh","totalLength":6,"mimeType":"image/gif","sha256":"` + sha256Hex(data) + `","eof":true,"mediaCount":1,"offset":0}`,
	} {
		if err := jsonv2.Unmarshal([]byte(invalid), &response); !errors.Is(err, ErrInvalidChunkResponse) {
			t.Fatalf("Unmarshal(%s) error = %v, want ErrInvalidChunkResponse", invalid, err)
		}
	}
}

func TestMediaRefRequiresEveryIdentity(t *testing.T) {
	valid := testMediaRef(webhook.MessageTypePhoto, 1)
	if err := valid.Validate(); err != nil {
		t.Fatalf("valid ref rejected: %v", err)
	}

	tests := []struct {
		name   string
		mutate func(*MediaRef)
	}{
		{"version", func(ref *MediaRef) { ref.Version = 0 }},
		{"message ID", func(ref *MediaRef) { ref.MessageID = " " }},
		{"source generation", func(ref *MediaRef) { ref.SourceGenerationID = -1 }},
		{"raw source log", func(ref *MediaRef) { ref.RawSourceLogID = 0 }},
		{"source log", func(ref *MediaRef) { ref.SourceLogID = 0 }},
		{"chat ID", func(ref *MediaRef) { ref.ChatID = "" }},
		{"chat log ID", func(ref *MediaRef) { ref.ChatLogID = "" }},
		{"type", func(ref *MediaRef) { ref.Type = "23" }},
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			ref := valid
			test.mutate(&ref)

			if err := ref.Validate(); !errors.Is(err, ErrInvalidMediaRef) {
				t.Fatalf("Validate() error = %v, want ErrInvalidMediaRef", err)
			}
		})
	}

	legacy := valid

	legacy.SourceGenerationID = 0

	if err := legacy.Validate(); err != nil {
		t.Fatalf("generation 0 ref rejected: %v", err)
	}

	raw, err := jsonv2.Marshal(legacy)
	if err != nil {
		t.Fatalf("Marshal(legacy) error = %v", err)
	}

	var decoded MediaRef

	if err := jsonv2.Unmarshal(raw, &decoded); err != nil {
		t.Fatalf("Unmarshal(generation 0) error = %v", err)
	}

	missingGeneration := strings.Replace(string(raw), `"sourceGenerationId":0,`, "", 1)
	if err := jsonv2.Unmarshal([]byte(missingGeneration), &decoded); !errors.Is(err, ErrInvalidMediaRef) {
		t.Fatalf("Unmarshal(missing sourceGenerationId) error = %v, want ErrInvalidMediaRef", err)
	}
}

func TestMediaRefRejectsNonCanonicalChatIdentity(t *testing.T) {
	tests := []struct {
		name  string
		value string
	}{
		{name: "zero", value: "0"},
		{name: "leading zero", value: "01"},
		{name: "leading whitespace", value: " 11"},
		{name: "trailing whitespace", value: "11 "},
		{name: "sign", value: "+11"},
		{name: "negative", value: "-11"},
		{name: "overflow", value: "9223372036854775808"},
	}
	for _, test := range tests {
		t.Run("chat ID/"+test.name, func(t *testing.T) {
			ref := testMediaRef(webhook.MessageTypePhoto, 1)

			ref.ChatID = test.value

			if err := ref.Validate(); !errors.Is(err, ErrInvalidMediaRef) {
				t.Fatalf("Validate(chat ID=%q) error = %v, want ErrInvalidMediaRef", test.value, err)
			}
		})
		t.Run("chat log ID/"+test.name, func(t *testing.T) {
			ref := testMediaRef(webhook.MessageTypePhoto, 1)

			ref.ChatLogID = test.value

			if err := ref.Validate(); !errors.Is(err, ErrInvalidMediaRef) {
				t.Fatalf("Validate(chat log ID=%q) error = %v, want ErrInvalidMediaRef", test.value, err)
			}
		})
	}
}
