package generation

import (
	"context"
	"errors"
	"net/http"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

func (e Engine) observeInputTokenPreflight(err error) {
	outcome := llmmetrics.InputTokenPreflightCounted

	if err != nil {
		outcome = llmmetrics.InputTokenPreflightFailed

		if errors.Is(err, cliproxy.ErrInputTokenCountUnsupported) {
			outcome = llmmetrics.InputTokenPreflightSkipped
		}
	}

	reason := inputTokenPreflightReason(err)

	if metrics := llmMetrics(e.Deps); metrics != nil {
		metrics.ObserveInputTokenPreflight(outcome, reason)
	}
}

func inputTokenPreflightReason(err error) llmmetrics.InputTokenPreflightReason {
	switch {
	case err == nil:
		return llmmetrics.InputTokenReasonNone
	case errors.Is(err, context.Canceled):
		return llmmetrics.InputTokenReasonCanceled
	case errors.Is(err, context.DeadlineExceeded):
		return llmmetrics.InputTokenReasonDeadlineExceeded
	}

	if status, ok := cliproxy.ProviderStatusCode(err); ok {
		return inputTokenPreflightStatusReason(status, cliproxy.ProviderErrorCode(err))
	}

	if errors.Is(err, cliproxy.ErrInputTokenCountUnsupported) {
		return llmmetrics.InputTokenReasonUnsupported
	}

	return llmmetrics.InputTokenReasonUnknown
}

func inputTokenPreflightStatusReason(status int, code string) llmmetrics.InputTokenPreflightReason {
	switch {
	case status == http.StatusNotFound:
		// 404만으로 endpoint 미지원과 잘못된 경로를 구별할 수 없다.
		return llmmetrics.InputTokenReasonNotFound
	case status == http.StatusTooManyRequests:
		return llmmetrics.InputTokenReasonRateLimited
	case status >= http.StatusInternalServerError:
		return llmmetrics.InputTokenReasonProvider5xx
	case status >= http.StatusBadRequest:
		switch code {
		case "invalid_value", "unknown_parameter", "invalid_type", "missing_required_parameter":
			return llmmetrics.InputTokenReasonInvalidRequest
		default:
			return llmmetrics.InputTokenReasonProvider4xx
		}
	default:
		return llmmetrics.InputTokenReasonUnknown
	}
}
