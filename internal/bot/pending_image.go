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
	items map[string]*pendingImageQuestion // key: roomID/conversationScope/userID
}

func newPendingImageStore() *pendingImageStore {
	return &pendingImageStore{items: make(map[string]*pendingImageQuestion)}
}

func pendingImageKey(meta *messageContext) string {
	if meta == nil {
		return ""
	}

	room := strings.TrimSpace(meta.roomID)
	user := strings.TrimSpace(meta.userID)
	scope := pendingImageScope(meta)

	if room == "" || user == "" || scope == "" {
		return ""
	}

	return room + ":" + scope + ":" + user
}

func pendingImageLookupKeys(meta *messageContext) []string {
	if meta == nil {
		return nil
	}

	room := strings.TrimSpace(meta.roomID)

	user := strings.TrimSpace(meta.userID)
	if room == "" || user == "" {
		return nil
	}

	scopes := pendingImageLookupScopes(meta)
	if len(scopes) == 0 {
		return nil
	}

	keys := make([]string, 0, len(scopes))
	for _, scope := range scopes {
		if scope == "" {
			continue
		}

		keys = append(keys, room+":"+scope+":"+user)
	}

	return keys
}

func pendingImageScope(meta *messageContext) string {
	if meta == nil {
		return ""
	}

	if threadID := strings.TrimSpace(meta.observedThreadID); threadID != "" {
		return "thread:" + threadID
	}

	if isOpenChat(meta) {
		if anchor := strings.TrimSpace(meta.chatLogID); anchor != "" {
			return "anchor:" + anchor
		}
	}

	return "room-root"
}

func pendingImageLookupScopes(meta *messageContext) []string {
	if meta == nil {
		return nil
	}

	if threadID := strings.TrimSpace(meta.observedThreadID); threadID != "" {
		scopes := []string{"thread:" + threadID}

		if isOpenChat(meta) {
			scopes = append(scopes, "anchor:"+threadID)
		}

		return scopes
	}

	if isOpenChat(meta) {
		if anchor := strings.TrimSpace(meta.chatLogID); anchor != "" {
			return []string{"anchor:" + anchor}
		}
	}

	return []string{"room-root"}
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
	keys := pendingImageLookupKeys(meta)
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
