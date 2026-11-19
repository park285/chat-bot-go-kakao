package ai

import (
	"errors"
	"fmt"
	"net"
)

type ProviderStatusError struct {
	Operation  string
	StatusCode int
	Code       string
	Type       string
	Param      string
	RequestID  string
}

func (e *ProviderStatusError) Error() string {
	msg := fmt.Sprintf("%s status %d", e.Operation, e.StatusCode)
	if errType := providerErrorToken(e.Type); errType != "" {
		msg += " type=" + errType
	}

	if code := providerErrorToken(e.Code); code != "" {
		msg += " code=" + code
	}

	if param := providerErrorToken(e.Param); param != "" {
		msg += " param=" + param
	}

	if requestID := providerErrorToken(e.RequestID); requestID != "" {
		msg += " request_id=" + requestID
	}

	return msg
}

func (e *ProviderStatusError) HTTPStatusCode() int { return e.StatusCode }

func (e *ProviderStatusError) ProviderCode() string { return providerErrorToken(e.Code) }

type ProviderTransportError struct {
	operation string
	timeout   bool
}

func NewProviderTransportError(operation string, netErr net.Error) *ProviderTransportError {
	return &ProviderTransportError{operation: operation, timeout: netErr.Timeout()}
}

func (e *ProviderTransportError) Error() string { return e.operation + " transport failed" }

func (e *ProviderTransportError) Timeout() bool { return e.timeout }

func (e *ProviderTransportError) Temporary() bool { return false }

func IsProviderStatus(err error, statusCode int) bool {
	got, ok := ProviderStatusCode(err)
	return ok && got == statusCode
}

func ProviderStatusCode(err error) (int, bool) {
	if statusErr, ok := errors.AsType[interface {
		error
		HTTPStatusCode() int
	}](err); ok {
		return statusErr.HTTPStatusCode(), true
	}

	return 0, false
}

func ProviderErrorCode(err error) string {
	if codeErr, ok := errors.AsType[interface {
		error
		ProviderCode() string
	}](err); ok {
		return codeErr.ProviderCode()
	}

	return ""
}

func providerErrorToken(value string) string {
	if value == "" || len(value) > 64 {
		return ""
	}

	for i := range len(value) {
		c := value[i]
		switch {
		case c >= 'a' && c <= 'z', c >= 'A' && c <= 'Z', c >= '0' && c <= '9':
		case c == '_' || c == '.' || c == '-' || c == '[' || c == ']':
		default:
			return ""
		}
	}

	return value
}
