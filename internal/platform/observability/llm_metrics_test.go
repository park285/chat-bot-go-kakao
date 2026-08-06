package observability

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

func TestObserveLLMGenerationExposesDurationAndTokenCounters(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveLLMGeneration(2*time.Second, 1000, 200, 300)

	body := renderMetrics(t, m)

	for _, want := range []string{
		`# TYPE chat_bot_llm_generation_duration_seconds histogram`,
		`chat_bot_llm_generation_duration_seconds_bucket{le="1"} 0`,
		`chat_bot_llm_generation_duration_seconds_bucket{le="2"} 1`,
		`chat_bot_llm_generation_duration_seconds_bucket{le="+Inf"} 1`,
		`chat_bot_llm_generation_duration_seconds_sum 2`,
		`chat_bot_llm_generation_duration_seconds_count 1`,
		`chat_bot_llm_input_tokens_total 1000`,
		`chat_bot_llm_cached_input_tokens_total 200`,
		`chat_bot_llm_cache_write_tokens_total 300`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}
}

func TestObserveLLMGenerationSkipsNonPositiveTokens(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveLLMGeneration(time.Second, 0, 0, 0)

	body := renderMetrics(t, m)

	for _, want := range []string{
		`chat_bot_llm_input_tokens_total 0`,
		`chat_bot_llm_cached_input_tokens_total 0`,
		`chat_bot_llm_cache_write_tokens_total 0`,
		`chat_bot_llm_generation_duration_seconds_count 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}
}

func TestObserveLLMGenerationFailureExposesOnlyBoundedReasons(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveLLMGenerationFailure(llmmetrics.FailureReasonProvider5xx)
	m.ObserveLLMGenerationFailure(llmmetrics.FailureReason("raw-provider-error"))

	body := renderMetrics(t, m)

	for _, want := range []string{
		`# TYPE chat_bot_llm_generation_failures_total counter`,
		`chat_bot_llm_generation_failures_total{reason="provider_5xx"} 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}

	if strings.Contains(body, "raw-provider-error") {
		t.Fatalf("metrics body contains unbounded failure reason:\n%s", body)
	}
}
