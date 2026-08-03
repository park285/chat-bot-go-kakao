package llmmetrics

type FailureReason string

const (
	FailureReasonInsufficientGenerationBudget FailureReason = "insufficient_generation_budget"
	FailureReasonDeadlineExceeded             FailureReason = "deadline_exceeded"
	FailureReasonCanceled                     FailureReason = "canceled"
	FailureReasonRateLimited                  FailureReason = "rate_limited"
	FailureReasonProvider4xx                  FailureReason = "provider_4xx"
	FailureReasonProvider5xx                  FailureReason = "provider_5xx"
	FailureReasonTransportError               FailureReason = "transport_error"
	FailureReasonGeneratorError               FailureReason = "generator_error"
)

func (r FailureReason) Valid() bool {
	switch r {
	case FailureReasonInsufficientGenerationBudget,
		FailureReasonDeadlineExceeded,
		FailureReasonCanceled,
		FailureReasonRateLimited,
		FailureReasonProvider4xx,
		FailureReasonProvider5xx,
		FailureReasonTransportError,
		FailureReasonGeneratorError:
		return true
	default:
		return false
	}
}
