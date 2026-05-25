package gemini

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

type parseMemoryExtractionTestCase struct {
	name      string
	input     string
	want      []MemoryCandidate
	wantError string
}

type normalizeMemoryCandidatesTestCase struct {
	name       string
	candidates []MemoryCandidate
	want       []MemoryCandidate
}

func parseMemoryExtractionCases() []parseMemoryExtractionTestCase {
	return append(parseMemoryExtractionBasicCases(), parseMemoryExtractionEdgeCases()...)
}

func parseMemoryExtractionBasicCases() []parseMemoryExtractionTestCase {
	return []parseMemoryExtractionTestCase{
		{
			name:  "valid single candidate",
			input: `{"memories":[{"title":"t","body":"b","summary":"s","importance":0.8,"tags":["food"]}]}`,
			want:  []MemoryCandidate{{Title: "t", Body: "b", Summary: "s", Importance: 0.8, Tags: []string{"food"}}},
		},
		{
			name:  "empty memories array",
			input: `{"memories":[]}`,
			want:  nil,
		},
		{
			name:      "invalid json",
			input:     `{broken`,
			wantError: "decode gemini memory candidate",
		},
		{
			name:  "importance clamped",
			input: `{"memories":[{"title":"t","body":"b","summary":"s","importance":1.5,"tags":["food"]}]}`,
			want:  []MemoryCandidate{{Title: "t", Body: "b", Summary: "s", Importance: 1, Tags: []string{"food"}}},
		},
		{
			name:  "blank body skipped",
			input: `{"memories":[{"title":"t","body":"","summary":"s","importance":0.8,"tags":["food"]}]}`,
			want:  []MemoryCandidate{},
		},
	}
}

func parseMemoryExtractionEdgeCases() []parseMemoryExtractionTestCase {
	return []parseMemoryExtractionTestCase{
		{
			name: "duplicates deduped",
			input: `{"memories":[
				{"title":"Title","body":"Body","summary":"first","importance":0.8,"tags":["food"]},
				{"title":" title ","body":" body ","summary":"second","importance":0.2,"tags":["travel"]}
			]}`,
			want: []MemoryCandidate{{Title: "Title", Body: "Body", Summary: "first", Importance: 0.8, Tags: []string{"food"}}},
		},
		{
			name: "max candidates capped at 3",
			input: `{"memories":[
				{"title":"one","body":"body-1","summary":"s1","importance":0.1,"tags":["a"]},
				{"title":"two","body":"body-2","summary":"s2","importance":0.2,"tags":["b"]},
				{"title":"three","body":"body-3","summary":"s3","importance":0.3,"tags":["c"]},
				{"title":"four","body":"body-4","summary":"s4","importance":0.4,"tags":["d"]}
			]}`,
			want: []MemoryCandidate{
				{Title: testContent, Body: "body-1", Summary: "s1", Importance: 0.1, Tags: []string{"a"}},
				{Title: "two", Body: "body-2", Summary: "s2", Importance: 0.2, Tags: []string{"b"}},
				{Title: "three", Body: "body-3", Summary: "s3", Importance: 0.3, Tags: []string{"c"}},
			},
		},
	}
}

func TestParseMemoryExtraction(t *testing.T) {
	t.Parallel()

	tests := parseMemoryExtractionCases()

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			got, err := parseMemoryExtraction(test.input)
			if test.wantError != "" {
				require.Error(t, err)
				assert.ErrorContains(t, err, test.wantError)

				return
			}

			require.NoError(t, err)
			assert.Equal(t, test.want, got)
		})
	}
}

func normalizeMemoryCandidatesCases() []normalizeMemoryCandidatesTestCase {
	return []normalizeMemoryCandidatesTestCase{
		{
			name:       "nil input returns nil",
			candidates: nil,
			want:       nil,
		},
		{
			name: "blank summary skipped",
			candidates: []MemoryCandidate{
				{Title: "valid", Summary: "ok", Body: "body", Importance: 0.4, Tags: []string{testContent}},
				{Title: "skip", Summary: " ", Body: "body", Importance: 0.5, Tags: []string{"two"}},
			},
			want: []MemoryCandidate{{
				Title:      "valid",
				Summary:    "ok",
				Body:       "body",
				Importance: 0.4,
				Tags:       []string{testContent},
			}},
		},
		{
			name: "keeps first three normalized unique candidates",
			candidates: []MemoryCandidate{
				{Title: " One ", Summary: "first", Body: "body-1", Importance: -1, Tags: []string{"B", "a"}},
				{Title: "Two", Summary: "second", Body: "body-2", Importance: 0.2, Tags: []string{"c", "C"}},
				{Title: "three", Summary: "third", Body: "body-3", Importance: 2, Tags: []string{"d"}},
				{Title: "four", Summary: "fourth", Body: "body-4", Importance: 0.4, Tags: []string{"e"}},
			},
			want: []MemoryCandidate{
				{Title: "One", Summary: "first", Body: "body-1", Importance: 0, Tags: []string{"a", "b"}},
				{Title: "Two", Summary: "second", Body: "body-2", Importance: 0.2, Tags: []string{"c"}},
				{Title: "three", Summary: "third", Body: "body-3", Importance: 1, Tags: []string{"d"}},
			},
		},
	}
}

func TestNormalizeMemoryCandidates(t *testing.T) {
	t.Parallel()

	tests := normalizeMemoryCandidatesCases()

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			got := normalizeMemoryCandidates(test.candidates)
			assert.Equal(t, test.want, got)
		})
	}
}
