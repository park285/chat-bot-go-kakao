package observability

import (
	"io"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

type llmGenerationFailureMetrics struct {
	failures *obsmetrics.CounterVec
}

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

	m.failures.Inc(obsmetrics.Labels{"reason": string(reason)})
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

	return m.llmGenerationDuration == nil || obsmetrics.WriteHistogram(
		w,
		"chat_bot_llm_generation_duration_seconds",
		"Latency of the LLM answer generation call on the !질문 path.",
		m.llmGenerationDuration.Snapshot(),
	)
}
