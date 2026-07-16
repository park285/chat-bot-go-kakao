package answermetrics

import "time"

type PromiseCorrectionStatus string

const (
	PromiseCorrectionStatusSuccess      PromiseCorrectionStatus = "success"
	PromiseCorrectionStatusUnavailable  PromiseCorrectionStatus = "unavailable"
	PromiseCorrectionStatusCallError    PromiseCorrectionStatus = "call_error"
	PromiseCorrectionStatusStillPromise PromiseCorrectionStatus = "still_promise"
)

type PromiseCorrectionObservation struct {
	Status   PromiseCorrectionStatus
	Called   bool
	Duration time.Duration
}
