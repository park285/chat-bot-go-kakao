package observability

import (
	"io"
	"sync/atomic"

	"github.com/park285/shared-go/pkg/obsmetrics"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
)

var webSearchDurationBuckets = []float64{0.1, 0.25, 0.5, 1, 2, 5, 10, 15}

type webSearchMetrics struct {
	decisionDuration *obsmetrics.Histogram
	decisionTerminal *obsmetrics.CounterVec
	decisionReason   *obsmetrics.CounterVec
	decisionCalls    atomic.Uint64
	decisionSelected atomic.Uint64
	researchDuration *obsmetrics.Histogram
	researchTerminal *obsmetrics.CounterVec
	researchCalls    atomic.Uint64
	acceptedSources  atomic.Uint64
	rejectedSources  atomic.Uint64
}

func newWebSearchMetrics() webSearchMetrics {
	return webSearchMetrics{
		decisionDuration: newWebSearchDurationMetric(),
		decisionTerminal: newWebSearchDecisionTerminalMetric(),
		decisionReason:   newWebSearchDecisionReasonMetric(),
		researchDuration: newWebSearchDurationMetric(),
		researchTerminal: newWebSearchTerminalMetric(),
	}
}

func newWebSearchDurationMetric() *obsmetrics.Histogram {
	return obsmetrics.NewHistogram(webSearchDurationBuckets)
}

func newWebSearchDecisionTerminalMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_web_search_decision_terminal_total",
		"Selective web search decision outcomes by bounded status.",
	)
}

func newWebSearchDecisionReasonMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_web_search_decision_reason_total",
		"Successful selective web search decisions by bounded reason.",
	)
}

func newWebSearchTerminalMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_web_search_research_terminal_total",
		"Isolated web research terminal outcomes by bounded status.",
	)
}

func (m *Metrics) ObserveWebSearchDecision(observation websearch.DecisionObservation) {
	if m == nil || m.webSearch.decisionTerminal == nil || !validWebSearchDecisionStatus(observation.Status) {
		return
	}

	m.webSearch.decisionTerminal.Inc(obsmetrics.Labels{"status": string(observation.Status)})

	if observation.Called {
		m.webSearch.decisionCalls.Add(1)

		if m.webSearch.decisionDuration != nil {
			m.webSearch.decisionDuration.Observe(observation.Duration.Seconds())
		}
	}

	if observation.Status != websearch.DecisionStatusSuccess {
		return
	}

	if observation.Selected {
		m.webSearch.decisionSelected.Add(1)
	}

	if m.webSearch.decisionReason != nil && validWebSearchDecisionReason(observation.Reason) {
		m.webSearch.decisionReason.Inc(obsmetrics.Labels{"reason": string(observation.Reason)})
	}
}

func (m *Metrics) ObserveWebSearchResearch(observation websearch.Observation) {
	if m == nil || m.webSearch.researchTerminal == nil || !validWebSearchStatus(observation.Status) {
		return
	}

	m.webSearch.researchTerminal.Inc(obsmetrics.Labels{"status": string(observation.Status)})

	if observation.Called {
		m.webSearch.researchCalls.Add(1)

		if m.webSearch.researchDuration != nil {
			m.webSearch.researchDuration.Observe(observation.Duration.Seconds())
		}
	}

	if observation.AcceptedSources > 0 {
		m.webSearch.acceptedSources.Add(uint64(observation.AcceptedSources))
	}

	if observation.RejectedSources > 0 {
		m.webSearch.rejectedSources.Add(uint64(observation.RejectedSources))
	}
}

func (m *Metrics) writeWebSearchMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	if !obsmetrics.WriteCounter(w, "chat_bot_web_search_decision_calls_total", "Tool-free selective web search decision calls.", m.webSearch.decisionCalls.Load()) {
		return false
	}

	if !obsmetrics.WriteCounter(w, "chat_bot_web_search_decision_selected_total", "Selective web search decisions that requested isolated research.", m.webSearch.decisionSelected.Load()) {
		return false
	}

	if m.webSearch.decisionDuration != nil && !obsmetrics.WriteHistogram(w, "chat_bot_web_search_decision_duration_seconds", "Latency of tool-free selective web search decision calls.", m.webSearch.decisionDuration.Snapshot()) {
		return false
	}

	if m.webSearch.decisionTerminal != nil && !m.webSearch.decisionTerminal.WriteExposition(w) {
		return false
	}

	if m.webSearch.decisionReason != nil && !m.webSearch.decisionReason.WriteExposition(w) {
		return false
	}

	if !obsmetrics.WriteCounter(w, "chat_bot_web_search_research_calls_total", "Isolated web research provider calls.", m.webSearch.researchCalls.Load()) {
		return false
	}

	if !obsmetrics.WriteCounter(w, "chat_bot_web_search_accepted_sources_total", "Sanitized web research sources accepted for synthesis.", m.webSearch.acceptedSources.Load()) {
		return false
	}

	if !obsmetrics.WriteCounter(w, "chat_bot_web_search_rejected_sources_total", "Web research sources rejected before synthesis.", m.webSearch.rejectedSources.Load()) {
		return false
	}

	if m.webSearch.researchDuration != nil && !obsmetrics.WriteHistogram(w, "chat_bot_web_search_research_duration_seconds", "Latency of isolated web research provider calls.", m.webSearch.researchDuration.Snapshot()) {
		return false
	}

	return m.webSearch.researchTerminal == nil || m.webSearch.researchTerminal.WriteExposition(w)
}

func validWebSearchDecisionStatus(status websearch.DecisionStatus) bool {
	switch status {
	case websearch.DecisionStatusSuccess,
		websearch.DecisionStatusCallError,
		websearch.DecisionStatusTimeout,
		websearch.DecisionStatusInvalid:
		return true
	default:
		return false
	}
}

func validWebSearchDecisionReason(reason websearch.DecisionReason) bool {
	switch reason {
	case websearch.DecisionReasonStable,
		websearch.DecisionReasonCurrent,
		websearch.DecisionReasonVerification,
		websearch.DecisionReasonUnfamiliar,
		websearch.DecisionReasonHighRisk,
		websearch.DecisionReasonExplicitSearch,
		websearch.DecisionReasonExplicitNoSearch:
		return true
	default:
		return false
	}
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
