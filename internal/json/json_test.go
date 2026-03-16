package json

import (
	"bytes"
	"testing"
)

type samplePayload struct {
	Name  string `json:"name"`
	Count int    `json:"count"`
}

func TestMarshalUnmarshal(t *testing.T) {
	t.Parallel()

	raw, err := Marshal(samplePayload{Name: "alice", Count: 3})
	if err != nil {
		t.Fatalf("Marshal() error = %v", err)
	}

	var decoded samplePayload
	if err := Unmarshal(raw, &decoded); err != nil {
		t.Fatalf("Unmarshal() error = %v", err)
	}

	if decoded != (samplePayload{Name: "alice", Count: 3}) {
		t.Fatalf("decoded = %#v, want %#v", decoded, samplePayload{Name: "alice", Count: 3})
	}
}

func TestNewEncoderNewDecoder(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer
	if err := NewEncoder(&buf).Encode(samplePayload{Name: "bob", Count: 5}); err != nil {
		t.Fatalf("Encode() error = %v", err)
	}

	var decoded samplePayload
	if err := NewDecoder(&buf).Decode(&decoded); err != nil {
		t.Fatalf("Decode() error = %v", err)
	}

	if decoded != (samplePayload{Name: "bob", Count: 5}) {
		t.Fatalf("decoded = %#v, want %#v", decoded, samplePayload{Name: "bob", Count: 5})
	}
}
