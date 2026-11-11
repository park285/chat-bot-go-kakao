package pipeline

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubSessionStore struct {
	loadSession         session.Session
	loadErr             error
	appendErr           error
	appendCalls         int
	managedCalls        int
	cleanupCalls        int
	cleanupErr          error
	lastManagedID       string
	lastCleanupID       string
	lastCleanupSID      string
	lastCleanupRoomID   string
	lastCleanupThreadID string
	lastCleanupUserID   string
	lastRoomID          string
	lastThreadID        string
	lastUserID          string
	lastUsage           ai.TokenUsage
	lastPrompt          string
	lastAnswer          string
}

func (s *stubSessionStore) Load(_ context.Context, _, _, _ string) (session.Session, error) {
	return s.loadSession, s.loadErr
}

func (s *stubSessionStore) AppendTurnPair(_ context.Context, roomID, threadID, userID, promptText, answer string, usage ai.TokenUsage, _ string) error {
	s.appendCalls++

	s.lastRoomID = roomID
	s.lastThreadID = threadID
	s.lastUserID = userID
	s.lastUsage = usage
	s.lastPrompt = promptText
	s.lastAnswer = answer

	return s.appendErr
}

func (s *stubSessionStore) AppendTurnPairManaged(_ context.Context, sessionID, roomID, userID, promptText, answer string, usage ai.TokenUsage, _ string) error {
	s.managedCalls++

	s.lastManagedID = sessionID
	s.lastRoomID = roomID
	s.lastUserID = userID
	s.lastUsage = usage
	s.lastPrompt = promptText
	s.lastAnswer = answer

	return s.appendErr
}

func (s *stubSessionStore) AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, promptText, answer string, usage ai.TokenUsage, model, _ string) error {
	if err := s.AppendTurnPair(ctx, roomID, threadID, userID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append idempotent turn pair: %w", err)
	}

	return nil
}

func (s *stubSessionStore) AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, promptText, answer string, usage ai.TokenUsage, model, _ string) error {
	if err := s.AppendTurnPairManaged(ctx, sessionID, roomID, userID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append managed idempotent turn pair: %w", err)
	}

	return nil
}

func (s *stubSessionStore) Reset(_ context.Context, _, _, _ string) error {
	return nil
}

func (s *stubSessionStore) CompactBeforeGeneration(context.Context, string, string, string, string, int, bool) (bool, error) {
	return false, nil
}

func (s *stubSessionStore) InputAdmissionLimit(string) int { return 0 }

func (s *stubSessionStore) RemoveAppliedExchange(_ context.Context, roomID, threadID, userID, idempotencyKey string) error {
	s.cleanupCalls++

	s.lastCleanupID = idempotencyKey
	s.lastCleanupRoomID = roomID
	s.lastCleanupThreadID = threadID
	s.lastCleanupUserID = userID

	return s.cleanupErr
}

func (s *stubSessionStore) RemoveManagedAppliedExchange(_ context.Context, sessionID, idempotencyKey string) error {
	s.cleanupCalls++

	s.lastCleanupID = idempotencyKey
	s.lastCleanupSID = sessionID

	return s.cleanupErr
}

var (
	_ contracts.SessionStore              = (*stubSessionStore)(nil)
	_ contracts.SessionIdempotencyCleaner = (*stubSessionStore)(nil)
)
