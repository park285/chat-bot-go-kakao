package stock

import (
	"errors"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

var (
	ErrProviderAccessBlocked = errors.New("stock provider access is blocked")
	ErrProviderRateLimited   = errors.New("stock provider rate limit is exceeded")
	ErrProviderFailure       = errors.New("stock provider request failed")
)

// ProviderError는 시세 provider 실패를 Category의 stock sentinel로 분류한다.
// Class는 stock_cards_failed 로그의 error_class 값이며 provider 오류 종류를 포함한다.
type ProviderError struct {
	Category error
	Class    string
	Err      error
}

func (e *ProviderError) Error() string {
	return e.Err.Error()
}

func (e *ProviderError) Unwrap() []error {
	return []error{e.Category, e.Err}
}

func classifyProviderError(err error) error {
	apiError, ok := errors.AsType[*tossinvest.APIError](err)
	if !ok {
		return err
	}

	switch apiError.Kind {
	case tossinvest.ErrorForbidden:
		return &ProviderError{Category: ErrProviderAccessBlocked, Class: "ip_forbidden", Err: err}
	case tossinvest.ErrorRateLimited:
		return &ProviderError{Category: ErrProviderRateLimited, Class: "rate_limited", Err: err}
	case tossinvest.ErrorBadRequest, tossinvest.ErrorUnauthorized, tossinvest.ErrorNotFound, tossinvest.ErrorProvider:
		return &ProviderError{Category: ErrProviderFailure, Class: "provider_" + string(apiError.Kind), Err: err}
	default:
		return &ProviderError{Category: ErrProviderFailure, Class: "provider_unknown", Err: err}
	}
}
