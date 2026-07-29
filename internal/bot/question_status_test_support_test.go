package bot

import (
	"context"
	"fmt"
)

func (s *stubUserPreferences) ThreadRepliesEnabled(ctx context.Context, _ string) (bool, error) {
	s.threadReplyReads++

	if s.threadReadStart != nil {
		select {
		case s.threadReadStart <- struct{}{}:
		default:
		}
	}

	if s.threadReadBlock != nil {
		select {
		case <-s.threadReadBlock:
		case <-ctx.Done():
			return true, fmt.Errorf("wait for thread preference release: %w", ctx.Err())
		}
	}

	if !s.threadRepliesSet && s.threadRepliesErr == nil {
		return true, nil
	}

	return s.threadReplies, s.threadRepliesErr
}

func (s *stubUserPreferences) SetThreadRepliesEnabled(_ context.Context, _ string, enabled bool) error {
	s.setThreadCalls++

	s.setThreadReplies = enabled

	return s.setThreadErr
}

func (s *stubUserPreferences) PersonaID(_ context.Context, _ string) (string, error) {
	s.personaReads++

	return s.personaID, s.personaErr
}

func (s *stubUserPreferences) SetPersonaID(_ context.Context, _, personaID string) error {
	s.setPersonaCalls++

	s.setPersonaArgs = append(s.setPersonaArgs, personaID)

	if s.setPersonaErr != nil {
		return s.setPersonaErr
	}

	s.personaID = personaID

	return nil
}
