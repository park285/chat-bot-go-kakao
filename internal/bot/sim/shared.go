package sim

import (
	"strings"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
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

func sessionTurnMessages(sess session.Session) []cliproxy.Message {
	var messages []cliproxy.Message

	if trimmed := strings.TrimSpace(sess.Summary); trimmed != "" {
		msg := prompt.BuildUntrustedContextMessage("simulation session memory", trimmed)
		if msg.Content != "" {
			messages = append(messages, msg)
		}
	}

	messages = append(messages, normalizeSessionTurns(sess.Turns)...)

	return messages
}

func normalizeSessionTurns(turns []session.Turn) []cliproxy.Message {
	messages := make([]cliproxy.Message, 0, len(turns))
	for _, turn := range turns {
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}

		role := strings.ToLower(strings.TrimSpace(turn.Role))
		if role != messageRoleAssistant {
			role = messageRoleUser
		}

		messages = append(messages, cliproxy.Message{Role: role, Content: turn.Content})
	}

	return messages
}
