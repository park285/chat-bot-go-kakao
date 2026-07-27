package pipeline

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubMetadataRepo struct {
	calls            int
	appliedCalls     int
	sessionID        string
	err              error
	onceSessionFound *bool
}

func (s *stubMetadataRepo) IncrementTurnCount(_ context.Context, sessionID, _ string) error {
	s.calls++

	s.sessionID = sessionID

	return s.err
}

func (s *stubMetadataRepo) IncrementTurnCountOnce(_ context.Context, sessionID, _, _ string) (session.TurnCountApplyResult, error) {
	s.calls++

	s.sessionID = sessionID

	found := true

	if s.onceSessionFound != nil {
		found = *s.onceSessionFound
	}

	applied := found && s.calls == 1
	if applied {
		s.appliedCalls++
	}

	return session.TurnCountApplyResult{SessionFound: found, Applied: applied}, s.err
}

var (
	_ contracts.SessionMetadataRepo           = (*stubMetadataRepo)(nil)
	_ contracts.IdempotentSessionMetadataRepo = (*stubMetadataRepo)(nil)
)
