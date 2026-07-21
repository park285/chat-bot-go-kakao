package cliproxy

import (
	"errors"
	"fmt"

	"github.com/openai/openai-go/v3"
)

type providerStatusError struct {
	operation  string
	statusCode int
}

func (e *providerStatusError) Error() string {
	return fmt.Sprintf("%s status %d", e.operation, e.statusCode)
}

// IsProviderStatus는 응답 본문을 읽거나 노출하지 않고 provider HTTP status만 비교한다.
func IsProviderStatus(err error, statusCode int) bool {
	got, ok := ProviderStatusCode(err)

	return ok && got == statusCode
}

// ProviderStatusCode는 provider 본문을 노출하지 않고 HTTP status만 반환한다.
func ProviderStatusCode(err error) (int, bool) {
	var statusErr *providerStatusError

	if errors.As(err, &statusErr) {
		return statusErr.statusCode, true
	}

	var apiErr *openai.Error

	if errors.As(err, &apiErr) && apiErr.StatusCode > 0 {
		return apiErr.StatusCode, true
	}

	return 0, false
}

func contentFreeProviderStatusError(operation string, statusCode int) *providerStatusError {
	return &providerStatusError{operation: operation, statusCode: statusCode}
}
