package deliverylatency

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

type recordedMetrics struct {
	totals []time.Duration
	phases map[answermetrics.DeliveryPhase][]time.Duration
}

func (m *recordedMetrics) ObserveAnswerPostGeneration(duration time.Duration) {
	m.totals = append(m.totals, duration)
}

func (m *recordedMetrics) ObserveAnswerDeliveryPhase(phase answermetrics.DeliveryPhase, duration time.Duration) {
	if m.phases == nil {
		m.phases = make(map[answermetrics.DeliveryPhase][]time.Duration)
	}

	m.phases[phase] = append(m.phases[phase], duration)
}

func TestTrackerAggregatesPhaseAttemptsAndFinishesOnce(t *testing.T) {
	t.Parallel()

	metrics := &recordedMetrics{}
	ctx := Start(t.Context(), metrics)
	Add(ctx, answermetrics.DeliveryPhaseIrisAdmission, 10*time.Millisecond)
	Add(ctx, answermetrics.DeliveryPhaseIrisAdmission, 20*time.Millisecond)
	Finish(ctx)
	Finish(ctx)

	if len(metrics.totals) != 1 || metrics.totals[0] < 0 {
		t.Fatalf("post-generation totals = %v, want one non-negative observation", metrics.totals)
	}

	got := metrics.phases[answermetrics.DeliveryPhaseIrisAdmission]
	if len(got) != 1 || got[0] != 30*time.Millisecond {
		t.Fatalf("iris admission observations = %v, want [30ms]", got)
	}
}
