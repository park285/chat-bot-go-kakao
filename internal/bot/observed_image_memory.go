package bot

import (
	"context"
	"fmt"
	"sync"
	"time"
)

type inMemoryObservedImageStore struct {
	mu    sync.Mutex
	items map[string]*observedImageRecord
	now   func() time.Time
}

func newInMemoryObservedImageStore() *inMemoryObservedImageStore {
	return &inMemoryObservedImageStore{
		items: make(map[string]*observedImageRecord),
		now:   time.Now,
	}
}

func (s *inMemoryObservedImageStore) Store(_ context.Context, meta *messageContext, imageURL string) error {
	key, err := observedImageStoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve observed image key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := s.now()
	for candidate, item := range s.items {
		if now.Sub(item.StoredAt) > observedImageTTL {
			delete(s.items, candidate)
		}
	}

	record := newObservedImageRecord(imageURL, meta, now)

	s.items[key] = &record

	return nil
}

//nolint:gocritic // bool=false로 미존재를 표현하는 저장소 계약이다.
func (s *inMemoryObservedImageStore) Get(_ context.Context, meta *messageContext) (string, bool, error) {
	key, err := observedImageLookupKey(meta)
	if err != nil {
		return "", false, fmt.Errorf("resolve observed image lookup key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	record, ok := s.items[key]
	if !ok || record == nil {
		return "", false, nil
	}

	if s.now().Sub(record.StoredAt) > observedImageTTL {
		delete(s.items, key)

		return "", false, nil
	}

	return record.ImageURL, true, nil
}
