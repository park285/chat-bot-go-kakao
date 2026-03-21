package bot

import (
	"sync"
	"time"
)

const pendingImageTTL = 30 * time.Second

const (
	pendingScopeThread   = "thread:"
	pendingScopeAnchor   = "anchor:"
	pendingScopeRoomRoot = "room-root"
)

type pendingImageQuestion struct {
	prompt   string
	meta     *messageContext
	storedAt time.Time
}

type pendingImageStore struct {
	mu    sync.Mutex
	items map[string]*pendingImageQuestion // key: roomID/conversationScope/userID
}

func newPendingImageStore() *pendingImageStore {
	return &pendingImageStore{items: make(map[string]*pendingImageQuestion)}
}

func pendingImageKey(meta *messageContext) string {
	scopes := pendingImageLookupScopes(meta)
	if len(scopes) == 0 {
		return ""
	}

	return scopes[0]
}

func pendingImageLookupScopes(meta *messageContext) []string {
	if meta == nil {
		return nil
	}

	room := meta.roomID
	user := meta.userID

	if room == "" || user == "" {
		return nil
	}

	build := func(scope string) string {
		return room + ":" + scope + ":" + user
	}

	if tid := meta.observedThreadID; tid != "" {
		keys := []string{build(pendingScopeThread + tid)}

		if isOpenChat(meta) {
			keys = append(keys, build(pendingScopeAnchor+tid))
		}

		return keys
	}

	if isOpenChat(meta) {
		if anchor := meta.chatLogID; anchor != "" {
			return []string{build(pendingScopeAnchor + anchor)}
		}
	}

	return []string{build(pendingScopeRoomRoot)}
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
	keys := pendingImageLookupScopes(meta)
	if len(keys) == 0 {
		return nil, false
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	var (
		item *pendingImageQuestion
		ok   bool
		key  string
	)

	for _, candidate := range keys {
		item, ok = s.items[candidate]
		if ok {
			key = candidate
			break
		}
	}

	if !ok {
		return nil, false
	}

	delete(s.items, key)

	if time.Since(item.storedAt) > pendingImageTTL {
		return nil, false
	}

	return item, true
}
