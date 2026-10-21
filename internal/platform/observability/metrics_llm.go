package observability

import (
	"io"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

type llmGenerationFailureMetrics struct {
	failures *obsmetrics.CounterVec
}

const metricLabelReason = "reason"

func newLLMGenerationFailureMetrics() *llmGenerationFailureMetrics {
	return &llmGenerationFailureMetrics{
		failures: obsmetrics.NewCounterVec(
			"chat_bot_llm_generation_failures_total",
			"LLM answer generation failures by bounded reason on the !질문 path.",
		),
	}
}

func (m *llmGenerationFailureMetrics) ObserveLLMGenerationFailure(reason llmmetrics.FailureReason) {
	if m == nil || m.failures == nil || !reason.Valid() {
		return
	}

	m.failures.Inc(obsmetrics.Labels{metricLabelReason: string(reason)})
}

func (m *llmGenerationFailureMetrics) writeExposition(w io.Writer) bool {
	return m == nil || m.failures == nil || m.failures.WriteExposition(w)
}

func (m *Metrics) writeLLMMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	if !m.writeExposition(w) {
		return false
	}

	if m.inputTokenPreflight != nil && !m.inputTokenPreflight.WriteExposition(w) {
		return false
	}

	return m.llmGenerationDuration == nil || obsmetrics.WriteHistogram(
		w,
		"chat_bot_llm_generation_duration_seconds",
		"Latency of successful question answer generation (text and image), from generation start until the answer returns to the pipeline. "+
			"Text questions include separate web search grounding (anthropic_messages mode), per-video length estimation for YouTube inputs, "+
			"input-token preflight and pre-generation compaction, "+
			"the provider stream or completion, promise-only correction, missing input-token fill and waiting for an in-flight progress notice; "+
			"image questions include the provider completion and waiting for an in-flight progress notice, "+
			"plus per-video length estimation, input-token preflight and pre-generation compaction when YouTube video inputs are attached. "+
			"Failed, canceled and timed-out generations are not observed (see chat_bot_llm_generation_failures_total); blocked output is not observed either.",
		m.llmGenerationDuration.Snapshot(),
	)
}

func newInputTokenPreflightMetric() *obsmetrics.CounterVec {
	metric := obsmetrics.NewCounterVec(
		"chat_bot_llm_input_tokens_preflight_total",
		"Input token preflight attempts by bounded outcome and reason; excludes post-generation usage counting.",
	)

	for _, outcome := range []llmmetrics.InputTokenPreflightOutcome{
		llmmetrics.InputTokenPreflightCounted, llmmetrics.InputTokenPreflightSkipped, llmmetrics.InputTokenPreflightFailed,
	} {
		for _, reason := range llmmetrics.InputTokenPreflightReasons() {
			if outcome.Valid(reason) {
				metric.Add(obsmetrics.Labels{"outcome": string(outcome), metricLabelReason: string(reason)}, 0)
			}
		}
	}

	return metric
}

// ObserveInputTokenPreflight는 실제 사전 계산 시도 한 번을 기록한다.
// 잘못된 분류는 버리며 원문 오류나 사용자 정보로 label을 만들지 않는다.
func (m *Metrics) ObserveInputTokenPreflight(outcome llmmetrics.InputTokenPreflightOutcome, reason llmmetrics.InputTokenPreflightReason) {
	if m == nil || m.inputTokenPreflight == nil || !outcome.Valid(reason) {
		return
	}

	m.inputTokenPreflight.Inc(obsmetrics.Labels{"outcome": string(outcome), metricLabelReason: string(reason)})
}
