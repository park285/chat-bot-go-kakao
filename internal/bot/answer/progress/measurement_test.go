package progress

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

type recordedFirstProgressMetrics struct {
	observations []answermetrics.FirstProgressObservation
}

func (*recordedFirstProgressMetrics) ObserveBotAskAccepted()          {}
func (*recordedFirstProgressMetrics) ObserveBotTemplateFailure()      {}
func (*recordedFirstProgressMetrics) ObserveBotGenerationFailure()    {}
func (*recordedFirstProgressMetrics) ObserveBotSafetyBlocked()        {}
func (*recordedFirstProgressMetrics) ObserveBotSessionAppendFailure() {}

func (m *recordedFirstProgressMetrics) ObserveQuestionFirstProgress(
	observation answermetrics.FirstProgressObservation,
) {
	m.observations = append(m.observations, observation)
}

type progressRuntimeStub struct {
	contracts.Runtime

	sendResult bool
	afterSend  func()
}

type firstProgressOutcomeCase struct {
	name       string
	sendResult bool
	sourceOK   bool
	closeDone  bool
	cancel     bool
	want       answermetrics.FirstProgressOutcome
}

func (s *progressRuntimeStub) SendReplyWithPolicy(
	_ context.Context,
	_ *types.MessageContext,
	_ string,
	_ types.ReplyPolicy,
) bool {
	if s.afterSend != nil {
		s.afterSend()
	}

	return s.sendResult
}

func TestSentFirstProgressObservationUsesOnlyNonLLMPhases(t *testing.T) {
	t.Parallel()

	sourceAt := time.UnixMilli(1_700_000_000_000)
	meta := &types.MessageContext{
		SourceCreatedAtMS:   sourceAt.UnixMilli(),
		InboxAdmittedAt:     sourceAt.Add(time.Second),
		ProcessingStartedAt: sourceAt.Add(2 * time.Second),
	}
	observation, ok := sentFirstProgressObservation(
		meta,
		sourceAt.Add(3*time.Second),
		sourceAt.Add(13*time.Second),
		sourceAt.Add(14*time.Second),
	)

	if !ok {
		t.Fatal("sentFirstProgressObservation() rejected valid timing")
	}

	if observation.E2EDuration != 14*time.Second {
		t.Fatalf("E2EDuration = %s, want 14s", observation.E2EDuration)
	}

	want := []time.Duration{time.Second, time.Second, time.Second, 10 * time.Second, time.Second}
	if len(observation.Phases) != len(want) {
		t.Fatalf("phases = %d, want %d", len(observation.Phases), len(want))
	}

	for index, duration := range want {
		if observation.Phases[index].Duration != duration {
			t.Fatalf("phase[%d] = %s, want %s", index, observation.Phases[index].Duration, duration)
		}
	}
}

func TestSentFirstProgressObservationRejectsInvalidSourceTiming(t *testing.T) {
	t.Parallel()

	now := time.Now()

	for _, test := range []struct {
		name string
		meta *types.MessageContext
	}{
		{
			name: "missing source",
			meta: &types.MessageContext{InboxAdmittedAt: now, ProcessingStartedAt: now},
		},
		{
			name: "future source",
			meta: &types.MessageContext{
				SourceCreatedAtMS: now.Add(time.Minute).UnixMilli(), InboxAdmittedAt: now, ProcessingStartedAt: now,
			},
		},
		{
			name: "stale source",
			meta: &types.MessageContext{
				SourceCreatedAtMS: now.Add(-25 * time.Hour).UnixMilli(), InboxAdmittedAt: now, ProcessingStartedAt: now,
			},
		},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			observation, ok := sentFirstProgressObservation(test.meta, now, now, now)
			if ok || observation.Outcome != answermetrics.FirstProgressOutcomeInvalidSourceTime {
				t.Fatalf("observation = %#v, ok = %v", observation, ok)
			}
		})
	}
}

func TestRunStreamRecordsBoundedFirstProgressOutcomes(t *testing.T) {
	t.Parallel()

	tests := []firstProgressOutcomeCase{
		{name: "sent", sendResult: true, sourceOK: true, want: answermetrics.FirstProgressOutcomeSent},
		{name: "send failed", sourceOK: true, want: answermetrics.FirstProgressOutcomeSendFailed},
		{name: "invalid source", sendResult: true, want: answermetrics.FirstProgressOutcomeInvalidSourceTime},
		{name: "not triggered", sourceOK: true, closeDone: true, want: answermetrics.FirstProgressOutcomeNotTriggered},
		{name: "canceled", sourceOK: true, cancel: true, want: answermetrics.FirstProgressOutcomeCanceled},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()
			runFirstProgressOutcomeCase(t, test)
		})
	}
}

func runFirstProgressOutcomeCase(t *testing.T, test firstProgressOutcomeCase) {
	t.Helper()

	ctx, cancel := context.WithCancel(t.Context())
	defer cancel()

	doneCh := make(chan struct{})

	if test.closeDone {
		close(doneCh)
	}

	if test.cancel {
		cancel()
	}

	metrics := &recordedFirstProgressMetrics{}
	runtime := &progressRuntimeStub{sendResult: test.sendResult}

	if !test.closeDone && !test.cancel {
		runtime.afterSend = func() { close(doneCh) }
	}

	messages, err := messageprovider.NewFromYAML("bot:\n  notify:\n    progress: generating\n    progress_extended: still generating")
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	now := time.Now()
	meta := &types.MessageContext{
		QuestionProgressEligible: true,
		InboxAdmittedAt:          now.Add(-2 * time.Second),
		ProcessingStartedAt:      now.Add(-time.Second),
	}

	if test.sourceOK {
		meta.SourceCreatedAtMS = now.Add(-3 * time.Second).UnixMilli()
	}

	firstDelay := time.Millisecond

	if test.closeDone || test.cancel {
		firstDelay = time.Hour
	}

	notifier := Notifier{Deps: contracts.Deps{
		Runtime:                 runtime,
		Messages:                messages,
		Metrics:                 metrics,
		StreamNotifyFirstDelay:  firstDelay,
		StreamNotifySecondDelay: time.Hour,
	}}
	notifier.RunStream(ctx, meta, doneCh)

	if len(metrics.observations) != 1 || metrics.observations[0].Outcome != test.want {
		t.Fatalf("observations = %#v, want outcome %q", metrics.observations, test.want)
	}
}

func TestRunStreamDoesNotRecordNonQuestionProgress(t *testing.T) {
	t.Parallel()

	doneCh := make(chan struct{})
	close(doneCh)

	metrics := &recordedFirstProgressMetrics{}
	notifier := Notifier{Deps: contracts.Deps{
		Metrics:                 metrics,
		StreamNotifyFirstDelay:  time.Hour,
		StreamNotifySecondDelay: 2 * time.Hour,
	}}

	notifier.RunStream(t.Context(), &types.MessageContext{}, doneCh)

	if len(metrics.observations) != 0 {
		t.Fatalf("observations = %#v, want none", metrics.observations)
	}
}
