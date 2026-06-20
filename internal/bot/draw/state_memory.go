package draw

import (
	"context"
	"fmt"
	"sync"
	"time"
)

type inMemoryDrawStateStore struct {
	mu    sync.Mutex
	items map[string]*drawStateRecord
	now   func() time.Time
}

func newInMemoryDrawStateStore() *inMemoryDrawStateStore {
	return &inMemoryDrawStateStore{
		items: make(map[string]*drawStateRecord),
		now:   time.Now,
	}
}

func NewInMemoryStateStore() StateRepository {
	return newInMemoryDrawStateStore()
}

func (s *inMemoryDrawStateStore) Store(_ context.Context, state *ImageState, meta *MessageMeta) error {
	keys, err := drawStateStoreKeys(meta)
	if err != nil {
		return fmt.Errorf("resolve draw state keys: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := s.now()
	s.deleteExpiredLocked(now)

	record := newDrawStateRecord(state, meta, now)
	s.storeRecordLocked(keys, &record)
	s.evictOverCapLocked()

	return nil
}

func (s *inMemoryDrawStateStore) evictOverCapLocked() {
	for len(s.items) > drawStateMaxRecords {
		var (
			oldestKey string
			oldestAt  time.Time
			found     bool
		)

		for key, item := range s.items {
			if !found || item.StoredAt.Before(oldestAt) {
				oldestKey = key
				oldestAt = item.StoredAt
				found = true
			}
		}

		if !found {
			return
		}

		delete(s.items, oldestKey)
	}
}

func (s *inMemoryDrawStateStore) deleteExpiredLocked(now time.Time) {
	for candidate, item := range s.items {
		if now.Sub(item.StoredAt) > drawStateTTL {
			delete(s.items, candidate)
		}
	}
}

func (s *inMemoryDrawStateStore) storeRecordLocked(keys []string, record *drawStateRecord) {
	for _, key := range keys {
		s.items[key] = record
	}
}

//nolint:nilnil // bool=false로 미존재를 표현하는 저장소 계약이다.
func (s *inMemoryDrawStateStore) Get(_ context.Context, meta *MessageMeta) (*ImageState, bool, error) {
	keys, err := drawStateLookupScopes(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve draw state scopes: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	var found *drawStateRecord

	for _, key := range keys {
		item, ok := s.items[key]
		if ok && found == nil {
			found = item
		}
	}

	if found == nil {
		return nil, false, nil
	}

	if s.now().Sub(found.StoredAt) > drawStateTTL {
		for _, key := range keys {
			delete(s.items, key)
		}

		return nil, false, nil
	}

	return found.toState(), true, nil
}
