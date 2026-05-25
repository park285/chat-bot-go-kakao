package gemini

import (
	"errors"
	"math"
	"reflect"
	"strings"
	"testing"

	"google.golang.org/genai"
)

func TestBatchEmbedDocumentsMultipleDocuments(t *testing.T) {
	t.Parallel()

	fake := &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{3, 4}}, {Values: []float32{0, 5}}},
	}}
	client := testClient(t, fake)

	got, err := client.BatchEmbedDocuments(t.Context(), []BatchEmbedInput{
		{Title: " First ", Text: "alpha"},
		{Title: "Second", Text: "beta"},
	})
	if err != nil {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}

	want := [][]float32{{0.6, 0.8}, {0, 1}}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("BatchEmbedDocuments() = %#v, want %#v", got, want)
	}

	if fake.embedConfig == nil || fake.embedConfig.TaskType != taskTypeRetrievalDocument || fake.embedConfig.Title != "" {
		t.Fatalf("embed config = %#v", fake.embedConfig)
	}

	if len(fake.embedContent) != 2 {
		t.Fatalf("embed contents len = %d, want 2", len(fake.embedContent))
	}

	if fake.embedContent[0].Parts[0].Text != "First\nalpha" || fake.embedContent[1].Parts[0].Text != "Second\nbeta" {
		t.Fatalf("embed contents = %#v", fake.embedContent)
	}
}

func TestBatchEmbedDocumentsCountMismatch(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{embedResp: &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 0}}},
	}})

	_, err := client.BatchEmbedDocuments(t.Context(), []BatchEmbedInput{{Title: testContent, Text: "a"}, {Title: "two", Text: "b"}})
	if err == nil || !strings.Contains(err.Error(), "extract batch embeddings") || !strings.Contains(err.Error(), "gemini batch embedding count mismatch") {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}
}

func TestBatchEmbedDocumentsAPIError(t *testing.T) {
	t.Parallel()

	client := testClient(t, &fakeModelAPI{embedErr: errors.New("embed failed")})

	_, err := client.BatchEmbedDocuments(t.Context(), []BatchEmbedInput{{Title: testContent, Text: "a"}, {Title: "two", Text: "b"}})
	if err == nil || !strings.Contains(err.Error(), "gemini batch embed content") || !strings.Contains(err.Error(), "embed failed") {
		t.Fatalf("BatchEmbedDocuments() error = %v", err)
	}
}

func TestExtractGenerateContentText(t *testing.T) {
	t.Parallel()

	resp := &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{
				Parts: []*genai.Part{
					nil,
					{Text: "  first  "},
					{Text: ""},
					{Text: "second"},
				},
			},
		}},
	}

	if got := extractGenerateContentText(resp); got != "first\nsecond" {
		t.Fatalf("extractGenerateContentText() = %q, want %q", got, "first\nsecond")
	}
}

func TestMemoryCandidateSchema(t *testing.T) {
	t.Parallel()

	schema := memoryCandidateSchema()
	if got := schema["type"]; got != "object" {
		t.Fatalf("schema type = %#v, want %q", got, "object")
	}

	if got := schema["additionalProperties"]; got != false {
		t.Fatalf("additionalProperties = %#v, want false", got)
	}

	required, ok := schema["required"].([]string)
	if !ok || len(required) != 5 {
		t.Fatalf("required = %#v", schema["required"])
	}
}

func TestMemoryExtractionSchema(t *testing.T) {
	t.Parallel()

	schema := memoryExtractionSchema()

	properties, ok := schema["properties"].(map[string]any)
	if !ok {
		t.Fatalf("properties type = %T", schema["properties"])
	}

	memories, ok := properties["memories"].(map[string]any)
	if !ok || memories["maxItems"] != maxMemoryCandidates {
		t.Fatalf("memories schema = %#v", properties["memories"])
	}
}

func TestExtractText(t *testing.T) {
	t.Parallel()

	resp := &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content: &genai.Content{
				Parts: []*genai.Part{{Text: " first "}, nil, {Text: ""}, {Text: "second"}},
			},
		}},
	}
	if got := extractText(resp); got != "first\nsecond" {
		t.Fatalf("extractText() = %q, want %q", got, "first\nsecond")
	}

	if got := extractText(nil); got != "" {
		t.Fatalf("extractText(nil) = %q, want empty string", got)
	}
}

