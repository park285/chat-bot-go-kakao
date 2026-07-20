package sim

import (
	"sync"
	"time"
)

const (
	messageRoleSystem    = "system"
	messageRoleDeveloper = "developer"
	messageRoleUser      = "user"
	messageRoleAssistant = "assistant"
)

var koreaStandardTime = func() *time.Location {
	loc, err := time.LoadLocation("Asia/Seoul")
	if err != nil {
		return time.UTC
	}

	return loc
}()

var (
	currentTimeInKSTMu sync.Mutex
	currentTimeInKST   = func() time.Time { return time.Now().In(koreaStandardTime) }
)

type promptValidationError struct {
	cause error
}

func (e *promptValidationError) Error() string { return e.cause.Error() }
func (e *promptValidationError) Unwrap() error { return e.cause }

func currentTimeInKSTNow() time.Time {
	currentTimeInKSTMu.Lock()

	fn := currentTimeInKST
	currentTimeInKSTMu.Unlock()

	return fn()
}
