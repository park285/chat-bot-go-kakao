//nolint:wsl_v5 // 메모리 저장소는 잠금과 갱신을 인접하게 둔다.
package bot

import (
	"context"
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
	key := pendingImageKey(meta)
	if key == "" {
		return nil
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
	s.items[key] = &record

	return nil
}

//nolint:nilnil // bool=false로 미존재를 표현하는 저장소 계약이다.
func (s *inMemoryPendingImageStore) Take(_ context.Context, meta *messageContext) (*pendingImageQuestion, bool, error) {
	keys := pendingImageLookupScopes(meta)
	if len(keys) == 0 {
		return nil, false, nil
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	for _, key := range keys {
		item, ok := s.items[key]
		if !ok {
			continue
		}

		delete(s.items, key)
		if s.now().Sub(item.StoredAt) > pendingImageTTL {
			return nil, false, nil
		}

		return item.toQuestion(), true, nil
	}

	return nil, false, nil
}
