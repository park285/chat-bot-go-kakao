package observability

import (
	"io"
	"strconv"

	"github.com/park285/shared-go/pkg/obsmetrics"
	promptguard "github.com/park285/shared-go/pkg/promptguard"
)

func newGuardEvaluationMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_guard_evaluations_total",
		"Prompt guard evaluations by bounded source, decision, and cache result.",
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

func (m *Metrics) writeGuardMetrics(w io.Writer) bool {
	return m == nil || m.guardEvaluations == nil || m.guardEvaluations.WriteExposition(w)
}

func guardMetricSource(source promptguard.Source) bool {
	switch source {
	case promptguard.SourceUserPrompt,
		promptguard.SourcePromptBundle,
		promptguard.SourceRetrievedMemory,
		promptguard.SourceMemoryCandidate,
		promptguard.SourceSessionPatch,
		promptguard.SourceSimulationState,
		promptguard.SourceLawContext,
		promptguard.SourceSessionContext,
		promptguard.SourceChatLog,
		promptguard.SourceWebSearchResult,
		promptguard.SourceImagePrompt:
		return true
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
