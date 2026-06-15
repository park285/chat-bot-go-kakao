package sim

import (
	"time"
)

const (
	MessageRoleSystem = messageRoleSystem
	MessageRoleUser   = messageRoleUser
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
