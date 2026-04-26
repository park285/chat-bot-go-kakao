package json

import "testing"

func TestExtractObjectCandidates(t *testing.T) {
	t.Parallel()

	raw := `prefix {"a":{"b":"brace } in string","escaped":"quote \" ok"}} middle {"c":2} suffix`
	got := ExtractObjectCandidates(raw)
	want := []string{
		`{"a":{"b":"brace } in string","escaped":"quote \" ok"}}`,
		`{"c":2}`,
	}

	if len(got) != len(want) {
		t.Fatalf("ExtractObjectCandidates() len = %d, want %d: %#v", len(got), len(want), got)
	}

	for i := range want {
		if got[i] != want[i] {
			t.Fatalf("ExtractObjectCandidates()[%d] = %q, want %q", i, got[i], want[i])
		}
	}
}

func TestExtractFirstObject(t *testing.T) {
	t.Parallel()

	got, ok := ExtractFirstObject(`noise {"state":{"turn":1}} tail`)
	if !ok {
		t.Fatal("ExtractFirstObject() ok = false, want true")
	}

	if got != `{"state":{"turn":1}}` {
		t.Fatalf("ExtractFirstObject() = %q", got)
	}
}

func TestExtractFirstObjectRejectsMalformedObject(t *testing.T) {
	t.Parallel()

	got, ok := ExtractFirstObject(`noise {"state":`)
	if ok || got != "" {
		t.Fatalf("ExtractFirstObject() = (%q, %t), want empty false", got, ok)
	}
}
