package gemini

import (
	"reflect"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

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

	properties := schema["properties"].(map[string]any)
	if properties["title"].(map[string]any)["maxLength"] != memcapture.MaxTitleRunes ||
		properties["summary"].(map[string]any)["maxLength"] != memcapture.MaxSummaryRunes ||
		properties[fieldBody].(map[string]any)["maxLength"] != memcapture.MaxBodyRunes {
		t.Fatalf("schema limits = %#v", properties)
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
		Importance: 0.9,
	})
	if !ok {
		t.Fatal("normalizeMemoryCandidate() ok = false, want true")
	}

	want := MemoryCandidate{
		Title:      "Preferred Language",
		Summary:    "답변은 한국어를 선호함",
		Body:       "한국어로 답변받고 싶어함",
		Tags:       []string{"language", "preference"},
		Importance: 0.9,
	}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("normalizeMemoryCandidate() = %#v, want %#v", got, want)
	}

	if _, ok := normalizeMemoryCandidate(&MemoryCandidate{Title: "", Summary: "x", Body: "y"}); ok {
		t.Fatal("normalizeMemoryCandidate() accepted empty title candidate")
	}

	if _, ok := normalizeMemoryCandidate(&MemoryCandidate{Title: "t", Summary: "s", Body: "b", Importance: 1.2}); ok {
		t.Fatal("normalizeMemoryCandidate() accepted out-of-range importance")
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
