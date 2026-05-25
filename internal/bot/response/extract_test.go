package response

import "testing"

func TestExtractObjectCandidates(t *testing.T) {
	t.Parallel()

	raw := `prefix {"a":{"b":"brace } in string","escaped":"quote \" ok"}} middle {"c":2} suffix`
	got := extractObjectCandidates(raw)
	want := []string{
		`{"a":{"b":"brace } in string","escaped":"quote \" ok"}}`,
		`{"c":2}`,
	}

	if len(got) != len(want) {
		t.Fatalf("extractObjectCandidates() len = %d, want %d: %#v", len(got), len(want), got)
	}

	for i := range want {
		if got[i] != want[i] {
			t.Fatalf("extractObjectCandidates()[%d] = %q, want %q", i, got[i], want[i])
		}
	}
}

func TestExtractObjectCandidatesReturnsSingleMatch(t *testing.T) {
	t.Parallel()

	got := extractObjectCandidates(`noise {"state":{"turn":1}} tail`)
	if len(got) == 0 {
		t.Fatal("extractObjectCandidates() returned empty, want at least one")
	}

	if got[0] != `{"state":{"turn":1}}` {
		t.Fatalf("extractObjectCandidates()[0] = %q", got[0])
	}
}

func TestExtractObjectCandidatesRejectsMalformed(t *testing.T) {
	t.Parallel()

	got := extractObjectCandidates(`noise {"state":`)
	if len(got) != 0 {
		t.Fatalf("extractObjectCandidates() = %#v, want empty", got)
	}
}
