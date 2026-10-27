package generation

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/openaicompattest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type preflightMetrics struct {
	calls   int
	outcome llmmetrics.InputTokenPreflightOutcome
	reason  llmmetrics.InputTokenPreflightReason
}

func (*preflightMetrics) ObserveLLMGeneration(time.Duration, int, int, int) {}

func (m *preflightMetrics) ObserveInputTokenPreflight(outcome llmmetrics.InputTokenPreflightOutcome, reason llmmetrics.InputTokenPreflightReason) {
	m.calls++

	m.outcome, m.reason = outcome, reason
}

func TestInputTokenPreflightHTTPFailuresKeepPolicyAndExposeBoundedReasons(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name    string
		status  int
		body    string
		outcome llmmetrics.InputTokenPreflightOutcome
		reason  llmmetrics.InputTokenPreflightReason
	}{
		{"counted", 200, `{"input_tokens":12}`, llmmetrics.InputTokenPreflightCounted, llmmetrics.InputTokenReasonNone},
		{"invalid assistant content", 400, `{"error":{"code":"invalid_value","message":"private payload"}}`, llmmetrics.InputTokenPreflightSkipped, llmmetrics.InputTokenReasonInvalidRequest},
		{"unknown parameter", 400, `{"error":{"code":"unknown_parameter"}}`, llmmetrics.InputTokenPreflightSkipped, llmmetrics.InputTokenReasonInvalidRequest},
		{"ambiguous bad request", 400, `{"error":{"message":"unsupported but unstructured"}}`, llmmetrics.InputTokenPreflightSkipped, llmmetrics.InputTokenReasonProvider4xx},
		{"not found remains ambiguous", 404, `{}`, llmmetrics.InputTokenPreflightSkipped, llmmetrics.InputTokenReasonNotFound},
		{"invalid unprocessable input", 422, `{"error":{"code":"invalid_type"}}`, llmmetrics.InputTokenPreflightSkipped, llmmetrics.InputTokenReasonInvalidRequest},
		{"rate limited", 429, `{}`, llmmetrics.InputTokenPreflightFailed, llmmetrics.InputTokenReasonRateLimited},
		{"provider failure", 503, `{}`, llmmetrics.InputTokenPreflightFailed, llmmetrics.InputTokenReasonProvider5xx},
		{"invalid response", 200, `{`, llmmetrics.InputTokenPreflightFailed, llmmetrics.InputTokenReasonUnknown},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				w.WriteHeader(tc.status)
				testutil.WriteResponse(t, w, tc.body)
			}))
			defer server.Close()

			client := openaicompattest.NewClient(t, server.URL+"/v1", "test-key", "test-model", "low", &openaicompat.ClientOptions{Timeout: time.Second})
			_, err := client.CountInputTokens(t.Context(), &ai.CompletionRequest{})
			metrics := &preflightMetrics{}
			engine := Engine{Deps: contracts.Deps{LLMMetrics: metrics}}
			engine.observeInputTokenPreflight(err)

			if metrics.calls != 1 || metrics.outcome != tc.outcome || metrics.reason != tc.reason {
				t.Fatalf("preflight = %#v, want one %s/%s", metrics, tc.outcome, tc.reason)
			}

			if errors.Is(err, ai.ErrInputTokenCountUnsupported) != (tc.outcome == llmmetrics.InputTokenPreflightSkipped) {
				t.Fatalf("skip policy changed: %v", err)
			}
		})
	}
}
