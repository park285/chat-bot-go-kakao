package cliproxy

import (
	"errors"
	"fmt"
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
	var statusErr *providerStatusError

	return errors.As(err, &statusErr) && statusErr.statusCode == statusCode
}

func contentFreeProviderStatusError(operation string, statusCode int) *providerStatusError {
	return &providerStatusError{operation: operation, statusCode: statusCode}
}
