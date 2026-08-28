package deliverylatency

import (
	"context"
	"sync"
	"time"

	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/codes"
	"go.opentelemetry.io/otel/trace"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

type Observer interface {
	ObserveAnswerPostGeneration(duration time.Duration)
	ObserveAnswerDeliveryPhase(phase answermetrics.DeliveryPhase, duration time.Duration)
}

type trackerContextKey struct{}

type tracker struct {
	mu        sync.Mutex
	observer  Observer
	span      trace.Span
	startedAt time.Time
	phases    map[answermetrics.DeliveryPhase]time.Duration
	finished  bool
}

var orderedPhases = [...]answermetrics.DeliveryPhase{
	answermetrics.DeliveryPhaseOutputPrepare,
	answermetrics.DeliveryPhaseOutboxStage,
	answermetrics.DeliveryPhaseIrisAdmission,
	answermetrics.DeliveryPhaseIrisConfirmation,
	answermetrics.DeliveryPhaseOutboxMarkDelivered,
}

func Start(ctx context.Context, candidate any) context.Context {
	if ctx == nil {
		ctx = context.Background()
	}

	ctx, span := otel.Tracer("chatbotgo/answer").Start(ctx, "answer.post_generation")
	value := &tracker{
		observer:  observerFrom(candidate),
		span:      span,
		startedAt: time.Now(),
		phases:    make(map[answermetrics.DeliveryPhase]time.Duration, len(orderedPhases)),
	}

	return context.WithValue(ctx, trackerContextKey{}, value)
}

func Add(ctx context.Context, phase answermetrics.DeliveryPhase, duration time.Duration) {
	value := fromContext(ctx)
	if value == nil || duration < 0 || !validPhase(phase) {
		return
	}

	value.mu.Lock()
	defer value.mu.Unlock()

	if value.finished {
		return
	}

	value.phases[phase] += duration
}

func Fail(ctx context.Context) {
	value := fromContext(ctx)
	if value != nil {
		value.span.SetStatus(codes.Error, "delivery_failed")
	}
}

func Finish(ctx context.Context) {
	value := fromContext(ctx)
	if value == nil {
		return
	}

	value.finish()
}

func (t *tracker) finish() {
	t.mu.Lock()

	if t.finished {
		t.mu.Unlock()

		return
	}

	t.finished = true

	total := time.Since(t.startedAt)
	observations := make([]phaseObservation, 0, len(t.phases))

	for _, phase := range orderedPhases {
		if duration, ok := t.phases[phase]; ok {
			observations = append(observations, phaseObservation{phase: phase, duration: duration})
		}
	}

	t.mu.Unlock()

	if t.observer != nil {
		t.observer.ObserveAnswerPostGeneration(total)

		for _, observation := range observations {
			t.observer.ObserveAnswerDeliveryPhase(observation.phase, observation.duration)
		}
	}

	t.span.End()
}

type phaseObservation struct {
	phase    answermetrics.DeliveryPhase
	duration time.Duration
}

func fromContext(ctx context.Context) *tracker {
	if ctx == nil {
		return nil
	}

	value, ok := ctx.Value(trackerContextKey{}).(*tracker)
	if !ok {
		return nil
	}

	return value
}

func observerFrom(candidate any) Observer {
	observer, ok := candidate.(Observer)
	if !ok {
		return nil
	}

	return observer
}

func validPhase(phase answermetrics.DeliveryPhase) bool {
	switch phase {
	case answermetrics.DeliveryPhaseOutputPrepare,
		answermetrics.DeliveryPhaseOutboxStage,
		answermetrics.DeliveryPhaseIrisAdmission,
		answermetrics.DeliveryPhaseIrisConfirmation,
		answermetrics.DeliveryPhaseOutboxMarkDelivered:
		return true
	default:
		return false
	}
}
