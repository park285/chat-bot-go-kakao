package image

import (
	"context"
	"fmt"
	"sync"
	"time"
)

type InMemoryObservedStore struct {
	mu    sync.Mutex
	items map[string]*ObservedRecord
	now   func() time.Time
}

func NewInMemoryObservedStore() *InMemoryObservedStore {
	return &InMemoryObservedStore{
		items: make(map[string]*ObservedRecord),
		now:   time.Now,
	}
}

func (s *InMemoryObservedStore) Store(_ context.Context, meta *MessageMeta, imageURL string) error {
	key, err := ObservedStoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve observed image key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := s.now()
	for candidate, item := range s.items {
		if now.Sub(item.StoredAt) > ObservedTTL {
			delete(s.items, candidate)
		}
	}

	record := NewObservedRecord(imageURL, meta, now)

	s.items[key] = &record

	return nil
}

//nolint:gocritic // bool=false로 미존재를 표현하는 저장소 계약이다.
func (s *InMemoryObservedStore) Get(_ context.Context, meta *MessageMeta) (string, bool, error) {
	key, err := ObservedLookupKey(meta)
	if err != nil {
		return "", false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	record, ok := s.items[key]
	if !ok || record == nil {
		return "", false, nil
	}

	if s.now().Sub(record.StoredAt) > ObservedTTL {
		delete(s.items, key)

		return "", false, nil
	}

	return record.ImageURL, true, nil
}

func (s *InMemoryObservedStore) SetNow(fn func() time.Time) {
	s.now = fn
}
