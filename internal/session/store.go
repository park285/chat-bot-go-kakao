package session

import (
	"context"
	"errors"
	"fmt"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

var errStoreUnavailable = errors.New("session store unavailable")

type Turn struct {
	Role      string    `json:"role"`
	Content   string    `json:"content"`
	CreatedAt time.Time `json:"createdAt"`
}

type Session struct {
	Summary string `json:"summary,omitempty"` // 압축 요약 (빈 문자열이면 요약 없음)
	Turns   []Turn `json:"turns"`
}

type Store struct {
	client    valkey.Client
	ttl       time.Duration
	maxRecent int
	memoryV2  *memoryV2Runtime
}

func NewStore(client valkey.Client, ttl time.Duration, maxRecent int) *Store {
	store := &Store{client: client, ttl: ttl, maxRecent: maxRecent}
	if client != nil {
		store.memoryV2 = newMemoryV2Runtime(client, ttl)
	}

	return store
}

func (s *Store) Load(ctx context.Context, roomID, threadID, userID string) (Session, error) {
	client, err := s.clientOrError()
	if err != nil {
		return Session{}, fmt.Errorf("load session client: %w", err)
	}

	if client == nil {
		return Session{}, nil
	}

	session, err := s.loadMemoryV2(ctx, sessionScopeID(roomID, threadID, userID))
	if err != nil {
		return Session{}, fmt.Errorf("load session: %w", err)
	}

	return session, nil
}

func (s *Store) AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("append turn pair client: %w", err)
	}

	if client == nil {
		return nil
	}

	if err := s.appendMemoryV2(ctx, sessionScopeID(roomID, threadID, userID), roomID, userID, prompt, answer, usage, model); err != nil {
		return fmt.Errorf("append turn pair: %w", err)
	}

	return nil
}

// AppendTurnPairManaged는 관리형 세션에 턴을 추가한다.
func (s *Store) AppendTurnPairManaged(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("append managed turn pair client: %w", err)
	}

	if client == nil {
		return nil
	}

	if err := s.appendMemoryV2(ctx, sessionScopeID(sessionID, "", ""), roomID, userID, prompt, answer, usage, model); err != nil {
		return fmt.Errorf("append managed turn pair: %w", err)
	}

	return nil
}

func (s *Store) Reset(ctx context.Context, roomID, threadID, userID string) error {
	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("reset session client: %w", err)
	}

	if client == nil {
		return nil
	}

	if err := s.memoryV2.repo.DeleteSession(ctx, sessionScopeID(roomID, threadID, userID)); err != nil {
		return fmt.Errorf("reset memoryv2 session: %w", err)
	}

	return nil
}

func (s *Store) clientOrError() (valkey.Client, error) {
	if s == nil {
		return nil, errStoreUnavailable
	}

	if s.client == nil {
		return nil, errStoreUnavailable
	}

	return s.client, nil
}

func sessionKey(roomID, threadID, userID string) string {
	return "chatbot:session:{" + sessionScopeID(roomID, threadID, userID) + "}"
}
