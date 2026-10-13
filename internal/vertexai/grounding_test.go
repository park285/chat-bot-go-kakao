package vertexai

import (
	"context"
	"errors"
	"strconv"
	"strings"
	"testing"

	"google.golang.org/genai"
)

func TestGroundUsesEmbeddedGoogleSearchAndExtractsBoundedMetadata(t *testing.T) {
	t.Parallel()

	terminal := responseChunk(`{"facts":[" 검색 근거 ","두 번째 근거"]}`, genai.FinishReasonStop)

	terminal.Candidates[0].GroundingMetadata = &genai.GroundingMetadata{
		WebSearchQueries: []string{"query one", "query two"},
		SearchEntryPoint: &genai.SearchEntryPoint{RenderedContent: "<style>secret presentation</style>"},
		GroundingChunks: []*genai.GroundingChunk{
			{Web: &genai.GroundingChunkWeb{Title: "Source A", URI: "https://a.example/"}},
			{Web: &genai.GroundingChunkWeb{Title: "Source B", URI: "https://b.example/"}},
			{Web: &genai.GroundingChunkWeb{Title: "Unsafe", URI: "http://unsafe.example/"}},
			{Web: &genai.GroundingChunkWeb{Title: "Source C", URI: "https://c.example/"}},
			{Web: &genai.GroundingChunkWeb{Title: "Source D", URI: "https://d.example/"}},
			{Web: &genai.GroundingChunkWeb{Title: "Source E", URI: "https://e.example/"}},
		},
	}

	models := &stubModels{streamResponses: []streamItem{{response: terminal}}}
	client := newClient(models, testVertexModel, 1)

	const query = "ABM 의 ヤラララ라는 노래에 대해 찾아서 가사를 알려줄래?"

	result, err := client.Ground(t.Context(), query)
	if err != nil {
		t.Fatalf("Ground() error = %v", err)
	}

	if result.Brief != "검색 근거\n두 번째 근거" || result.SearchRequests != 2 || len(result.Sources) != 4 {
		t.Fatalf("Ground() = %#v", result)
	}

	if models.config == nil || len(models.config.Tools) != 1 || models.config.Tools[0].GoogleSearch == nil {
		t.Fatalf("grounding tools = %#v", models.config)
	}

	if models.config.ResponseJsonSchema == nil || models.config.ResponseMIMEType != "application/json" || models.config.MaxOutputTokens != groundingMaxOutputTokens {
		t.Fatalf("grounding response config = %#v", models.config)
	}

	if len(models.contents) != 1 || models.contents[0].Role != genai.RoleUser || len(models.contents[0].Parts) != 1 || models.contents[0].Parts[0].Text != query {
		t.Fatalf("original research query changed: %#v", models.contents)
	}
}

func TestGroundEmptyFactsPreserveObservedSearch(t *testing.T) {
	t.Parallel()

	for _, searches := range []int{0, 1} {
		t.Run(strconv.Itoa(searches), func(t *testing.T) {
			t.Parallel()

			terminal := responseChunk(`{"facts":[]}`, genai.FinishReasonStop)

			terminal.Candidates[0].GroundingMetadata = &genai.GroundingMetadata{WebSearchQueries: make([]string, searches)}

			models := &stubModels{streamResponses: []streamItem{{response: terminal}}}
			client := newClient(models, testVertexModel, 1)

			result, err := client.Ground(t.Context(), " query \n")
			if err != nil || result.SearchRequests != searches || result.Searched() || result.Brief != "" {
				t.Fatalf("Ground() = (%#v, %v)", result, err)
			}

			if models.contents[0].Parts[0].Text != " query \n" {
				t.Fatal("grounding rewrote original request whitespace")
			}
		})
	}
}

