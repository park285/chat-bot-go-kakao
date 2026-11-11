package answer

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubSessionStore struct {
	loadSession    session.Session
	loadErr        error
	appendErr      error
	appendCalls    int
	cleanupCalls   int
	cleanupErr     error
	lastSessionID  string
	lastCleanupID  string
	lastCleanupSID string
	lastRoomID     string
	lastUserID     string
	lastUsage      ai.TokenUsage
	lastPrompt     string
	lastAnswer     string
}

func (s *stubSessionStore) Load(context.Context, string) (session.Session, error) {
	return s.loadSession, s.loadErr
}

func (s *stubSessionStore) AppendTurnPairIdempotent(_ context.Context, sessionID, roomID, userID, promptText, answer string, usage ai.TokenUsage, _, _ string) error {
	s.appendCalls++

	s.lastSessionID = sessionID
	s.lastRoomID = roomID
	s.lastUserID = userID
	s.lastUsage = usage
	s.lastPrompt = promptText
	s.lastAnswer = answer

	return s.appendErr
}

func (s *stubSessionStore) CompactBeforeGeneration(context.Context, string, string, int, bool) (bool, error) {
	return false, nil
}

func (s *stubSessionStore) InputAdmissionLimit(string) int { return 0 }

func (s *stubSessionStore) RemoveAppliedExchange(_ context.Context, sessionID, idempotencyKey string) error {
	s.cleanupCalls++

	s.lastCleanupID = idempotencyKey
	s.lastCleanupSID = sessionID

	return s.cleanupErr
}

var (
	_ SessionStore              = (*stubSessionStore)(nil)
	_ SessionIdempotencyCleaner = (*stubSessionStore)(nil)
)
