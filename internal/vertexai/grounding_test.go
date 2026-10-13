package vertexai

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"slices"
	"strconv"
	"sync/atomic"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func nativeSearchResponse(finish genai.FinishReason) *genai.GenerateContentResponse {
	response := responseChunk(`{"answer":"verified answer"}`, finish)

	response.Candidates[0].GroundingMetadata = &genai.GroundingMetadata{
		WebSearchQueries: []string{"first query", "second query"},
		GroundingChunks: []*genai.GroundingChunk{
			{Web: &genai.GroundingChunkWeb{Title: "Official", URI: "https://example.com/official"}},
			{Web: &genai.GroundingChunkWeb{Title: "Unsafe", URI: "http://example.com/unsafe"}},
			{Web: &genai.GroundingChunkWeb{Title: "duplicate", URI: "https://example.com/official"}},
		},
	}

	return response
}

func TestNativeSearchNormalizesObservedCitations(t *testing.T) {
	t.Parallel()

	for _, stream := range []bool{false, true} {
		t.Run(strconv.FormatBool(stream), func(t *testing.T) {
			t.Parallel()

			terminal := nativeSearchResponse(genai.FinishReasonStop)
			models := &stubModels{generateResponse: terminal, streamResponses: []streamItem{{response: terminal}}}
			client := newClient(models, testVertexModel, 1)
			req := textRequest()

			req.AllowWebSearch = true

			var (
				result cliproxy.CompletionResult
				err    error
			)

			if stream {
				result, err = client.CompleteStream(t.Context(), req, nil)
			} else {
				result, err = client.Complete(t.Context(), req)
			}

			want := cliproxy.CitationMetadata{{Title: "Official", URL: "https://example.com/official"}}
			if err != nil || result.WebSearchCalls != 2 || !slices.Equal(result.Citations, want) || !result.AdditionalCostUnknown {
				t.Fatalf("native completion = %+v, %v", result, err)
			}
		})
	}
}

func TestNativeSearchRequirementAndCutoffAreNotSilentSuccess(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name        string
		response    *genai.GenerateContentResponse
		require     bool
		wantError   bool
		wantQueries int
	}{
		{name: "optional search not used", response: responseChunk("stable answer", genai.FinishReasonStop)},
		{name: "required search not used", response: responseChunk("unverified answer", genai.FinishReasonStop), require: true, wantError: true},
		{name: "cutoff with search metadata", response: nativeSearchResponse(genai.FinishReasonMaxTokens), require: true, wantError: true, wantQueries: 2},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			client := newClient(&stubModels{streamResponses: []streamItem{{response: tc.response}}}, testVertexModel, 1)
			req := textRequest()

			req.AllowWebSearch = true
			req.RequireWebSearch = tc.require

			result, err := client.CompleteStream(t.Context(), req, nil)
			if (err != nil) != tc.wantError || tc.wantError && !errors.Is(err, ErrInvalidResponse) {
				t.Fatalf("CompleteStream() error = %v, want invalid=%t", err, tc.wantError)
			}

			if len(result.Citations) != 0 || result.WebSearchCalls != tc.wantQueries {
				t.Fatalf("incomplete evidence or observed usage was not preserved: %+v", result)
			}
		})
	}
}

func TestNativeSearchDisableRetriesHonorsSingleHTTPAttempt(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		calls.Add(1)
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusServiceUnavailable)

		if _, err := w.Write([]byte(`{"error":{"code":503,"status":"UNAVAILABLE","message":"temporary failure"}}`)); err != nil {
			t.Error(err)
		}
	}))
	t.Cleanup(server.Close)

	sdk, err := genai.NewClient(t.Context(), &genai.ClientConfig{
		Backend: genai.BackendVertexAI, APIKey: "test-key", HTTPClient: server.Client(),
		HTTPOptions: genai.HTTPOptions{BaseURL: server.URL, APIVersion: "v1", RetryOptions: &genai.HTTPRetryOptions{Attempts: new(int32(2)), InitialDelay: new(0.001)}},
	})
	if err != nil {
		t.Fatal(err)
	}

	client := newClient(sdk.Models, testVertexModel, 1)
	req := textRequest()

	req.AllowWebSearch = true
	req.DisableRetries = true

	_, err = client.CompleteStream(t.Context(), req, nil)
	if !errors.Is(err, ErrProviderRequest) || calls.Load() != 1 {
		t.Fatalf("error=%v HTTP attempts=%d, want provider failure after one attempt", err, calls.Load())
	}
}
