package sim

import (
	"log/slog"
	"sync"
	"testing"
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

var fixedPromptClockMu sync.Mutex

func WithFixedPromptClock(t *testing.T, when time.Time) {
	t.Helper()
	fixedPromptClockMu.Lock()
	currentTimeInKSTMu.Lock()
	prev := currentTimeInKST

	currentTimeInKST = func() time.Time { return when }
	currentTimeInKSTMu.Unlock()

	t.Cleanup(func() {
		currentTimeInKSTMu.Lock()
		currentTimeInKST = prev
		currentTimeInKSTMu.Unlock()
		fixedPromptClockMu.Unlock()
	})
}
