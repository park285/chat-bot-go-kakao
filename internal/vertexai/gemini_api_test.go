package vertexai

import (
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/http/httptest"
	"strconv"
	"strings"
	"sync/atomic"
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

// SDK의 Gemini API 응답 변환기는 candidates:[null]에서 panic한다. 실제 SDK 소비 경로에서 이 응답이
// 단일 요청의 정상 오류로 끝나고, stream이면 앞서 관측한 text·model·usage를 보존하는지 확인한다.
func TestGeminiAPINullCandidateEndsAsInvalidResponse(t *testing.T) {
	t.Parallel()

	const (
		metadata = `{"modelVersion":"observed-model","usageMetadata":{"promptTokenCount":5,"candidatesTokenCount":2,"totalTokenCount":7}}`
		prefix   = `{"candidates":[{"content":{"role":"model","parts":[{"text":"partial"}]}}]}`
		stop     = `{"candidates":[{"content":{"role":"model","parts":[{"text":" answer"}]},"finishReason":"STOP"}]}`
		null     = `{"candidates":[null]}`
	)

	for _, tc := range []struct {
		name   string
		stream bool
		chunks []string
		want   error
		text   string
	}{
		{name: "unary_null_candidate", chunks: []string{null}, want: ErrInvalidResponse},
		{name: "unary_stop", chunks: []string{strings.Replace(stop, " answer", "answer", 1)}, text: "answer"},
		{name: "stream_null_candidate", stream: true, chunks: []string{metadata, null}, want: ErrInvalidResponse},
		{name: "stream_prefix_then_null_candidate", stream: true, chunks: []string{metadata, prefix, null}, want: ErrInvalidResponse, text: "partial"},
		{name: "stream_prefix_then_stop", stream: true, chunks: []string{metadata, prefix, stop}, text: "partial answer"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			client, calls := newGeminiAPISDKFixture(t, tc.stream, tc.chunks)
			req := textRequest()

			req.DisableRetries = true

			var (
				result      cliproxy.CompletionResult
				err         error
				firstTokens int
			)

			if tc.stream {
				result, err = client.CompleteStream(t.Context(), req, func() { firstTokens++ })
			} else {
				result, err = client.Complete(t.Context(), req)
			}

			if !errors.Is(err, tc.want) || calls.Load() != 1 {
				t.Fatalf("error=%v, HTTP attempts=%d; want %v after one attempt", err, calls.Load(), tc.want)
			}

			if result.Text != tc.text {
				t.Fatalf("text=%q, want %q", result.Text, tc.text)
			}

			if !tc.stream {
				return
			}

			wantFirstTokens := min(len(tc.text), 1)

			if result.Model != "observed-model" || result.Usage != (cliproxy.TokenUsage{InputTokens: 5, OutputTokens: 2, TotalTokens: 7}) || firstTokens != wantFirstTokens {
				t.Fatalf("result=%+v, first tokens=%d; want observed model/usage and %d first token", result, firstTokens, wantFirstTokens)
			}
		})
	}
}

// newGeminiAPISDKFixture는 NewGeminiAPIClient와 같은 옵션의 실제 SDK Gemini API 백엔드를 loopback 서버에 연결한다.
// 숨은 재요청은 같은 응답을 다시 받아 요청 수 단언으로 드러난다.
func newGeminiAPISDKFixture(t *testing.T, stream bool, chunks []string) (*Client, *atomic.Int32) {
	t.Helper()

	var calls atomic.Int32

	operation := map[bool]string{false: ":generateContent", true: ":streamGenerateContent"}[stream]

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		calls.Add(1)

		if r.Method != http.MethodPost || !strings.HasSuffix(r.URL.Path, operation) || r.Header.Get("x-goog-api-key") != testGeminiAPIKey {
			t.Errorf("unexpected Gemini API request: %s %s", r.Method, r.URL.RequestURI())
		}

		if err := writeGeminiAPIChunks(w, stream, chunks); err != nil {
			t.Error(err)
		}
	}))
	t.Cleanup(server.Close)

	sdk, err := genai.NewClient(t.Context(), &genai.ClientConfig{
		Backend: genai.BackendGeminiAPI, APIKey: testGeminiAPIKey, HTTPClient: server.Client(),
		HTTPOptions: genai.HTTPOptions{
			BaseURL: server.URL, APIVersion: apiVersion,
			RetryOptions: &genai.HTTPRetryOptions{Attempts: new(int32(2)), InitialDelay: new(0.001)},
		},
	})
	if err != nil {
		t.Fatal(err)
	}

	client := newClient(sdk.Models, testVertexModel, 1)

	client.provider = providerGemini
	client.countContentsOnly = true
	client.observeSearchToolCalls = true

	return client, &calls
}

func writeGeminiAPIChunks(w http.ResponseWriter, stream bool, chunks []string) error {
	if !stream {
		w.Header().Set("Content-Type", "application/json")

		if _, err := io.WriteString(w, chunks[0]); err != nil {
			return fmt.Errorf("write Gemini API response: %w", err)
		}

		return nil
	}

	w.Header().Set("Content-Type", "text/event-stream")

	for _, chunk := range chunks {
		if _, err := fmt.Fprintf(w, "data: %s\n\n", chunk); err != nil {
			return fmt.Errorf("write Gemini API stream chunk: %w", err)
		}

		if err := http.NewResponseController(w).Flush(); err != nil {
			return fmt.Errorf("flush Gemini API stream chunk: %w", err)
		}
	}

	return nil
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
