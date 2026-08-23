package observability

import (
	"io"
	"strings"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"
)

func newSessionThreadBindingFailureMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_session_thread_binding_failures_total",
		"Session thread binding failures treated as terminal, by bounded SQLSTATE code (ptb01, ptb02, other).",
	)
}

func (m *Metrics) ObserveSessionThreadBindingFailure(code string) {
	if m == nil || m.sessionThreadBindingFailures == nil {
		return
	}

	m.sessionThreadBindingFailures.Inc(obsmetrics.Labels{"code": boundedThreadBindingFailureCode(code)})
}

func (m *Metrics) writeSessionThreadBindingMetrics(w io.Writer) bool {
	return m == nil || m.sessionThreadBindingFailures == nil || m.sessionThreadBindingFailures.WriteExposition(w)
}

func boundedThreadBindingFailureCode(code string) string {
	normalized := strings.ToLower(code)

	switch normalized {
	case "ptb01", "ptb02":
		return normalized
	default:
		return "other"
	}
}
