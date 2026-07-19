package answer

import (
	"context"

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
	_ SessionMetadataRepo           = (*stubMetadataRepo)(nil)
	_ IdempotentSessionMetadataRepo = (*stubMetadataRepo)(nil)
)

type stubMemoryCapture struct {
	calls      int
	captureIDs []string
	roomID     string
	userID     string
	threadID   string
	answer     string
	err        error
}

func (s *stubMemoryCapture) Capture(_ context.Context, captureID, roomID, userID, threadID, _, answer, _ string) error {
	s.calls++

	s.captureIDs = append(s.captureIDs, captureID)
	s.roomID = roomID
	s.userID = userID
	s.threadID = threadID
	s.answer = answer

	return s.err
}

func (s *stubMemoryCapture) Enqueue(_ context.Context, roomID, userID, threadID, _, answer, _ string) {
	s.calls++

	s.roomID = roomID
	s.userID = userID
	s.threadID = threadID
	s.answer = answer
}

var _ MemoryCaptureCoordinator = (*stubMemoryCapture)(nil)