func TestNormalizeTags(t *testing.T) {
	t.Parallel()

	got := normalizeTags([]string{" Beta ", "alpha", "ALPHA", "", "beta", "gamma"})

	want := []string{"alpha", "beta", "gamma"}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("normalizeTags() = %#v, want %#v", got, want)
	}

	if got := normalizeTags(nil); got != nil {
		t.Fatalf("normalizeTags(nil) = %#v, want nil", got)
	}
}

func TestGeminiMemoryExtractionSignaturesUseConcreteTypes(t *testing.T) {
	t.Parallel()

	buildPromptsType := reflect.TypeFor[func(c *Client, input *MemoryExtractionInput) (memoryExtractionPrompts, error)]()
	if got := buildPromptsType.In(1); got != reflect.TypeFor[*MemoryExtractionInput]() {
		t.Fatalf("buildMemoryExtractionPrompts input type = %v, want %v", got, reflect.TypeFor[*MemoryExtractionInput]())
	}

	normalizeCandidateType := reflect.TypeFor[func(candidate *MemoryCandidate) (MemoryCandidate, bool)]()
	if got := normalizeCandidateType.In(0); got != reflect.TypeFor[*MemoryCandidate]() {
		t.Fatalf("normalizeMemoryCandidate input type = %v, want %v", got, reflect.TypeFor[*MemoryCandidate]())
	}

	identityType := reflect.TypeFor[func(candidate *MemoryCandidate) string]()
	if got := identityType.In(0); got != reflect.TypeFor[*MemoryCandidate]() {
		t.Fatalf("memoryCandidateIdentity input type = %v, want %v", got, reflect.TypeFor[*MemoryCandidate]())
	}
}

func TestNormalizeMemoryCandidate(t *testing.T) {
	t.Parallel()

	got, ok := normalizeMemoryCandidate(&MemoryCandidate{
		Title:      " Preferred Language ",
		Summary:    "답변은 한국어를 선호함",
		Body:       "한국어로 답변받고 싶어함",
		Tags:       []string{" Preference ", "LANGUAGE"},
		Importance: 1.2,
	})
	if !ok {
		t.Fatal("normalizeMemoryCandidate() ok = false, want true")
	}

	want := MemoryCandidate{
		Title:      "Preferred Language",
		Summary:    "답변은 한국어를 선호함",
		Body:       "한국어로 답변받고 싶어함",
		Tags:       []string{"language", "preference"},
		Importance: 1,
	}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("normalizeMemoryCandidate() = %#v, want %#v", got, want)
	}

	if _, ok := normalizeMemoryCandidate(&MemoryCandidate{Title: "", Summary: "x", Body: "y"}); ok {
		t.Fatal("normalizeMemoryCandidate() accepted empty title candidate")
	}
}

func TestMemoryCandidateIdentity(t *testing.T) {
	t.Parallel()

	got := memoryCandidateIdentity(&MemoryCandidate{Title: " Preferred Language ", Body: " 한국어로 답변받고 싶어함 "})

	want := "preferred language\n한국어로 답변받고 싶어함"
	if got != want {
		t.Fatalf("memoryCandidateIdentity() = %q, want %q", got, want)
	}
}

func TestClamp01(t *testing.T) {
	t.Parallel()

	tests := []struct {
		input float64
		want  float64
	}{
		{input: -1, want: 0},
		{input: 0.4, want: 0.4},
		{input: 2, want: 1},
	}
	for _, tt := range tests {
		if got := clamp01(tt.input); got != tt.want {
			t.Fatalf("clamp01(%v) = %v, want %v", tt.input, got, tt.want)
		}
	}
}

func TestNormalizeVector(t *testing.T) {
	t.Parallel()

	got := normalizeVector([]float32{3, 4})
	if len(got) != 2 {
		t.Fatalf("len(normalizeVector()) = %d, want 2", len(got))
	}

	if math.Abs(float64(got[0]-0.6)) > 1e-6 || math.Abs(float64(got[1]-0.8)) > 1e-6 {
		t.Fatalf("normalizeVector() = %#v", got)
	}

	zero := normalizeVector([]float32{0, 0})
	if !reflect.DeepEqual(zero, []float32{0, 0}) {
		t.Fatalf("normalizeVector(zero) = %#v", zero)
	}
}
