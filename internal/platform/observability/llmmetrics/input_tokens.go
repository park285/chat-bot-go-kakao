package llmmetrics

type InputTokenPreflightOutcome string

const (
	InputTokenPreflightCounted InputTokenPreflightOutcome = "counted"
	InputTokenPreflightSkipped InputTokenPreflightOutcome = "skipped"
	InputTokenPreflightFailed  InputTokenPreflightOutcome = "failed"
)

type InputTokenPreflightReason string

const (
	InputTokenReasonNone             InputTokenPreflightReason = "none"
	InputTokenReasonInvalidRequest   InputTokenPreflightReason = "invalid_request"
	InputTokenReasonNotFound         InputTokenPreflightReason = "not_found"
	InputTokenReasonProvider4xx      InputTokenPreflightReason = "provider_4xx"
	InputTokenReasonProvider5xx      InputTokenPreflightReason = "provider_5xx"
	InputTokenReasonRateLimited      InputTokenPreflightReason = "rate_limited"
	InputTokenReasonUnsupported      InputTokenPreflightReason = "unsupported"
	InputTokenReasonDeadlineExceeded InputTokenPreflightReason = "deadline_exceeded"
	InputTokenReasonCanceled         InputTokenPreflightReason = "canceled"
	InputTokenReasonUnknown          InputTokenPreflightReason = "unknown"
)

func InputTokenPreflightReasons() []InputTokenPreflightReason {
	return []InputTokenPreflightReason{
		InputTokenReasonNone, InputTokenReasonInvalidRequest, InputTokenReasonNotFound,
		InputTokenReasonProvider4xx, InputTokenReasonProvider5xx, InputTokenReasonRateLimited,
		InputTokenReasonUnsupported, InputTokenReasonDeadlineExceeded, InputTokenReasonCanceled,
		InputTokenReasonUnknown,
	}
}

func (o InputTokenPreflightOutcome) Valid(reason InputTokenPreflightReason) bool {
	if o == InputTokenPreflightCounted {
		return reason == InputTokenReasonNone
	}

	if o != InputTokenPreflightSkipped && o != InputTokenPreflightFailed {
		return false
	}

	switch reason {
	case InputTokenReasonNone:
		return false
	case InputTokenReasonInvalidRequest, InputTokenReasonNotFound,
		InputTokenReasonProvider4xx, InputTokenReasonProvider5xx, InputTokenReasonRateLimited,
		InputTokenReasonUnsupported, InputTokenReasonDeadlineExceeded, InputTokenReasonCanceled,
		InputTokenReasonUnknown:
		return true
	default:
		return false
	}
}
