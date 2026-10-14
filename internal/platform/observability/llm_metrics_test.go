package observability

import (
	"slices"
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

// TestObserveLLMGenerationResolvesTailUpToStreamBudget는 120s를 넘는 성공 생성이
// stream 예산(600s)까지 bucket으로 구분되고, 그 위만 +Inf에 남는지 누적값으로 확인한다.
func TestObserveLLMGenerationResolvesTailUpToStreamBudget(t *testing.T) {
	t.Parallel()

	const metric = "chat_bot_llm_generation_duration_seconds"

	m := NewMetrics()

	total, wantSum := observeDurations(m, func(m *Metrics, d time.Duration) {
		m.ObserveLLMGeneration(d, 0, 0, 0)
	}, []time.Duration{150 * time.Second, 250 * time.Second, 590 * time.Second, 700 * time.Second})

	exp := parseHistogramExposition(t, renderMetrics(t, m), metric)
	assertHistogramInvariants(t, exp, total, wantSum)

	for _, want := range []struct {
		le    float64
		count uint64
	}{
		{le: 120, count: 0},
		{le: 180, count: 1},
		{le: 300, count: 2},
		{le: 600, count: 3},
	} {
		i := slices.Index(exp.buckets.le, want.le)
		if i < 0 {
			t.Fatalf("%s missing bucket le=%g; got %v", metric, want.le, exp.buckets.le)
		}

		if got := exp.buckets.count[i]; got != want.count {
			t.Fatalf("%s bucket le=%g = %d, want %d", metric, want.le, got, want.count)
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

func TestInputTokenPreflightExposesZeroAndRejectsUnboundedLabels(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	initial := renderMetrics(t, m)

	if !strings.Contains(initial, `chat_bot_llm_input_tokens_preflight_total{outcome="skipped",reason="invalid_request"} 0`) {
		t.Fatal("first schema rejection must have a zero baseline")
	}

	m.ObserveInputTokenPreflight(llmmetrics.InputTokenPreflightCounted, llmmetrics.InputTokenReasonNone)
	m.ObserveInputTokenPreflight(llmmetrics.InputTokenPreflightSkipped, llmmetrics.InputTokenReasonInvalidRequest)
	m.ObserveInputTokenPreflight(llmmetrics.InputTokenPreflightFailed, llmmetrics.InputTokenReasonUnknown)
	m.ObserveInputTokenPreflight("private-outcome", llmmetrics.InputTokenReasonUnknown)
	m.ObserveInputTokenPreflight(llmmetrics.InputTokenPreflightSkipped, "private-reason")
	m.ObserveInputTokenPreflight(llmmetrics.InputTokenPreflightCounted, llmmetrics.InputTokenReasonInvalidRequest)

	body := renderMetrics(t, m)

	for _, want := range []string{
		`# TYPE chat_bot_llm_input_tokens_preflight_total counter`,
		`chat_bot_llm_input_tokens_preflight_total{outcome="counted",reason="none"} 1`,
		`chat_bot_llm_input_tokens_preflight_total{outcome="skipped",reason="invalid_request"} 1`,
		`chat_bot_llm_input_tokens_preflight_total{outcome="failed",reason="unknown"} 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics missing %q", want)
		}
	}

	if strings.Contains(body, "private-") || strings.Contains(body, `outcome="counted",reason="invalid_request"`) {
		t.Fatal("unbounded or inconsistent labels were exposed")
	}
}
