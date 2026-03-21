package bot

import (
	"sync"
	"time"
)

const pendingImageTTL = 30 * time.Second

type pendingImageQuestion struct {
	prompt   string
	meta     *messageContext
	storedAt time.Time
}

type pendingImageStore struct {
	mu    sync.Mutex
	items map[string]*pendingImageQuestion // key: userID
}

func newPendingImageStore() *pendingImageStore {
	return &pendingImageStore{items: make(map[string]*pendingImageQuestion)}
}

// Store는 사용자의 이미지 질문을 pending 상태로 저장한다.
func (s *pendingImageStore) Store(userID, prompt string, meta *messageContext) {
	s.mu.Lock()
	defer s.mu.Unlock()

	now := time.Now()

	for id, item := range s.items {
		if now.Sub(item.storedAt) > pendingImageTTL {
			delete(s.items, id)
		}
	}

	s.items[userID] = &pendingImageQuestion{
		prompt:   prompt,
		meta:     meta,
		storedAt: now,
	}
}

// Take는 TTL 이내의 pending 질문을 반환하고 삭제한다.
func (s *pendingImageStore) Take(userID string) (*pendingImageQuestion, bool) {
	s.mu.Lock()
	defer s.mu.Unlock()

	item, ok := s.items[userID]
	if !ok {
		return nil, false
	}

	delete(s.items, userID)

	if time.Since(item.storedAt) > pendingImageTTL {
		return nil, false
	}

	return item, true
}
