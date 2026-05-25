package image

import (
	"context"
	"fmt"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type InMemoryPendingStore struct {
	mu    sync.Mutex
	items map[string]*PendingRecord
	now   func() time.Time
}

func NewInMemoryPendingStore() *InMemoryPendingStore {
	return &InMemoryPendingStore{
		items: make(map[string]*PendingRecord),
		now:   time.Now,
	}
}

func (s *InMemoryPendingStore) Store(ctx context.Context, prompt string, meta *MessageMeta) error {
	return s.StoreWithKind(ctx, prompt, parse.CommandAskImage, meta) //nolint:wrapcheck // 같은 저장소의 kind 지정 variant로 위임한다.
}

func (s *InMemoryPendingStore) StoreWithKind(_ context.Context, prompt string, kind parse.CommandKind, meta *MessageMeta) error {
	keys, err := PendingStoreKeys(meta)
	if err != nil {
		return fmt.Errorf("resolve pending image keys: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := s.now()
	for candidate, item := range s.items {
		if now.Sub(item.StoredAt) > PendingTTL {
			delete(s.items, candidate)
		}
	}

	record := NewPendingRecord(prompt, kind, meta, now)

	for _, key := range keys {
		s.items[key] = &record
	}

	return nil
}

//nolint:nilnil // bool=false로 미존재를 표현하는 저장소 계약이다.
func (s *InMemoryPendingStore) Take(_ context.Context, meta *MessageMeta) (*PendingQuestion, bool, error) {
	keys, err := PendingTakeScopes(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve pending image scopes: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	var found *PendingRecord

	for _, key := range keys {
		item, ok := s.items[key]
		if ok && found == nil {
			found = item
		}
	}

	if found == nil {
		return nil, false, nil
	}

	for _, key := range keys {
		delete(s.items, key)
	}

	if s.now().Sub(found.StoredAt) > PendingTTL {
		return nil, false, nil
	}

	return found.ToQuestion(), true, nil
}

func (s *InMemoryPendingStore) HasKey(key string) bool {
	s.mu.Lock()
	defer s.mu.Unlock()

	_, ok := s.items[key]

	return ok
}

func (s *InMemoryPendingStore) SetNow(fn func() time.Time) {
	s.now = fn
}
