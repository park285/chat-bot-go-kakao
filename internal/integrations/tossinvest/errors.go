package tossinvest

import (
	"fmt"
	"net/http"
	"time"
)

type ErrorKind string

const (
	ErrorBadRequest   ErrorKind = "bad_request"
	ErrorUnauthorized ErrorKind = "unauthorized"
	ErrorForbidden    ErrorKind = "forbidden"
	ErrorNotFound     ErrorKind = "not_found"
	ErrorRateLimited  ErrorKind = "rate_limited"
	ErrorProvider     ErrorKind = "provider_error"
)

type APIError struct {
	Operation  string
	Kind       ErrorKind
	StatusCode int
	Code       string
	RequestID  string
	RetryAfter time.Duration
}

func (e *APIError) Error() string {
	if e.Code != "" {
		return fmt.Sprintf("tossinvest %s failed: status=%d kind=%s code=%s", e.Operation, e.StatusCode, e.Kind, e.Code)
	}

	return fmt.Sprintf("tossinvest %s failed: status=%d kind=%s", e.Operation, e.StatusCode, e.Kind)
}

func errorKindForStatus(status int) ErrorKind {
	switch status {
	case http.StatusBadRequest:
		return ErrorBadRequest
	case http.StatusUnauthorized:
		return ErrorUnauthorized
	case http.StatusForbidden:
		return ErrorForbidden
	case http.StatusNotFound:
		return ErrorNotFound
	case http.StatusTooManyRequests:
		return ErrorRateLimited
	default:
		return ErrorProvider
	}
}
