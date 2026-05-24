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

func NewSimPromptComposer(prompts *prompt.Store, guard PromptGuard, logger *slog.Logger) *simPromptComposer {
	return newSimPromptComposer(prompts, guard, logger)
}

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
