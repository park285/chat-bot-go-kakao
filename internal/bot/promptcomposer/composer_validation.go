package promptcomposer

import (
	"errors"
	"fmt"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type ValidationError struct {
	cause error
}

func (e *ValidationError) Error() string { return e.cause.Error() }
func (e *ValidationError) Unwrap() error { return e.cause }

type promptOrderState struct {
	seenInvariant bool
	seenDeveloper bool
	seenData      bool
}

func (s *promptOrderState) accept(role string, index int) (bool, error) {
	switch role {
	case messageRoleSystem:
		if s.seenDeveloper || s.seenData {
			return false, fmt.Errorf("validate prompt bundle: invariant message at index %d appears after developer or data", index)
		}

		s.seenInvariant = true

		return false, nil
	case messageRoleDeveloper:
		if !s.seenInvariant {
			return false, fmt.Errorf("validate prompt bundle: developer message at index %d appears before invariant", index)
		}

		if s.seenData {
			return false, fmt.Errorf("validate prompt bundle: developer message at index %d appears after data", index)
		}

		s.seenDeveloper = true

		return false, nil
	default:
		if !s.seenDeveloper {
			return false, fmt.Errorf("validate prompt bundle: data message at index %d appears before developer", index)
		}

		s.seenData = true

		return true, nil
	}
}

func (c *Composer) validatePromptBundle(messages []cliproxy.Message) error {
	if len(messages) == 0 {
		return nil
	}

	parts := make([]string, 0, len(messages))
	state := promptOrderState{}

	for i, message := range messages {
		role := strings.ToLower(strings.TrimSpace(message.Role))

		isData, err := state.accept(role, i)
		if err != nil {
			return fmt.Errorf("validate message order: %w", err)
		}

		if !isData {
			continue
		}

		if trimmed := strings.TrimSpace(message.Content); trimmed != "" {
			parts = append(parts, trimmed)
		}
	}

	if !state.seenInvariant {
		return errors.New("validate prompt bundle: missing invariant prefix")
	}

	if !state.seenDeveloper {
		return errors.New("validate prompt bundle: missing developer prefix")
	}

	if len(parts) == 0 {
		return nil
	}

	if c.guard == nil {
		return fmt.Errorf("validate prompt bundle: %w", promptguard.ErrGuardUnavailable)
	}

	if _, err := c.guard.Check(promptguard.CheckRequest{
		Text:        promptguard.JoinParts(parts...),
		Source:      promptguard.SourcePromptBundle,
		Enforcement: promptguard.EnforcementInteractive,
	}); err != nil {
		return fmt.Errorf("validate prompt bundle: %w", err)
	}

	return nil
}

func (c *Composer) ValidationCause(err error) error {
	var validationErr *ValidationError

	if errors.As(err, &validationErr) {
		return validationErr.cause
	}

	return nil
}

func (c *Composer) filterSafeSession(sess session.Session) session.Session {
	filtered := sess

	filtered.Turns = make([]session.Turn, 0, len(sess.Turns))

	rejected := 0
	unavailable := 0

	if strings.TrimSpace(sess.Summary) != "" {
		if c.sessionContextAllowed(sess.Summary, &rejected, &unavailable) {
			filtered.Summary = sess.Summary
		} else {
			filtered.Summary = ""
		}
	}

	for _, turn := range sess.Turns {
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}

		if c.sessionContextAllowed(turn.Content, &rejected, &unavailable) {
			filtered.Turns = append(filtered.Turns, turn)
		}
	}

	if c.logger != nil && (rejected > 0 || unavailable > 0) {
		c.logger.Warn("session_context_excluded",
			slog.Int("guard_rejected", rejected),
			slog.Int("guard_unavailable", unavailable),
		)
	}

	return filtered
}

func (c *Composer) sessionContextAllowed(text string, rejected, unavailable *int) bool {
	if c.guard == nil {
		(*unavailable)++

		return false
	}

	_, err := c.guard.Check(promptguard.CheckRequest{
		Text:        text,
		Source:      promptguard.SourceSessionContext,
		Enforcement: promptguard.EnforcementPersistent,
	})
	if err == nil {
		return true
	}

	var blocked *promptguard.BlockedError

	if errors.As(err, &blocked) {
		(*rejected)++
	} else {
		(*unavailable)++
	}

	return false
}
