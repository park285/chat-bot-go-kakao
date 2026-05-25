package sim

import (
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	MessageRoleSystem = messageRoleSystem
	MessageRoleUser   = messageRoleUser
)

//nolint:revive // 테스트 전용 export 함수로, 내부 타입 노출이 의도적이다.
func NewSimPromptComposer(prompts *prompt.Store, guard PromptGuard, logger *slog.Logger) *simPromptComposer {
	return newSimPromptComposer(prompts, guard, logger)
}

//nolint:revive // 테스트 전용 export 함수로, 내부 타입 노출이 의도적이다.
func NewStructuredSimPromptComposer(prompts *prompt.Store, guard PromptGuard, logger *slog.Logger) *simPromptComposer {
	return newStructuredSimPromptComposer(prompts, guard, logger)
}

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
