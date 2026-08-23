package session

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

var (
	errStoreUnavailable       = errors.New("session store unavailable")
	errIdempotencyKeyRequired = errors.New("session idempotency key is required")
)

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
	client   valkey.Client
	ttl      time.Duration
	memoryV2 *MemoryV2Runtime
}

func NewStore(client valkey.Client, ttl time.Duration) *Store {
	store := &Store{client: client, ttl: ttl}
	if client != nil {
		store.memoryV2 = NewMemoryV2Runtime(client, ttl)
	}

	return store
}

func (s *Store) Load(ctx context.Context, roomID, threadID, userID string) (Session, error) {
	if s == nil {
		return Session{}, fmt.Errorf("load session client: %w", errStoreUnavailable)
	}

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
	if err := s.appendTurnPair(ctx, roomID, threadID, userID, prompt, answer, usage, model, ""); err != nil {
		return fmt.Errorf("append turn pair: %w", err)
	}

	return nil
}

// AppendTurnPairIdempotent는 durable message identity로 일반 세션 append를 멱등 처리한다.
func (s *Store) AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	idempotencyKey = strings.TrimSpace(idempotencyKey)
	if idempotencyKey == "" {
		return errIdempotencyKeyRequired
	}

	if err := s.appendTurnPair(ctx, roomID, threadID, userID, prompt, answer, usage, model, idempotencyKey); err != nil {
		return fmt.Errorf("append turn pair idempotent: %w", err)
	}

	return nil
}

func (s *Store) appendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	if s == nil {
		return fmt.Errorf("append turn pair client: %w", errStoreUnavailable)
	}

	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("append turn pair client: %w", err)
	}

	if client == nil {
		return nil
	}

	if err := s.appendMemoryV2WithKey(ctx, sessionScopeID(roomID, threadID, userID), false, roomID, userID, prompt, answer, usage, model, idempotencyKey); err != nil {
		return fmt.Errorf("append turn pair: %w", err)
	}

	return nil
}

// AppendTurnPairManagedIdempotent는 durable message identity로 관리형 세션 append를 멱등 처리한다.
func (s *Store) AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	idempotencyKey = strings.TrimSpace(idempotencyKey)
	if idempotencyKey == "" {
		return errIdempotencyKeyRequired
	}

	if err := s.appendTurnPairManaged(ctx, sessionID, roomID, userID, prompt, answer, usage, model, idempotencyKey); err != nil {
		return fmt.Errorf("append managed turn pair idempotent: %w", err)
	}

	return nil
}

func (s *Store) appendTurnPairManaged(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	if s == nil {
		return fmt.Errorf("append managed turn pair client: %w", errStoreUnavailable)
	}

	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("append managed turn pair client: %w", err)
	}

	if client == nil {
		return nil
	}

	if err := s.appendMemoryV2WithKey(ctx, sessionScopeID(sessionID, "", ""), true, roomID, userID, prompt, answer, usage, model, idempotencyKey); err != nil {
		return fmt.Errorf("append managed turn pair: %w", err)
	}

	return nil
}

func (s *Store) Reset(ctx context.Context, roomID, threadID, userID string) error {
	if s == nil {
		return fmt.Errorf("reset session client: %w", errStoreUnavailable)
	}

	client, err := s.clientOrError()
	if err != nil {
		return fmt.Errorf("reset session client: %w", err)
	}

	if client == nil {
		return nil
	}

	if err := s.memoryV2.repo.DeleteSessionBundle(ctx, sessionScopeID(roomID, threadID, userID)); err != nil {
		return fmt.Errorf("reset memoryv2 session: %w", err)
	}

	return nil
}

func (s *Store) CloseContext(ctx context.Context) error {
	if s == nil || s.memoryV2 == nil {
		return nil
	}

	runtime := s.memoryV2
	runtime.compactPoolMu.Lock()

	runtime.compactPoolClosed = true

	pool := runtime.compactPool
	runtime.compactPoolMu.Unlock()

	if pool == nil {
		return nil
	}

	if err := pool.CloseContext(ctx); err != nil {
		return fmt.Errorf("close memoryv2 compaction pool: %w", err)
	}

	return nil
}

func (s *Store) Close() error {
	if err := s.CloseContext(context.Background()); err != nil {
		return fmt.Errorf("close session store: %w", err)
	}

	return nil
}

func (s *Store) CompactionPoolSnapshot() (workerpool.ManagedSnapshot, bool) {
	if s == nil || s.memoryV2 == nil {
		return workerpool.ManagedSnapshot{}, false
	}

	s.memoryV2.compactPoolMu.Lock()

	pool := s.memoryV2.compactPool
	s.memoryV2.compactPoolMu.Unlock()

	if pool == nil {
		return workerpool.ManagedSnapshot{Outcomes: make(map[workerpool.JobOutcome]uint64)}, true
	}

	return pool.Snapshot(), true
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
