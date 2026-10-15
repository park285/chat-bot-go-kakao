package vertexai

import (
	"strconv"
	"strings"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// testGeminiAPIKey는 네트워크 전 검증·생성만 확인하는 가짜 키다.
const testGeminiAPIKey = "gemini-test-key"

func TestCountInputTokensGeminiAPICountsSystemAsLeadingContent(t *testing.T) {
	t.Parallel()

	models := &stubModels{countResponse: &genai.CountTokensResponse{TotalTokens: 77}}
	client := newClient(models, testVertexModel, 1)

	client.countContentsOnly = true

	req := &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: cliproxy.MessageRoleSystem, Content: "system rules"},
			{Role: cliproxy.MessageRoleUser, Content: "user question"},
		},
		AllowWebSearch: true,
		DisableRetries: true,
		ResponseFormat: &cliproxy.ResponseFormat{Schema: map[string]any{"type": "object"}, Strict: true},
	}

	count, err := client.CountInputTokens(t.Context(), req)
	if err != nil || count != 77 {
		t.Fatalf("CountInputTokens() = (%d, %v)", count, err)
	}

	// SDK의 Gemini API 변환기는 이 세 필드가 있으면 요청 전에 오류를 낸다.
	if cfg := models.countCfg; cfg == nil || cfg.SystemInstruction != nil || cfg.Tools != nil || cfg.GenerationConfig != nil || cfg.HTTPOptions == nil {
		t.Fatalf("count config = %#v, want only HTTP options", models.countCfg)
	}

	if len(models.contents) != 2 || models.contents[0].Role != genai.RoleUser || !strings.HasSuffix(models.contents[0].Parts[0].Text, "system rules") || models.contents[1].Parts[0].Text != "user question" {
		t.Fatalf("count contents = %q / %q, want system text first then the user turn", models.contents[0].Parts[0].Text, models.contents[len(models.contents)-1].Parts[0].Text)
	}
}

func TestNewGeminiAPIClientValidatesBeforeNetwork(t *testing.T) {
	t.Parallel()

	for name, tc := range map[string]struct {
		cfg  GeminiAPIConfig
		want string
	}{
		"missing key":      {cfg: GeminiAPIConfig{Model: testVertexModel}, want: "gemini api key is required"},
		"missing model":    {cfg: GeminiAPIConfig{APIKey: testGeminiAPIKey}, want: "gemini api model is required"},
		"invalid thinking": {cfg: GeminiAPIConfig{APIKey: testGeminiAPIKey, Model: testVertexModel, ThinkingLevel: "max"}, want: "thinking level"},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			client, err := NewGeminiAPIClient(t.Context(), tc.cfg)
			if client != nil || err == nil || !strings.Contains(err.Error(), tc.want) {
				t.Fatalf("NewGeminiAPIClient() = (%v, %v), want error containing %q", client, err, tc.want)
			}
		})
	}
}

func TestNewGeminiAPIClientUsesGeminiProviderAndContentsOnlyCount(t *testing.T) {
	t.Parallel()

	client, err := NewGeminiAPIClient(t.Context(), GeminiAPIConfig{APIKey: testGeminiAPIKey, Model: testVertexModel, ThinkingLevel: "high"})
	if err != nil {
		t.Fatalf("NewGeminiAPIClient() error = %v", err)
	}

	if client.provider != providerGemini || client.region != "" || !client.countContentsOnly || !client.observeSearchToolCalls || client.thinkingLevel != genai.ThinkingLevelHigh {
		t.Fatalf("client = provider:%q region:%q contentsOnly:%t observeSearch:%t thinking:%q",
			client.provider, client.region, client.countContentsOnly, client.observeSearchToolCalls, client.thinkingLevel)
	}
}

func TestGeminiAPISearchRequestsServerSideToolCalls(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name    string
		observe bool
		search  bool
		want    bool
	}{
		{name: "gemini api with search", observe: true, search: true, want: true},
		{name: "gemini api without search", observe: true},
		{name: "vertex with search", search: true},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			client := newClient(&stubModels{}, testVertexModel, 1)

			client.observeSearchToolCalls = tc.observe

			req := textRequest()

			req.AllowWebSearch = tc.search

			built, err := client.buildGenerationRequest(req)
			if err != nil {
				t.Fatalf("buildGenerationRequest() error = %v", err)
			}

			got := built.config.ToolConfig != nil && built.config.ToolConfig.IncludeServerSideToolInvocations != nil &&
				*built.config.ToolConfig.IncludeServerSideToolInvocations
			if got != tc.want || !tc.want && built.config.ToolConfig != nil {
				t.Fatalf("tool config = %#v, want server-side tool invocations %t", built.config.ToolConfig, tc.want)
			}
		})
	}
}

// searchToolCallChunk는 Gemini API가 groundingMetadata 없이 server-side 검색 호출만 돌려준 응답이다.
func searchToolCallChunk(finish genai.FinishReason, text string, queries ...any) *genai.GenerateContentResponse {
	response := responseChunk(text, finish)
	call := &genai.Part{ToolCall: &genai.ToolCall{ID: "call_1", ToolType: genai.ToolTypeGoogleSearchWeb, Args: map[string]any{"queries": queries}}}
	result := &genai.Part{ToolResponse: &genai.ToolResponse{ID: "call_1", ToolType: genai.ToolTypeGoogleSearchWeb, Response: map[string]any{"search_suggestions": "<html>"}}}

	response.Candidates[0].Content.Parts = append([]*genai.Part{call, result}, response.Candidates[0].Content.Parts...)

	return response
}

func TestRequiredSearchAcceptsServerSideToolCallWithoutGrounding(t *testing.T) {
	t.Parallel()

	for _, stream := range []bool{false, true} {
		t.Run(strconv.FormatBool(stream), func(t *testing.T) {
			t.Parallel()

			terminal := searchToolCallChunk(genai.FinishReasonStop, "verified answer", "first query", "second query")
			models := &stubModels{
				generateResponse: terminal,
				// stream은 검색 호출 chunk와 본문 chunk가 나뉘어 온다.
				streamResponses: []streamItem{
					{response: searchToolCallChunk(genai.FinishReasonUnspecified, "", "first query", "second query")},
					{response: responseChunk("verified answer", genai.FinishReasonStop)},
				},
			}
			client := newClient(models, testVertexModel, 1)
			req := textRequest()

			req.RequireWebSearch = true

			var (
				result cliproxy.CompletionResult
				err    error
			)

			if stream {
				result, err = client.CompleteStream(t.Context(), req, nil)
			} else {
				result, err = client.Complete(t.Context(), req)
			}

			if err != nil || result.WebSearchCalls != 2 || len(result.Citations) != 0 || !result.AdditionalCostUnknown || result.Text != "verified answer" {
				t.Fatalf("result = %+v, err = %v; want two observed searches without citations", result, err)
			}
		})
	}
}

func TestNativeSearchCallsDoNotDoubleCountGroundingAndToolCalls(t *testing.T) {
	t.Parallel()

	response := nativeSearchResponse(genai.FinishReasonStop)

	response.Candidates[0].Content.Parts = append(searchToolCallChunk(genai.FinishReasonStop, "", "first query").Candidates[0].Content.Parts[:2],
		response.Candidates[0].Content.Parts...)

	client := newClient(&stubModels{generateResponse: response}, testVertexModel, 1)
	req := textRequest()

	req.AllowWebSearch = true

	result, err := client.Complete(t.Context(), req)
	if err != nil || result.WebSearchCalls != 2 || len(result.Citations) != 1 {
		t.Fatalf("result = %+v, err = %v; want grounding query count and citations", result, err)
	}
}
