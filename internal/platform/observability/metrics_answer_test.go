package observability

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

func TestPromiseCorrectionMetricsExposeOnlyBoundedStatus(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObservePromiseCorrection(answermetrics.PromiseCorrectionObservation{
		Status: answermetrics.PromiseCorrectionStatusSuccess, Called: true, Duration: 50 * time.Millisecond,
	})
	metrics.ObservePromiseCorrection(answermetrics.PromiseCorrectionObservation{
		Status: answermetrics.PromiseCorrectionStatus("STATUS_SENTINEL"), Called: true,
	})

	body := renderMetrics(t, metrics)

	for _, want := range []string{
		"chat_bot_answer_promise_correction_calls_total 1",
		`chat_bot_answer_promise_correction_terminal_total{status="success"} 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}

	if strings.Contains(body, "STATUS_SENTINEL") {
		t.Fatalf("metric exposed unbounded status:\n%s", body)
	}
}

func TestArtifactDeliveryMetricsExposeOnlyBoundedLabels(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveBotArtifactReply("html", "fresh")
	metrics.ObserveBotArtifactReply("FORMAT_SENTINEL", "fresh")
	metrics.ObserveBotArtifactReply("html", "STATUS_SENTINEL")

	body := renderMetrics(t, metrics)
	if !strings.Contains(body, `chat_bot_answer_artifact_delivery_total{format="html",status="fresh"} 1`) {
		t.Fatalf("artifact metric missing:\n%s", body)
	}

	if strings.Contains(body, "SENTINEL") {
		t.Fatalf("metric exposed unbounded artifact label:\n%s", body)
	}
}

func TestAnswerDeliveryLatencyMetricsExposeOnlyFixedPhases(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveAnswerPostGeneration(2 * time.Second)
	metrics.ObserveAnswerDeliveryPhase(answermetrics.DeliveryPhaseOutputPrepare, 250*time.Millisecond)
	metrics.ObserveAnswerDeliveryPhase(answermetrics.DeliveryPhase("PHASE_SENTINEL"), time.Second)

	body := renderMetrics(t, metrics)

	for _, want := range []string{
		"chat_bot_answer_post_generation_duration_seconds_count 1",
		"chat_bot_answer_post_generation_duration_seconds_sum 2",
		`chat_bot_answer_delivery_phase_duration_seconds_count{phase="output_prepare"} 1`,
		`chat_bot_answer_delivery_phase_duration_seconds_sum{phase="output_prepare"} 0.25`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}

	if strings.Contains(body, "PHASE_SENTINEL") {
		t.Fatalf("metric exposed unbounded delivery phase:\n%s", body)
	}
}

func TestQuestionFirstProgressMetricsExposeOnlyValidSentDurationsAndBoundedLabels(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveQuestionFirstProgress(answermetrics.FirstProgressObservation{
		Outcome:     answermetrics.FirstProgressOutcomeSent,
		E2EDuration: 11 * time.Second,
		Phases: []answermetrics.FirstProgressPhaseObservation{
			{Phase: answermetrics.FirstProgressPhaseSourceToAdmission, Duration: 100 * time.Millisecond},
			{Phase: answermetrics.FirstProgressPhaseInboxWait, Duration: 200 * time.Millisecond},
			{Phase: answermetrics.FirstProgressPhasePreGeneration, Duration: 300 * time.Millisecond},
			{Phase: answermetrics.FirstProgressPhaseTimerWait, Duration: 10 * time.Second},
			{Phase: answermetrics.FirstProgressPhaseIrisConfirmation, Duration: 400 * time.Millisecond},
		},
	})
	metrics.ObserveQuestionFirstProgress(answermetrics.FirstProgressObservation{
		Outcome: answermetrics.FirstProgressOutcomeInvalidSourceTime,
	})
	metrics.ObserveQuestionFirstProgress(answermetrics.FirstProgressObservation{
		Outcome: answermetrics.FirstProgressOutcome("OUTCOME_SENTINEL"),
	})
	metrics.ObserveQuestionFirstProgress(answermetrics.FirstProgressObservation{
		Outcome:     answermetrics.FirstProgressOutcomeSent,
		E2EDuration: time.Second,
		Phases: []answermetrics.FirstProgressPhaseObservation{
			{Phase: answermetrics.FirstProgressPhase("PHASE_SENTINEL"), Duration: time.Second},
		},
	})

	body := renderMetrics(t, metrics)

	for _, want := range []string{
		`chat_bot_question_first_progress_total{outcome="sent"} 1`,
		`chat_bot_question_first_progress_total{outcome="invalid_source_time"} 1`,
		"chat_bot_question_first_progress_e2e_duration_seconds_count 1",
		"chat_bot_question_first_progress_e2e_duration_seconds_sum 11",
		`chat_bot_question_first_progress_e2e_duration_seconds_bucket{le="10.5"} 0`,
		`chat_bot_question_first_progress_e2e_duration_seconds_bucket{le="11"} 1`,
		`chat_bot_question_first_progress_phase_duration_seconds_count{phase="timer_wait"} 1`,
		`chat_bot_question_first_progress_phase_duration_seconds_sum{phase="timer_wait"} 10`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}

	if strings.Contains(body, "SENTINEL") {
		t.Fatalf("metric exposed unbounded first-progress label:\n%s", body)
	}
}
