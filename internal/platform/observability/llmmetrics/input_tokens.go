package llmmetrics

// InputTokenPreflightOutcome은 실제 사전 계산 시도의 결과이며 생성 지속 여부를 바꾸지 않는다.
type InputTokenPreflightOutcome string

const (
	InputTokenPreflightCounted InputTokenPreflightOutcome = "counted"
	InputTokenPreflightSkipped InputTokenPreflightOutcome = "skipped"
	InputTokenPreflightFailed  InputTokenPreflightOutcome = "failed"
)

// InputTokenPreflightReason은 provider 본문·사용자 식별자를 담지 않는 제한된 분류다.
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

// InputTokenPreflightReasons는 계측 가능한 분류의 복사본이다. 최초 실패도 counter 증가로
// 관측되도록 메트릭 소유자가 시작 시 0을 노출하는 데 사용한다.
func InputTokenPreflightReasons() []InputTokenPreflightReason {
	return []InputTokenPreflightReason{
		InputTokenReasonNone, InputTokenReasonInvalidRequest, InputTokenReasonNotFound,
		InputTokenReasonProvider4xx, InputTokenReasonProvider5xx, InputTokenReasonRateLimited,
		InputTokenReasonUnsupported, InputTokenReasonDeadlineExceeded, InputTokenReasonCanceled,
		InputTokenReasonUnknown,
	}
}

// Valid는 결과와 원인이 공개된 유한 분류에 속하는지 검사한다.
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
