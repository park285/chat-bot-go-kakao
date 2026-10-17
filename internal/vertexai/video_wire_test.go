package vertexai

import (
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/http/httptest"
	"slices"
	"strings"
	"sync/atomic"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestNativeVideoAndWebEvidenceRemainSeparate(t *testing.T) {
	t.Parallel()

	for _, stream := range []bool{false, true} {
		t.Run(fmt.Sprint(stream), func(t *testing.T) {
			t.Parallel()

			terminal := nativeSearchResponse(genai.FinishReasonStop)

			terminal.UsageMetadata = videoUsage(3037)

			client := newClient(&stubModels{generateResponse: terminal, streamResponses: []streamItem{{response: terminal}}}, testVertexModel, 1)
			req := videoRequest()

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

			if err != nil || !slices.Equal(result.InputVideoURLs, []string{testVideoURL}) || result.WebSearchCalls != 2 || !result.AdditionalCostUnknown {
				t.Fatalf("combined completion = %+v, %v", result, err)
			}

			if len(result.Citations) != 1 || result.Citations[0].URL != "https://example.com/official" {
				t.Fatalf("web sources contain video receipt: %+v", result.Citations)
			}
		})
	}
}

func TestNativeVideoDisableRetriesForEveryProviderOperation(t *testing.T) {
	t.Parallel()

	for _, operation := range []string{"complete", "stream", "count"} {
		t.Run(operation, func(t *testing.T) {
			t.Parallel()

			var attempts atomic.Int32

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				attempts.Add(1)
				w.Header().Set("Content-Type", "application/json")
				w.WriteHeader(http.StatusServiceUnavailable)

				if _, err := io.WriteString(w, `{"error":{"code":503,"status":"UNAVAILABLE","message":"temporary failure"}}`); err != nil {
					t.Error(err)
				}
			}))
			t.Cleanup(server.Close)

			sdk, err := genai.NewClient(t.Context(), &genai.ClientConfig{
				Backend: genai.BackendVertexAI, APIKey: "test-key", HTTPClient: server.Client(),
				HTTPOptions: genai.HTTPOptions{
					BaseURL: server.URL, APIVersion: "v1",
					RetryOptions: &genai.HTTPRetryOptions{Attempts: new(int32(2)), InitialDelay: new(0.001)},
				},
			})
			if err != nil {
				t.Fatal(err)
			}

			client := newClient(sdk.Models, testVertexModel, 1)
			req := videoRequest()

			req.DisableRetries = true

			switch operation {
			case "complete":
				_, err = client.Complete(t.Context(), req)
			case "stream":
				_, err = client.CompleteStream(t.Context(), req, nil)
			case "count":
				_, err = client.CountInputTokens(t.Context(), req)
			}

			if !errors.Is(err, ErrProviderRequest) || attempts.Load() != 1 {
				t.Fatalf("error=%v, provider attempts=%d; want one failed attempt", err, attempts.Load())
			}
		})
	}
}

func TestCompleteStreamSDKSingleAttemptContracts(t *testing.T) {
	t.Parallel()

	const (
		metadata   = `{"modelVersion":"observed-model","usageMetadata":{"promptTokenCount":3100,"candidatesTokenCount":2,"totalTokenCount":3102,"promptTokensDetails":[{"modality":"VIDEO","tokenCount":3037}]}}`
		checkpoint = `{"candidates":[{"content":{"role":"model","parts":[{"text":"partial"}]},"continuationToken":"Y2hlY2twb2ludA==","groundingMetadata":{"webSearchQueries":["first query","second query"],"groundingChunks":[{"web":{"title":"Official","uri":"https://example.com/stream-fixture"}}]}}]}`
		stop       = `{"candidates":[{"content":{"role":"model","parts":[{"text":" answer"}]},"finishReason":"STOP"}]}`
	)

	for _, input := range []struct {
		name    string
		request func() *cliproxy.CompletionRequest
	}{
		{name: "native_search", request: textRequest},
		{name: "native_video", request: videoRequest},
	} {
		t.Run(input.name, func(t *testing.T) {
			t.Parallel()

			for _, tc := range []struct {
				name   string
				chunks []string
				want   error
				text   string
			}{
				{
					name: "checkpoint_parse_failure",
					chunks: []string{
						metadata, checkpoint,
						`{"private-response-body":`,
					},
					want: ErrProviderRequest, text: "partial",
				},
				{
					name: "continuation_terminal",
					chunks: []string{
						metadata, checkpoint,
						`{"candidates":[{"finishReason":"CONTINUATION","continuationToken":"Y2hlY2twb2ludA=="}]}`,
					},
					want: ErrInvalidResponse, text: "partial",
				},
				{
					name: "null_candidate", chunks: []string{metadata, `{"candidates":[null]}`},
					want: ErrInvalidResponse,
				},
				{
					name: "metadata_then_stop", chunks: []string{metadata, checkpoint, stop},
					text: "partial answer",
				},
			} {
				t.Run(tc.name, func(t *testing.T) {
					t.Parallel()

					client, calls := newStreamSDKFixture(t, tc.chunks)
					req := input.request()

					req.RequireWebSearch = true
					req.DisableRetries = true

					firstTokens := 0
					result, err := client.CompleteStream(t.Context(), req, func() { firstTokens++ })

					if !errors.Is(err, tc.want) || calls.Load() != 1 {
						t.Fatalf("CompleteStream() error=%v, HTTP attempts=%d; want %v after one attempt", err, calls.Load(), tc.want)
					}

					if err != nil && strings.Contains(err.Error(), "private-response-body") {
						t.Fatalf("provider body escaped error sanitization: %v", err)
					}

					assertStreamSDKResult(t, result, req, tc.text, tc.want == nil, firstTokens)
				})
			}
		})
	}
}

