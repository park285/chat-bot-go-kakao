package observability

import (
	"io"
	"strconv"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
)

func newGuardEvaluationMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_guard_evaluations_total",
		"Prompt guard evaluations by bounded source, decision, and cache result.",
	)
}

func newGuardEscalationFailOpenMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_guard_escalation_fail_open_total",
		"Abuse-escalation checks that let the request through because the tracker backend failed, by stage.",
	)
}

func (m *Metrics) ObserveGuardEvaluation(event promptguard.EvaluationEvent) {
	if m == nil || m.guardEvaluations == nil || !guardMetricSource(event.Source) || !guardMetricDecision(event.Decision) {
		return
	}

	m.guardEvaluations.Inc(obsmetrics.Labels{
		"source":    string(event.Source),
		"decision":  string(event.Decision),
		"cache_hit": strconv.FormatBool(event.CacheHit),
	})
}

func (m *Metrics) ObserveGuardEscalationFailOpen(stage string) {
	if m == nil || m.guardEscalationFailOpen == nil || !guardEscalationStage(stage) {
		return
	}

	m.guardEscalationFailOpen.Inc(obsmetrics.Labels{"stage": stage})
}

func (m *Metrics) writeGuardMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	if m.guardEvaluations != nil && !m.guardEvaluations.WriteExposition(w) {
		return false
	}

	return m.guardEscalationFailOpen == nil || m.guardEscalationFailOpen.WriteExposition(w)
}

func guardEscalationStage(stage string) bool {
	switch stage {
	case "muted_check", "record":
		return true
	default:
		return false
	}
}

func guardMetricSource(source promptguard.Source) bool {
	switch source {
	case promptguard.SourceUserPrompt,
		promptguard.SourcePromptBundle,
		promptguard.SourceRetrievedMemory,
		promptguard.SourceMemoryCandidate,
		promptguard.SourceSessionPatch,
		promptguard.SourceSessionContext,
		promptguard.SourceChatLog,
		promptguard.SourceWebSearchResult,
		promptguard.SourceImagePrompt:
		return true
	case promptguard.SourceSimulationState, promptguard.SourceLawContext:
		// DEC-20260926-chatbotgo-law-sim-removal로 이 source의 방출처가 사라져 bounded label에서 뺐다.
		return false
	default:
		return false
	}
}

func guardMetricDecision(decision promptguard.Decision) bool {
	switch decision {
	case promptguard.DecisionAllow, promptguard.DecisionReview, promptguard.DecisionBlock:
		return true
	default:
		return false
	}
}