func TestGroundRejectsInvalidEvidenceWithoutPartialSalvage(t *testing.T) {
	t.Parallel()

	cases := map[string]string{
		"not JSON":           "private evidence text",
		"missing facts":      `{}`,
		"null object":        `null`,
		"null facts":         `{"facts":null}`,
		"null fact":          `{"facts":["valid",null]}`,
		"empty fact":         `{"facts":[""]}`,
		"blank fact":         `{"facts":[" \n\t "]}`,
		"too many facts":     `{"facts":["a","b","c","d","e"]}`,
		"oversized fact":     `{"facts":["valid","` + strings.Repeat("한", 201) + `"]}`,
		"unknown member":     `{"facts":["valid"],"private":"secret evidence"}`,
		"wrong case":         `{"Facts":["valid"]}`,
		"duplicate member":   `{"facts":[],"facts":["private"]}`,
		"wrong facts type":   `{"facts":"private"}`,
		"wrong fact type":    `{"facts":[7]}`,
		"trailing document":  `{"facts":[]} {"facts":["private"]}`,
		"truncated JSON":     `{"facts":["private"`,
		"invalid UTF8":       "{\"facts\":[\"" + string([]byte{0xff}) + "\"]}",
		"unpaired surrogate": `{"facts":["\ud800"]}`,
	}

	for name, text := range cases {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			terminal := responseChunk(text, genai.FinishReasonStop)

			terminal.Candidates[0].GroundingMetadata = groundingTestMetadata()

			models := &stubModels{streamResponses: []streamItem{{response: terminal}}}
			client := newClient(models, testVertexModel, 1)

			result, err := client.Ground(t.Context(), "query")
			if !errors.Is(err, ErrInvalidResponse) || result.Brief != "" || len(result.Sources) != 0 || result.SearchRequests != 1 {
				t.Fatalf("Ground() = (%#v, %v)", result, err)
			}

			if strings.Contains(err.Error(), "private") || strings.Contains(err.Error(), "secret") {
				t.Fatalf("provider evidence leaked in error: %v", err)
			}
		})
	}
}

func TestGroundAcceptsUnicodeFactBoundaries(t *testing.T) {
	t.Parallel()

	for _, escaped := range []bool{false, true} {
		name, encodedRune := "UTF8", "😀"

		if escaped {
			name, encodedRune = "UTF16 escapes", `\ud83d\ude00`
		}

		t.Run(name, func(t *testing.T) {
			t.Parallel()

			fact := `"  ` + strings.Repeat(encodedRune, 200) + `  "`
			text := `{"facts":[` + strings.Join([]string{fact, fact, fact, fact}, ",") + `]}`
			models := &stubModels{streamResponses: []streamItem{{response: responseChunk(text, genai.FinishReasonStop)}}}
			client := newClient(models, testVertexModel, 1)

			result, err := client.Ground(t.Context(), "query")
			wantFact := strings.Repeat("😀", 200)
			want := strings.Join([]string{wantFact, wantFact, wantFact, wantFact}, "\n")

			if err != nil || result.Brief != want {
				t.Fatalf("Ground() = (%#v, %v)", result, err)
			}
		})
	}
}

func TestGroundBoundsEncodedStreamBeforeParsing(t *testing.T) {
	t.Parallel()

	const document = `{"facts":["valid"]}`

	for _, over := range []bool{false, true} {
		name, padding := "at limit", groundingMaxResponseBytes-len(document)

		if over {
			name, padding = "over limit", padding+1
		}

		t.Run(name, func(t *testing.T) {
			t.Parallel()

			terminal := responseChunk(strings.Repeat(" ", padding), genai.FinishReasonStop)

			terminal.Candidates[0].GroundingMetadata = groundingTestMetadata()

			models := &stubModels{streamResponses: []streamItem{
				{response: responseChunk(document, genai.FinishReasonUnspecified)},
				{response: terminal},
			}}
			client := newClient(models, testVertexModel, 1)

			result, err := client.Ground(t.Context(), "query")
			if over {
				if !errors.Is(err, ErrInvalidResponse) || result.Brief != "" || len(result.Sources) != 0 || result.SearchRequests != 1 {
					t.Fatalf("oversized Ground() = (%#v, %v)", result, err)
				}
			} else if err != nil || result.Brief != "valid" {
				t.Fatalf("bounded Ground() = (%#v, %v)", result, err)
			}
		})
	}
}

