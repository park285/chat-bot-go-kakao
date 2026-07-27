package observed

import (
	"context"
	"fmt"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type InMemoryStore struct {
	mu    sync.Mutex
	items map[string]*Record
	now   func() time.Time
}

func NewInMemoryStore() *InMemoryStore {
	return &InMemoryStore{
		items: make(map[string]*Record),
		now:   time.Now,
	}
}

func (s *InMemoryStore) Store(_ context.Context, meta *types.MessageContext, imageURL string) error {
	key, err := StoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve observed image key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := s.now()
	for candidate, item := range s.items {
		if now.Sub(item.StoredAt) > TTL {
			delete(s.items, candidate)
		}
	}

	record := NewRecord(imageURL, meta, now)

	s.items[key] = &record

	return nil
}

func (s *InMemoryStore) Get(_ context.Context, meta *types.MessageContext) (string, bool, error) {
	key, err := LookupKey(meta)
	if err != nil {
		return "", false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	record, ok := s.items[key]
	if !ok || record == nil {
		return "", false, nil
	}

	if s.now().Sub(record.StoredAt) > TTL {
		delete(s.items, key)

		return "", false, nil
	}

	return record.ImageURL, true, nil
}

func (s *InMemoryStore) SetNow(fn func() time.Time) {
	s.now = fn
}
