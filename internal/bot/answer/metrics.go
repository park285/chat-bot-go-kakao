package answer

import "github.com/kapu/chat-bot-go-kakao/internal/observability/answermetrics"

type PromiseCorrectionStatus = answermetrics.PromiseCorrectionStatus

const (
	PromiseCorrectionStatusSuccess      = answermetrics.PromiseCorrectionStatusSuccess
	PromiseCorrectionStatusUnavailable  = answermetrics.PromiseCorrectionStatusUnavailable
	PromiseCorrectionStatusCallError    = answermetrics.PromiseCorrectionStatusCallError
	PromiseCorrectionStatusStillPromise = answermetrics.PromiseCorrectionStatusStillPromise
)

type PromiseCorrectionObservation = answermetrics.PromiseCorrectionObservation
