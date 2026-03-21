package bot

import (
	"strings"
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
	items map[string]*pendingImageQuestion // key: roomID/threadID/userID scope
}

func newPendingImageStore() *pendingImageStore {
	return &pendingImageStore{items: make(map[string]*pendingImageQuestion)}
}

func pendingImageKey(meta *messageContext) string {
	if meta == nil {
		return ""
	}

	parts := []string{
		strings.TrimSpace(meta.roomID),
		strings.TrimSpace(meta.threadID),
		strings.TrimSpace(meta.userID),
	}

	filtered := make([]string, 0, len(parts))
	for _, part := range parts {
		if part == "" {
			continue
		}

		filtered = append(filtered, part)
	}

	if len(filtered) == 0 {
		return ""
	}

	return strings.Join(filtered, ":")
}

// Store는 사용자의 이미지 질문을 pending 상태로 저장한다.
func (s *pendingImageStore) Store(prompt string, meta *messageContext) {
	key := pendingImageKey(meta)
	if key == "" {
		return
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	now := time.Now()

	for id, item := range s.items {
		if now.Sub(item.storedAt) > pendingImageTTL {
			delete(s.items, id)
		}
	}

	s.items[key] = &pendingImageQuestion{
		prompt:   prompt,
		meta:     meta,
		storedAt: now,
	}
}

// Take는 TTL 이내의 pending 질문을 반환하고 삭제한다.
func (s *pendingImageStore) Take(meta *messageContext) (*pendingImageQuestion, bool) {
	key := pendingImageKey(meta)
	if key == "" {
		return nil, false
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	item, ok := s.items[key]
	if !ok {
		return nil, false
	}

	delete(s.items, key)

	if time.Since(item.storedAt) > pendingImageTTL {
		return nil, false
	}

	return item, true
}
