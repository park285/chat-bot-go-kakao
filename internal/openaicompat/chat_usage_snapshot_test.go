package openaicompat

import (
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestChatCompletionUsageSnapshotsAreNotSummed(t *testing.T) {
	for _, test := range []struct {
		name, tail string
		rejected   bool
	}{
		{"duplicate total", `{"prompt_tokens":12,"completion_tokens":5,"total_tokens":17,"prompt_tokens_details":{"cached_tokens":4}}`, false},
		{"contradictory total", `{"prompt_tokens":12,"completion_tokens":6,"total_tokens":18}`, true},
		{"empty tail", `{}`, false},
		{"partial same tail", `{"prompt_tokens":12}`, false},
		{"partial contradictory tail", `{"prompt_tokens":13}`, true},
		{"contradictory cached total", `{"prompt_tokens":12,"completion_tokens":5,"total_tokens":17,"prompt_tokens_details":{"cached_tokens":5}}`, true},
		{"omitted details", `{"prompt_tokens":12,"completion_tokens":5,"total_tokens":17}`, false},
	} {
		t.Run(test.name, func(t *testing.T) {
			recorder := &observationRecorder{}

			var calls atomic.Int64

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				calls.Add(1)

				writeTestSSE(t, w, fmt.Sprintf("data: {\"id\":\"chat-1\",\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\"first\"},\"finish_reason\":\"stop\"}],\"usage\":{\"prompt_tokens\":12,\"completion_tokens\":5,\"total_tokens\":17,\"prompt_tokens_details\":{\"cached_tokens\":4}}}\n\n"+
					"data: {\"id\":\"chat-1\",\"model\":\"deepseek-test\",\"choices\":[],\"usage\":%s}\n\n"+
					"data: [DONE]\n\n", test.tail))
			}))

			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", "", &ClientOptions{Timeout: time.Second, Provider: string(providerDeepSeekChatCompletions), Recorder: recorder})
			result, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "hi"}}})

			if errors.Is(err, ai.ErrMalformedProviderEnvelope) != test.rejected {
				t.Fatalf("Complete error=%v; want malformed=%t", err, test.rejected)
			}

			if result.Usage.InputTokens != 12 || result.Usage.OutputTokens != 5 || result.Usage.TotalTokens != 17 || result.Usage.CachedInput != 4 || !result.UsageReported {
				t.Fatalf("Complete usage=%+v reported=%t; want original request totals", result.Usage, result.UsageReported)
			}

			if (result.Text == "") != test.rejected || calls.Load() != 1 {
				t.Fatalf("Complete text=%q calls=%d; want rejected=%t with one request", result.Text, calls.Load(), test.rejected)
			}

			if len(recorder.observations) != 1 || recorder.observations[0].Usage.Input != 12 || recorder.observations[0].Usage.Output != 5 || recorder.observations[0].Usage.CachedInput != 4 {
				t.Fatalf("observations=%+v; want one original usage receipt", recorder.observations)
			}

			if (recorder.observations[0].Outcome == receiptFailureOutcome) != test.rejected {
				t.Fatalf("observation outcome=%s; want rejected=%t", recorder.observations[0].Outcome, test.rejected)
			}
		})
	}
}
