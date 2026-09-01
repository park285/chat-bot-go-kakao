package answermetrics

import "time"

type PromiseCorrectionStatus string

type DeliveryPhase string

type FirstProgressOutcome string

type FirstProgressPhase string

const (
	PromiseCorrectionStatusSuccess      PromiseCorrectionStatus = "success"
	PromiseCorrectionStatusUnavailable  PromiseCorrectionStatus = "unavailable"
	PromiseCorrectionStatusCallError    PromiseCorrectionStatus = "call_error"
	PromiseCorrectionStatusStillPromise PromiseCorrectionStatus = "still_promise"
)

const (
	FirstProgressOutcomeSent              FirstProgressOutcome = "sent"
	FirstProgressOutcomeNotTriggered      FirstProgressOutcome = "not_triggered"
	FirstProgressOutcomeSendFailed        FirstProgressOutcome = "send_failed"
	FirstProgressOutcomeCanceled          FirstProgressOutcome = "canceled"
	FirstProgressOutcomeInvalidSourceTime FirstProgressOutcome = "invalid_source_time"
)

const (
	FirstProgressPhaseSourceToAdmission FirstProgressPhase = "source_to_admission"
	FirstProgressPhaseInboxWait         FirstProgressPhase = "inbox_wait"
	FirstProgressPhasePreGeneration     FirstProgressPhase = "pre_generation"
	FirstProgressPhaseTimerWait         FirstProgressPhase = "timer_wait"
	FirstProgressPhaseIrisConfirmation  FirstProgressPhase = "iris_confirmation"
)

const (
	DeliveryPhaseOutputPrepare       DeliveryPhase = "output_prepare"
	DeliveryPhaseOutboxStage         DeliveryPhase = "outbox_stage"
	DeliveryPhaseIrisAdmission       DeliveryPhase = "iris_admission"
	DeliveryPhaseIrisConfirmation    DeliveryPhase = "iris_confirmation"
	DeliveryPhaseOutboxMarkDelivered DeliveryPhase = "outbox_mark_delivered"
)

type PromiseCorrectionObservation struct {
	Status   PromiseCorrectionStatus
	Called   bool
	Duration time.Duration
}

type FirstProgressPhaseObservation struct {
	Phase    FirstProgressPhase
	Duration time.Duration
}

type FirstProgressObservation struct {
	Outcome     FirstProgressOutcome
	E2EDuration time.Duration
	Phases      []FirstProgressPhaseObservation
}
