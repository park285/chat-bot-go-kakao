package promptcomposer

import (
	"time"
)

func SetCurrentTimeInKST(fn func() time.Time) func() {
	currentTimeInKSTMu.Lock()

	prev := currentTimeInKST

	currentTimeInKST = fn
	currentTimeInKSTMu.Unlock()

	return func() {
		currentTimeInKSTMu.Lock()

		currentTimeInKST = prev
		currentTimeInKSTMu.Unlock()
	}
}

const (
	MessageRoleSystem    = messageRoleSystem
	MessageRoleDeveloper = messageRoleDeveloper
	MessageRoleUser      = messageRoleUser
)
