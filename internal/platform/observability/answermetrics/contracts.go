package answermetrics

import "time"

type PromiseCorrectionStatus string

type DeliveryPhase string

const (
	PromiseCorrectionStatusSuccess      PromiseCorrectionStatus = "success"
	PromiseCorrectionStatusUnavailable  PromiseCorrectionStatus = "unavailable"
	PromiseCorrectionStatusCallError    PromiseCorrectionStatus = "call_error"
	PromiseCorrectionStatusStillPromise PromiseCorrectionStatus = "still_promise"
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
