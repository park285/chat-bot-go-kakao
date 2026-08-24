package vertexai

import (
	"errors"
	"testing"

	"google.golang.org/genai"
)

func TestGroundUsesEmbeddedGoogleSearchAndExtractsBoundedMetadata(t *testing.T) {
	t.Parallel()

	terminal := responseChunk("검색 근거", genai.FinishReasonStop)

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
	client := newClient(models, "gemini-3.7-flash", 1)

	result, err := client.Ground(t.Context(), "최신 사실을 확인해줘")
	if err != nil {
		t.Fatalf("Ground() error = %v", err)
	}

	if result.Brief != "검색 근거" || result.SearchRequests != 2 || len(result.Sources) != 4 {
		t.Fatalf("Ground() = %#v", result)
	}

	if models.config == nil || len(models.config.Tools) != 1 || models.config.Tools[0].GoogleSearch == nil {
		t.Fatalf("grounding tools = %#v", models.config)
	}

	if models.config.ResponseJsonSchema != nil || models.config.ResponseMIMEType != "" || models.config.MaxOutputTokens != groundingMaxOutputTokens {
		t.Fatalf("grounding response config = %#v", models.config)
	}

	if models.config.ThinkingConfig == nil || models.config.ThinkingConfig.ThinkingLevel != genai.ThinkingLevelHigh {
		t.Fatalf("grounding thinking config = %#v", models.config.ThinkingConfig)
	}
}

func TestGroundWithoutSearchMetadataReturnsNonSearchedBrief(t *testing.T) {
	t.Parallel()

	models := &stubModels{streamResponses: []streamItem{{
		response: responseChunk("검색이 필요하지 않습니다.", genai.FinishReasonStop),
	}}}
	client := newClient(models, "gemini-3.7-flash", 1)

	result, err := client.Ground(t.Context(), "인사")
	if err != nil {
		t.Fatalf("Ground() error = %v", err)
	}

	if result.SearchRequests != 0 || result.Searched() || result.Brief == "" {
		t.Fatalf("Ground() = %#v", result)
	}
}

func TestGroundPreservesNonStopFailure(t *testing.T) {
	t.Parallel()

	models := &stubModels{streamResponses: []streamItem{{
		response: responseChunk("partial", genai.FinishReasonSafety),
	}}}
	client := newClient(models, "gemini-3.7-flash", 1)

	_, err := client.Ground(t.Context(), "query")
	if !errors.Is(err, ErrInvalidResponse) {
		t.Fatalf("Ground() error = %v", err)
	}
}
