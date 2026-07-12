package memcapture

import (
	"errors"
	"strings"
	"testing"
)

func TestValidateGuardDocumentBoundaries(t *testing.T) {
	t.Parallel()

	valid := GuardDocument{
		Title:   strings.Repeat("가", MaxTitleRunes),
		Summary: strings.Repeat("나", MaxSummaryRunes),
		Body:    strings.Repeat("다", MaxBodyRunes),
		Tags:    []string{strings.Repeat("라", MaxTagRunes)},
	}
	if err := ValidateGuardDocument(valid); err != nil {
		t.Fatalf("ValidateGuardDocument(valid) error = %v", err)
	}

	tests := []GuardDocument{
		{Title: strings.Repeat("a", MaxTitleRunes+1), Summary: "s", Body: "b"},
		{Title: "t", Summary: strings.Repeat("a", MaxSummaryRunes+1), Body: "b"},
		{Title: "t", Summary: "s", Body: strings.Repeat("a", MaxBodyRunes+1)},
		{Title: "t", Summary: "s", Body: "b", Tags: make([]string, MaxTags+1)},
		{Title: "t", Summary: "s", Body: "b", Tags: []string{strings.Repeat("a", MaxTagRunes+1)}},
	}
	for i, document := range tests {
		if err := ValidateGuardDocument(document); !errors.Is(err, ErrInvalidMemoryDocument) {
			t.Errorf("case %d error = %v, want ErrInvalidMemoryDocument", i, err)
		}
	}
}

func TestMarshalGuardDocumentIncludesTagsInCanonicalOrder(t *testing.T) {
	t.Parallel()

	encoded, err := MarshalGuardDocument(GuardDocument{
		Title: "title", Summary: "summary", Body: "body", Tags: []string{"one", "two"},
	})
	if err != nil {
		t.Fatalf("MarshalGuardDocument() error = %v", err)
	}

	want := `{"title":"title","summary":"summary","body":"body","tags":["one","two"]}`
	if string(encoded) != want {
		t.Fatalf("MarshalGuardDocument() = %s, want %s", encoded, want)
	}
}

func TestValidateImportanceRejectsClampingInputs(t *testing.T) {
	t.Parallel()

	for _, value := range []float64{-0.1, 1.1} {
		if err := ValidateImportance(value); !errors.Is(err, ErrInvalidMemoryDocument) {
			t.Fatalf("ValidateImportance(%v) error = %v", value, err)
		}
	}
}
