package observed

import (
	"context"
	"fmt"
	"sync"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type InMemoryStore struct {
	mu         sync.Mutex
	items      map[string]*Record
	now        func() time.Time
	maxRecords int
}

func NewInMemoryStore() *InMemoryStore {
	return &InMemoryStore{
		items:      make(map[string]*Record),
		now:        time.Now,
		maxRecords: defaultRecordCapacity,
	}
}

func (s *InMemoryStore) StoreSources(_ context.Context, meta *types.MessageContext, sources []media.ImageSource) error {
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

	if _, exists := s.items[key]; !exists && len(s.items) >= s.maxRecords {
		s.evictOldest()
	}

	record, err := NewSourceRecord(sources, meta, now)
	if err != nil {
		return fmt.Errorf("create observed image record: %w", err)
	}

	s.items[key] = &record

	return nil
}

func (s *InMemoryStore) evictOldest() {
	var (
		oldestKey string
		oldestAt  time.Time
	)

	for key, record := range s.items {
		if record == nil || oldestKey == "" || record.StoredAt.Before(oldestAt) {
			oldestKey = key

			if record != nil {
				oldestAt = record.StoredAt
			}
		}
	}

	delete(s.items, oldestKey)
}

func (s *InMemoryStore) GetSources(_ context.Context, meta *types.MessageContext) ([]media.ImageSource, bool, error) {
	key, err := LookupKey(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	record, ok := s.items[key]
	if !ok || record == nil {
		return nil, false, nil
	}

	if s.now().Sub(record.StoredAt) > TTL {
		delete(s.items, key)

		return nil, false, nil
	}

	sources, err := record.ImageSources()
	if err != nil {
		return nil, false, fmt.Errorf("decode observed image sources: %w", err)
	}

	return sources, true, nil
}

func (s *InMemoryStore) SetNow(fn func() time.Time) {
	s.now = fn
}
