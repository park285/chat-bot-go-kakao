package session

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

var (
	errStoreUnavailable       = errors.New("session store unavailable")
	errIdempotencyKeyRequired = errors.New("session idempotency key is required")
	errSessionIDRequired      = errors.New("session id is required")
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

func (s *Store) Load(ctx context.Context, sessionID string) (Session, error) {
	if s == nil {
		return Session{}, fmt.Errorf("load session client: %w", errStoreUnavailable)
	}

	if _, err := s.clientOrError(); err != nil {
		return Session{}, fmt.Errorf("load session client: %w", err)
	}

	sid, err := storeSessionID(sessionID)
	if err != nil {
		return Session{}, fmt.Errorf("load session: %w", err)
	}

	session, err := s.loadMemoryV2(ctx, sid)
	if err != nil {
		return Session{}, fmt.Errorf("load session: %w", err)
	}

	return session, nil
}

// 저장 범위는 세션 ID 하나이며, roomID·userID는 그 owner의 세션 인덱스와 활성 포인터 갱신에만 쓴다.
func (s *Store) AppendTurnPairIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage ai.TokenUsage, model, idempotencyKey string) error {
	idempotencyKey = strings.TrimSpace(idempotencyKey)
	if idempotencyKey == "" {
		return errIdempotencyKeyRequired
	}

	if err := s.appendTurnPair(ctx, sessionID, roomID, userID, prompt, answer, usage, model, idempotencyKey); err != nil {
		return fmt.Errorf("append managed turn pair idempotent: %w", err)
	}

	return nil
}

func (s *Store) appendTurnPair(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage ai.TokenUsage, model, idempotencyKey string) error {
	if s == nil {
		return fmt.Errorf("append managed turn pair client: %w", errStoreUnavailable)
	}

	if _, err := s.clientOrError(); err != nil {
		return fmt.Errorf("append managed turn pair client: %w", err)
	}

	sid, err := storeSessionID(sessionID)
	if err != nil {
		return fmt.Errorf("append managed turn pair: %w", err)
	}

	if err := s.appendMemoryV2WithKey(ctx, sid, roomID, userID, prompt, answer, usage, model, idempotencyKey); err != nil {
		return fmt.Errorf("append managed turn pair: %w", err)
	}

	return nil
}

func (s *Store) Reset(ctx context.Context, sessionID string) error {
	if s == nil {
		return fmt.Errorf("reset session client: %w", errStoreUnavailable)
	}

	if _, err := s.clientOrError(); err != nil {
		return fmt.Errorf("reset session client: %w", err)
	}

	sid, err := storeSessionID(sessionID)
	if err != nil {
		return fmt.Errorf("reset memoryv2 session: %w", err)
	}

	if err := s.memoryV2.repo.DeleteSessionBundle(ctx, sid); err != nil {
		return fmt.Errorf("reset memoryv2 session: %w", err)
	}

	return nil
}

// storeSessionID는 빈 ID를 거절한다. 빈 ID는 모든 호출자가 `chatbot:session:{}:*` 번들 하나를 공유하게 만든다.
func storeSessionID(sessionID string) (string, error) {
	sid := strings.TrimSpace(sessionID)
	if sid == "" {
		return "", errSessionIDRequired
	}

	return sid, nil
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