func newStreamSDKFixture(t *testing.T, chunks []string) (*Client, *atomic.Int32) {
	t.Helper()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		attempt := calls.Add(1)

		if r.Method != http.MethodPost || !strings.HasSuffix(r.URL.Path, ":streamGenerateContent") || r.URL.Query().Get("alt") != "sse" {
			t.Errorf("unexpected streaming request: %s %s", r.Method, r.URL.RequestURI())
		}

		w.Header().Set("Content-Type", "text/event-stream")

		if attempt > 1 {
			// A hidden continuation must fail the request-count assertion, not hang the test.
			if _, err := io.WriteString(w, "data: {\"modelVersion\":\"unexpected-model\",\"candidates\":[{\"content\":{\"role\":\"model\",\"parts\":[{\"text\":\"unexpected continuation\"}]},\"finishReason\":\"STOP\"}]}\n\n"); err != nil {
				t.Error(err)
			}

			return
		}

		for _, chunk := range chunks {
			if _, err := fmt.Fprintf(w, "data: %s\n\n", chunk); err != nil {
				t.Error(err)

				return
			}

			if err := http.NewResponseController(w).Flush(); err != nil {
				t.Error(err)

				return
			}
		}
	}))
	t.Cleanup(server.Close)

	sdk, err := genai.NewClient(t.Context(), &genai.ClientConfig{
		Backend: genai.BackendVertexAI, APIKey: "test-key", HTTPClient: server.Client(),
		HTTPOptions: genai.HTTPOptions{
			BaseURL: server.URL, APIVersion: "v1",
			RetryOptions: &genai.HTTPRetryOptions{Attempts: new(int32(2)), InitialDelay: new(0.001)},
		},
	})
	if err != nil {
		t.Fatal(err)
	}

	return newClient(sdk.Models, testVertexModel, 1), &calls
}

func assertStreamSDKResult(t *testing.T, result cliproxy.CompletionResult, req *cliproxy.CompletionRequest, text string, success bool, firstTokens int) {
	t.Helper()

	wantFirstTokens, wantQueries := 0, 0

	if text != "" {
		wantFirstTokens, wantQueries = 1, 2
	}

	if result.Text != text || result.Model != "observed-model" || firstTokens != wantFirstTokens {
		t.Fatalf("result=%+v, first tokens=%d; want original response identity/text %q and %d first token", result, firstTokens, text, wantFirstTokens)
	}

	if result.Usage != (cliproxy.TokenUsage{InputTokens: 3100, OutputTokens: 2, TotalTokens: 3102}) || result.WebSearchCalls != wantQueries || result.AdditionalCostUnknown != (wantQueries > 0) {
		t.Fatalf("observed usage/search metadata lost: %+v", result)
	}

	if !success {
		if len(result.Citations) != 0 || len(result.InputVideoURLs) != 0 {
			t.Fatalf("failed stream published successful evidence: %+v", result)
		}

		return
	}

	wantCitations := cliproxy.CitationMetadata{{Title: "Official", URL: "https://example.com/stream-fixture"}}
	if !slices.Equal(result.Citations, wantCitations) {
		t.Fatalf("grounded STOP citations = %+v, want %+v", result.Citations, wantCitations)
	}

	var wantVideos []string

	if len(req.InputVideoURLs) > 0 {
		wantVideos = []string{testVideoURL}
	}

	if !slices.Equal(result.InputVideoURLs, wantVideos) {
		t.Fatalf("STOP video receipt = %v, want %v", result.InputVideoURLs, wantVideos)
	}
}
