package observability

import (
	"io"
	"sync/atomic"
	"time"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

var answerDurationBuckets = []float64{0.1, 0.25, 0.5, 1, 2, 5, 10, 15, 30}

type answerMetrics struct {
	promiseCorrectionDuration *obsmetrics.Histogram
	promiseCorrectionTerminal *obsmetrics.CounterVec
	promiseCorrectionCalls    atomic.Uint64
	postGenerationDuration    *obsmetrics.Histogram
	deliveryPhaseDuration     *obsmetrics.HistogramVec
}

type artifactDeliveryMetrics struct {
	delivery *obsmetrics.CounterVec
}

func newAnswerMetrics() answerMetrics {
	return answerMetrics{
		promiseCorrectionDuration: newPromiseCorrectionDurationMetric(),
		promiseCorrectionTerminal: newPromiseCorrectionTerminalMetric(),
		postGenerationDuration:    obsmetrics.NewHistogram(answerDurationBuckets),
		deliveryPhaseDuration: obsmetrics.NewHistogramVec(
			"chat_bot_answer_delivery_phase_duration_seconds",
			"Post-generation answer delivery duration by fixed phase.",
			answerDurationBuckets,
		),
	}
}

func newArtifactDeliveryMetrics() *artifactDeliveryMetrics {
	return &artifactDeliveryMetrics{delivery: obsmetrics.NewCounterVec(
		"chat_bot_answer_artifact_delivery_total", "Model-generated artifact delivery outcomes by bounded format and status.",
	)}
}

func newPromiseCorrectionDurationMetric() *obsmetrics.Histogram {
	return obsmetrics.NewHistogram(answerDurationBuckets)
}

func newPromiseCorrectionTerminalMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_answer_promise_correction_terminal_total",
		"Promise-only answer correction outcomes by bounded status.",
	)
}

func (m *Metrics) ObservePromiseCorrection(observation answermetrics.PromiseCorrectionObservation) {
	if m == nil || m.answer.promiseCorrectionTerminal == nil || !validPromiseCorrectionStatus(observation.Status) {
		return
	}

	m.answer.promiseCorrectionTerminal.Inc(obsmetrics.Labels{"status": string(observation.Status)})

	if observation.Called {
		m.answer.promiseCorrectionCalls.Add(1)

		if m.answer.promiseCorrectionDuration != nil {
			m.answer.promiseCorrectionDuration.Observe(observation.Duration.Seconds())
		}
	}
}

func (m *Metrics) ObserveAnswerPostGeneration(duration time.Duration) {
	if m == nil || m.answer.postGenerationDuration == nil || duration < 0 {
		return
	}

	m.answer.postGenerationDuration.Observe(duration.Seconds())
}

func (m *Metrics) ObserveAnswerDeliveryPhase(phase answermetrics.DeliveryPhase, duration time.Duration) {
	if m == nil || m.answer.deliveryPhaseDuration == nil || duration < 0 || !validDeliveryPhase(phase) {
		return
	}

	m.answer.deliveryPhaseDuration.Observe(obsmetrics.Labels{"phase": string(phase)}, duration.Seconds())
}

func (m *artifactDeliveryMetrics) ObserveBotArtifactReply(format, status string) {
	if m == nil || m.delivery == nil || !validArtifactMetricLabel(format, status) {
		return
	}

	m.delivery.Inc(obsmetrics.Labels{"format": format, "status": status})
}

func validArtifactMetricLabel(format, status string) bool {
	switch format {
	case "html", "txt", "csv", "code":
	default:
		return false
	}

	switch status {
	case "fresh", "duplicate", "conflict", "error", "unknown", "unavailable":
		return true
	default:
		return false
	}
}

func (m *Metrics) writeAnswerMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	if !obsmetrics.WriteCounter(w, "chat_bot_answer_promise_correction_calls_total", "Tool-free promise-only answer correction calls.", m.answer.promiseCorrectionCalls.Load()) {
		return false
	}

	if m.answer.promiseCorrectionDuration != nil && !obsmetrics.WriteHistogram(w, "chat_bot_answer_promise_correction_duration_seconds", "Latency of tool-free promise-only answer correction calls.", m.answer.promiseCorrectionDuration.Snapshot()) {
		return false
	}

	if m.answer.promiseCorrectionTerminal != nil && !m.answer.promiseCorrectionTerminal.WriteExposition(w) {
		return false
	}

	if m.answer.postGenerationDuration != nil && !obsmetrics.WriteHistogram(
		w,
		"chat_bot_answer_post_generation_duration_seconds",
		"Latency from validated answer generation through durable outbox delivery.",
		m.answer.postGenerationDuration.Snapshot(),
	) {
		return false
	}

	if m.answer.deliveryPhaseDuration != nil && !m.answer.deliveryPhaseDuration.WriteExposition(w) {
		return false
	}

	return m.writeArtifactDeliveryMetrics(w)
}

func (m *artifactDeliveryMetrics) writeArtifactDeliveryMetrics(w io.Writer) bool {
	return m == nil || m.delivery == nil || m.delivery.WriteExposition(w)
}

func validPromiseCorrectionStatus(status answermetrics.PromiseCorrectionStatus) bool {
	switch status {
	case answermetrics.PromiseCorrectionStatusSuccess,
		answermetrics.PromiseCorrectionStatusUnavailable,
		answermetrics.PromiseCorrectionStatusCallError,
		answermetrics.PromiseCorrectionStatusStillPromise:
		return true
	default:
		return false
	}
}

func validDeliveryPhase(phase answermetrics.DeliveryPhase) bool {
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
