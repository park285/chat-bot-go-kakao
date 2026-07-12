package sim

import (
	"errors"
	"fmt"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

const omittedSimChatContent = "Instruction-like chat content omitted."

func filterSimCompactionSession(guard PromptGuard, sess session.Session) (session.Session, int, error) {
	filtered := sess

	filtered.Turns = append([]session.Turn(nil), sess.Turns...)

	rejected := 0

	if strings.TrimSpace(filtered.Summary) != "" {
		blocked, err := checkSimCompactionChatText(guard, filtered.Summary)
		if err != nil {
			return session.Session{}, 0, fmt.Errorf("check simulation summary for compaction: %w", err)
		}

		if blocked {
			filtered.Summary = omittedSimChatContent
			rejected++
		}
	}

	for i := range filtered.Turns {
		blocked, err := checkSimCompactionChatText(guard, filtered.Turns[i].Content)
		if err != nil {
			return session.Session{}, 0, fmt.Errorf("check simulation turn %d for compaction: %w", i, err)
		}

		if blocked {
			filtered.Turns[i].Content = omittedSimChatContent
			rejected++
		}
	}

	return filtered, rejected, nil
}

func filterSimCompactionHistory(guard PromptGuard, history []simstate.TurnRecord) ([]simstate.TurnRecord, int, error) {
	filtered := make([]simstate.TurnRecord, 0, len(history))
	rejected := 0

	for i := range history {
		record := history[i]
		if err := validateSimStateWithGuard(guard, &record.State); err != nil {
			blocked, unavailable := classifySimGuardError(err)
			if unavailable {
				return nil, 0, promptguard.ErrGuardUnavailable
			}

			if blocked {
				rejected++
				continue
			}
		}

		blocked, err := checkSimCompactionChatText(guard, record.Reason)
		if err != nil {
			return nil, 0, fmt.Errorf("check simulation history reason %d: %w", i, err)
		}

		if blocked {
			record.Reason = omittedSimChatContent
			rejected++
		}

		filtered = append(filtered, record)
	}

	return filtered, rejected, nil
}

func checkSimCompactionChatText(guard PromptGuard, text string) (bool, error) {
	err := checkSimGuard(guard, text, promptguard.SourceChatLog, promptguard.EnforcementPersistent)
	if err == nil {
		return false, nil
	}

	blocked, unavailable := classifySimGuardError(err)
	if unavailable {
		return false, promptguard.ErrGuardUnavailable
	}

	return blocked, nil
}

func classifySimGuardError(err error) (blocked, unavailable bool) {
	var rejected *promptguard.BlockedError

	if errors.As(err, &rejected) {
		return true, false
	}

	return false, true
}
