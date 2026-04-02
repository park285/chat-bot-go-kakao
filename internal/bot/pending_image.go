//nolint:wsl_v5 // pending key 계산은 분기 묶음을 유지하는 편이 읽기 쉽다.
package bot

import (
	"net/url"
	"strings"
	"time"
)

const (
	pendingImageTTL       = 30 * time.Second
	pendingImageKeyPrefix = "bot:pending:image:"
	pendingScopeThread    = "thread:"
	pendingScopeAnchor    = "anchor:"
	pendingScopeRoomRoot  = "room-root"
)

type pendingImageQuestion struct {
	prompt   string
	meta     messageContext
	storedAt time.Time
}

type pendingImageMeta struct {
	RoomID           string `json:"roomId"`
	ThreadID         string `json:"threadId"`
	ThreadScope      int    `json:"threadScope"`
	ObservedThreadID string `json:"observedThreadId"`
	ChatLogID        string `json:"chatLogId"`
	RoomType         string `json:"roomType"`
	RoomLinkID       string `json:"roomLinkId"`
	UserID           string `json:"userId"`
}

type pendingImageRecord struct {
	Prompt   string           `json:"prompt"`
	Meta     pendingImageMeta `json:"meta"`
	StoredAt time.Time        `json:"storedAt"`
}

func snapshotPendingImageMeta(meta *messageContext) pendingImageMeta {
	if meta == nil {
		return pendingImageMeta{}
	}

	return pendingImageMeta{
		RoomID:           meta.roomID,
		ThreadID:         meta.threadID,
		ThreadScope:      meta.threadScope,
		ObservedThreadID: meta.observedThreadID,
		ChatLogID:        meta.chatLogID,
		RoomType:         meta.roomType,
		RoomLinkID:       meta.roomLinkID,
		UserID:           meta.userID,
	}
}

func (m *pendingImageMeta) toMessageContext() messageContext {
	if m == nil {
		return messageContext{}
	}

	return messageContext{
		roomID:           m.RoomID,
		threadID:         m.ThreadID,
		threadScope:      m.ThreadScope,
		observedThreadID: m.ObservedThreadID,
		chatLogID:        m.ChatLogID,
		roomType:         m.RoomType,
		roomLinkID:       m.RoomLinkID,
		userID:           m.UserID,
	}
}

func newPendingImageRecord(prompt string, meta *messageContext, now time.Time) pendingImageRecord {
	return pendingImageRecord{
		Prompt:   prompt,
		Meta:     snapshotPendingImageMeta(meta),
		StoredAt: now,
	}
}

func (r *pendingImageRecord) toQuestion() *pendingImageQuestion {
	if r == nil {
		return nil
	}

	return &pendingImageQuestion{
		prompt:   r.Prompt,
		meta:     r.Meta.toMessageContext(),
		storedAt: r.StoredAt,
	}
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

	room := strings.TrimSpace(meta.roomID)
	user := strings.TrimSpace(meta.userID)
	if room == "" || user == "" {
		return nil
	}

	encodedRoom := escapePendingImageKeyPart(room)
	encodedUser := escapePendingImageKeyPart(user)

	build := func(scope string) string {
		return pendingImageKeyPrefix + encodedRoom + ":" + scope + ":" + encodedUser
	}

	if tid := strings.TrimSpace(meta.observedThreadID); tid != "" {
		keys := []string{build(pendingScopeThread + escapePendingImageKeyPart(tid))}
		if isOpenChat(meta) {
			keys = append(keys, build(pendingScopeAnchor+escapePendingImageKeyPart(tid)))
		}

		return keys
	}

	if isOpenChat(meta) {
		if anchor := strings.TrimSpace(meta.chatLogID); anchor != "" {
			return []string{build(pendingScopeAnchor + escapePendingImageKeyPart(anchor))}
		}
	}

	return []string{build(pendingScopeRoomRoot)}
}

func escapePendingImageKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}
