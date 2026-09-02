package sim

import (
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	messageRoleSystem    = "system"
	messageRoleDeveloper = "developer"
	messageRoleUser      = "user"
	messageRoleAssistant = "assistant"
)

type promptValidationError struct {
	cause error
}

func (e *promptValidationError) Error() string { return e.cause.Error() }
func (e *promptValidationError) Unwrap() error { return e.cause }

// currentTime은 주입된 시계가 있으면 그것을, 없으면 KST 현재 시각을 돌려준다.
func (s Controller) currentTime() time.Time {
	if s.Deps.Now != nil {
		return s.Deps.Now()
	}

	return time.Now().In(types.KSTZone)
}