func TestGroundRejectsCutoffRegardlessOfVisibleTextOrReasoningUsage(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name     string
		text     string
		finish   genai.FinishReason
		thoughts int32
	}{
		{name: "visible cutoff without thinking", text: `{"facts":["valid"]}`, finish: genai.FinishReasonMaxTokens},
		{name: "hidden thinking cutoff", finish: genai.FinishReasonMaxTokens, thoughts: 32768},
		{name: "visible cutoff with thinking", text: `{"facts":["valid"]}`, finish: genai.FinishReasonMaxTokens, thoughts: 30000},
		{name: "safety", text: `{"facts":["valid"]}`, finish: genai.FinishReasonSafety},
		{name: "missing terminal", text: `{"facts":["valid"]}`},
		{name: "empty STOP", finish: genai.FinishReasonStop},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			terminal := responseChunk(tc.text, tc.finish)

			terminal.Candidates[0].GroundingMetadata = groundingTestMetadata()
			terminal.UsageMetadata = &genai.GenerateContentResponseUsageMetadata{PromptTokenCount: 11, CandidatesTokenCount: 7, ThoughtsTokenCount: tc.thoughts}

			models := &stubModels{streamResponses: []streamItem{{response: terminal}}}
			client := newClient(models, testVertexModel, 1)
			recorder := &analyticsRecorder{}

			client.recorder = recorder

			result, err := client.Ground(t.Context(), "query")
			if !errors.Is(err, ErrInvalidResponse) || result.Brief != "" || len(result.Sources) != 0 || result.SearchRequests != 1 {
				t.Fatalf("Ground() = (%#v, %v)", result, err)
			}

			if len(recorder.values) != 1 {
				t.Fatalf("observations = %d", len(recorder.values))
			}

			observation := recorder.values[0]
			if !observation.Usage.Reported || observation.Usage.ReasoningOutput != int64(tc.thoughts) || observation.Usage.Output != int64(7+tc.thoughts) || observation.SearchRequests != 1 {
				t.Fatalf("lost observed cutoff usage: %+v", observation)
			}
		})
	}
}

func TestGroundIgnoresHiddenThoughtsAndPreservesReportedUsage(t *testing.T) {
	t.Parallel()

	thought := responseChunk(strings.Repeat("private thought", groundingMaxResponseBytes), genai.FinishReasonUnspecified)

	thought.Candidates[0].Content.Parts[0].Thought = true

	terminal := responseChunk(`{"facts":["visible evidence"]}`, genai.FinishReasonStop)

	terminal.UsageMetadata = &genai.GenerateContentResponseUsageMetadata{PromptTokenCount: 11, CandidatesTokenCount: 7, ThoughtsTokenCount: 915}

	models := &stubModels{streamResponses: []streamItem{{response: thought}, {response: terminal}}}
	client := newClient(models, testVertexModel, 1)
	recorder := &analyticsRecorder{}

	client.recorder = recorder

	result, err := client.Ground(t.Context(), "query")
	if err != nil || result.Brief != "visible evidence" {
		t.Fatalf("Ground() = (%#v, %v)", result, err)
	}

	if len(recorder.values) != 1 || recorder.values[0].Usage.ReasoningOutput != 915 || recorder.values[0].Usage.Output != 922 {
		t.Fatalf("observations = %+v", recorder.values)
	}
}

func TestGroundPreservesCancellationAndSearchCountWithoutEvidence(t *testing.T) {
	t.Parallel()

	partial := responseChunk(`{"facts":["private`, genai.FinishReasonUnspecified)

	partial.Candidates[0].GroundingMetadata = groundingTestMetadata()

	models := &stubModels{streamResponses: []streamItem{{response: partial}, {err: context.Canceled}}}
	client := newClient(models, testVertexModel, 1)

	result, err := client.Ground(t.Context(), "query")
	if !errors.Is(err, context.Canceled) || result.Brief != "" || len(result.Sources) != 0 || result.SearchRequests != 1 {
		t.Fatalf("Ground() = (%#v, %v)", result, err)
	}
}

func groundingTestMetadata() *genai.GroundingMetadata {
	return &genai.GroundingMetadata{
		WebSearchQueries: []string{"private query"},
		GroundingChunks:  []*genai.GroundingChunk{{Web: &genai.GroundingChunkWeb{Title: "Source", URI: "https://example.com/"}}},
	}
}
