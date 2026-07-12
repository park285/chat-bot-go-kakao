package law

import (
	"errors"
	"fmt"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (c Controller) filterLawSessionContext(sess session.Session) (session.Session, error) {
	filtered := sess

	filtered.Turns = make([]session.Turn, 0, len(sess.Turns))

	rejected := 0

	keep := func(text string) (bool, error) {
		if strings.TrimSpace(text) == "" {
			return false, nil
		}

		if c.Deps.Guard == nil {
			return false, promptguard.ErrGuardUnavailable
		}

		_, err := c.Deps.Guard.Check(promptguard.CheckRequest{
			Text:        text,
			Source:      promptguard.SourceSessionContext,
			Enforcement: promptguard.EnforcementPersistent,
		})
		if err == nil {
			return true, nil
		}

		var blocked *promptguard.BlockedError

		if errors.As(err, &blocked) {
			rejected++

			return false, nil
		}

		return false, fmt.Errorf("check law session context: %w", promptguard.ErrGuardUnavailable)
	}

	if strings.TrimSpace(sess.Summary) != "" {
		allowed, err := keep(sess.Summary)
		if err != nil {
			return session.Session{}, fmt.Errorf("filter law session summary: %w", err)
		}

		if allowed {
			filtered.Summary = sess.Summary
		} else {
			filtered.Summary = ""
		}
	}

	for _, turn := range sess.Turns {
		allowed, err := keep(turn.Content)
		if err != nil {
			return session.Session{}, fmt.Errorf("filter law session turn: %w", err)
		}

		if allowed {
			filtered.Turns = append(filtered.Turns, turn)
		}
	}

	if rejected > 0 && c.Deps.Logger != nil {
		c.Deps.Logger.Warn("law_session_context_excluded", slog.Int("guard_rejected", rejected))
	}

	return filtered, nil
}
