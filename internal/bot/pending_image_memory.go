package bot

import (
	"context"
	"fmt"
	"sync"
	"time"
)

type inMemoryPendingImageStore struct {
	mu    sync.Mutex
	items map[string]*pendingImageRecord
	now   func() time.Time
}

func newInMemoryPendingImageStore() *inMemoryPendingImageStore {
	return &inMemoryPendingImageStore{
		items: make(map[string]*pendingImageRecord),
		now:   time.Now,
	}
}

func (s *inMemoryPendingImageStore) Store(_ context.Context, prompt string, meta *messageContext) error {
	keys, err := pendingImageStoreKeys(meta)
	if err != nil {
		return fmt.Errorf("resolve pending image keys: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := s.now()
	for candidate, item := range s.items {
		if now.Sub(item.StoredAt) > pendingImageTTL {
			delete(s.items, candidate)
		}
	}

	record := newPendingImageRecord(prompt, meta, now)
	// 모든 scope 키에 동일 record 저장
	for _, key := range keys {
		s.items[key] = &record
	}

	return nil
}

//nolint:nilnil // bool=false로 미존재를 표현하는 저장소 계약이다.
func (s *inMemoryPendingImageStore) Take(_ context.Context, meta *messageContext) (*pendingImageQuestion, bool, error) {
	keys, err := pendingImageTakeScopes(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve pending image scopes: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	var found *pendingImageRecord

	for _, key := range keys {
		item, ok := s.items[key]
		if ok && found == nil {
			found = item
		}
	}

	if found == nil {
		return nil, false, nil
	}

	// 찾은 즉시 모든 scope 키 삭제 — 다른 scope에 남은 사본 방지
	for _, key := range keys {
		delete(s.items, key)
	}

	if s.now().Sub(found.StoredAt) > pendingImageTTL {
		return nil, false, nil
	}

	return found.toQuestion(), true, nil
}
