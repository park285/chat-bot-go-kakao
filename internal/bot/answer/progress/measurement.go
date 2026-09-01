package progress

import (
	"context"
	"time"

	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/attribute"
	"go.opentelemetry.io/otel/codes"
	"go.opentelemetry.io/otel/trace"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

const (
	maxFirstProgressSourceAge = 24 * time.Hour
	firstProgressTolerance    = 1100 * time.Millisecond
)

type firstProgressRecorder struct {
	observer contracts.FirstProgressMetrics
	span     trace.Span
	finished bool
}

func newFirstProgressRecorderWithMetrics(
	ctx context.Context,
	meta *types.MessageContext,
	candidate any,
) (context.Context, *firstProgressRecorder) {
	if meta == nil || !meta.QuestionProgressEligible {
		return ctx, nil
	}

	if ctx == nil {
		ctx = context.Background()
	}

	spanCtx, span := otel.Tracer("chatbotgo/answer").Start(ctx, "answer.first_progress")
	observer := firstProgressMetrics(candidate)

	return spanCtx, &firstProgressRecorder{
		observer: observer,
		span:     span,
	}
}

func (r *firstProgressRecorder) finish(observation answermetrics.FirstProgressObservation) {
	if r == nil || r.finished {
		return
	}

	r.finished = true

	if r.observer != nil {
		r.observer.ObserveQuestionFirstProgress(observation)
	}

	r.span.SetAttributes(attribute.String("answer.first_progress.outcome", string(observation.Outcome)))

	if observation.Outcome == answermetrics.FirstProgressOutcomeSent {
		r.span.SetAttributes(attribute.Int64("answer.first_progress.e2e_ms", observation.E2EDuration.Milliseconds()))

		for _, phase := range observation.Phases {
			if key := firstProgressPhaseAttribute(phase.Phase); key != "" {
				r.span.SetAttributes(attribute.Int64(key, phase.Duration.Milliseconds()))
			}
		}
	}

	switch observation.Outcome {
	case answermetrics.FirstProgressOutcomeSent,
		answermetrics.FirstProgressOutcomeNotTriggered:
	case answermetrics.FirstProgressOutcomeSendFailed,
		answermetrics.FirstProgressOutcomeCanceled,
		answermetrics.FirstProgressOutcomeInvalidSourceTime:
		r.span.SetStatus(codes.Error, string(observation.Outcome))
	}

	r.span.End()
}

func sentFirstProgressObservation(
	meta *types.MessageContext,
	notifierStartedAt time.Time,
	timerFiredAt time.Time,
	confirmedAt time.Time,
) (answermetrics.FirstProgressObservation, bool) {
	invalid := answermetrics.FirstProgressObservation{
		Outcome: answermetrics.FirstProgressOutcomeInvalidSourceTime,
	}

	if meta == nil || meta.SourceCreatedAtMS <= 0 || meta.InboxAdmittedAt.IsZero() ||
		meta.ProcessingStartedAt.IsZero() || notifierStartedAt.IsZero() || timerFiredAt.IsZero() ||
		confirmedAt.IsZero() {
		return invalid, false
	}

	sourceAt := time.UnixMilli(meta.SourceCreatedAtMS)
	phases := []answermetrics.FirstProgressPhaseObservation{
		{Phase: answermetrics.FirstProgressPhaseSourceToAdmission, Duration: meta.InboxAdmittedAt.Sub(sourceAt)},
		{Phase: answermetrics.FirstProgressPhaseInboxWait, Duration: meta.ProcessingStartedAt.Sub(meta.InboxAdmittedAt)},
		{Phase: answermetrics.FirstProgressPhasePreGeneration, Duration: notifierStartedAt.Sub(meta.ProcessingStartedAt)},
		{Phase: answermetrics.FirstProgressPhaseTimerWait, Duration: timerFiredAt.Sub(notifierStartedAt)},
		{Phase: answermetrics.FirstProgressPhaseIrisConfirmation, Duration: confirmedAt.Sub(timerFiredAt)},
	}
	total := confirmedAt.Sub(sourceAt)

	if total < 0 || total > maxFirstProgressSourceAge {
		return invalid, false
	}

	var phaseTotal time.Duration

	for _, phase := range phases {
		if phase.Duration < 0 || phase.Duration > total+firstProgressTolerance {
			return invalid, false
		}

		phaseTotal += phase.Duration
	}

	if durationAbs(total-phaseTotal) > firstProgressTolerance {
		return invalid, false
	}

	return answermetrics.FirstProgressObservation{
		Outcome:     answermetrics.FirstProgressOutcomeSent,
		E2EDuration: total,
		Phases:      phases,
	}, true
}

func firstProgressMetrics(candidate any) contracts.FirstProgressMetrics {
	observer, ok := candidate.(contracts.FirstProgressMetrics)

	if !ok {
		return nil
	}

	return observer
}

func durationAbs(duration time.Duration) time.Duration {
	if duration < 0 {
		return -duration
	}

	return duration
}

func firstProgressPhaseAttribute(phase answermetrics.FirstProgressPhase) string {
	switch phase {
	case answermetrics.FirstProgressPhaseSourceToAdmission:
		return "answer.first_progress.source_to_admission_ms"
	case answermetrics.FirstProgressPhaseInboxWait:
		return "answer.first_progress.inbox_wait_ms"
	case answermetrics.FirstProgressPhasePreGeneration:
		return "answer.first_progress.pre_generation_ms"
	case answermetrics.FirstProgressPhaseTimerWait:
		return "answer.first_progress.timer_wait_ms"
	case answermetrics.FirstProgressPhaseIrisConfirmation:
		return "answer.first_progress.iris_confirmation_ms"
	default:
		return ""
	}
}
