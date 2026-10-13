package vertexai

import (
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/http/httptest"
	"slices"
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
