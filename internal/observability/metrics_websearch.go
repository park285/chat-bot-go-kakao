package observability

import (
	"io"

	"github.com/park285/shared-go/pkg/obsmetrics"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
)

var webSearchDurationBuckets = []float64{0.1, 0.25, 0.5, 1, 2, 5, 10, 15}

func newWebSearchDurationMetric() *obsmetrics.Histogram {
	return obsmetrics.NewHistogram(webSearchDurationBuckets)
}

func newWebSearchTerminalMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_web_search_research_terminal_total",
		"Isolated web research terminal outcomes by bounded status.",
	)
}

func (m *Metrics) ObserveWebSearchResearch(observation websearch.Observation) {
	if m == nil || m.webSearchResearchTerminal == nil || !validWebSearchStatus(observation.Status) {
		return
	}

	m.webSearchResearchTerminal.Inc(obsmetrics.Labels{"status": string(observation.Status)})

	if observation.Called {
		m.webSearchResearchCalls.Add(1)

		if m.webSearchResearchDuration != nil {
			m.webSearchResearchDuration.Observe(observation.Duration.Seconds())
		}
	}

	if observation.AcceptedSources > 0 {
		m.webSearchAcceptedSources.Add(uint64(observation.AcceptedSources))
	}

	if observation.RejectedSources > 0 {
		m.webSearchRejectedSources.Add(uint64(observation.RejectedSources))
	}
}

func (m *Metrics) writeWebSearchMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	if !obsmetrics.WriteCounter(w, "chat_bot_web_search_research_calls_total", "Isolated web research provider calls.", m.webSearchResearchCalls.Load()) {
		return false
	}

	if !obsmetrics.WriteCounter(w, "chat_bot_web_search_accepted_sources_total", "Sanitized web research sources accepted for synthesis.", m.webSearchAcceptedSources.Load()) {
		return false
	}

	if !obsmetrics.WriteCounter(w, "chat_bot_web_search_rejected_sources_total", "Web research sources rejected before synthesis.", m.webSearchRejectedSources.Load()) {
		return false
	}

	if m.webSearchResearchDuration != nil && !obsmetrics.WriteHistogram(w, "chat_bot_web_search_research_duration_seconds", "Latency of isolated web research provider calls.", m.webSearchResearchDuration.Snapshot()) {
		return false
	}

	return m.webSearchResearchTerminal == nil || m.webSearchResearchTerminal.WriteExposition(w)
}

func validWebSearchStatus(status websearch.TerminalStatus) bool {
	switch status {
	case websearch.StatusSuccess,
		websearch.StatusSkippedBudget,
		websearch.StatusCallError,
		websearch.StatusOutputBlocked,
		websearch.StatusInvalidOutput,
		websearch.StatusGuardUnavailable,
		websearch.StatusUnsafeResult,
		websearch.StatusNoSafeSources:
		return true
	default:
		return false
	}
}
