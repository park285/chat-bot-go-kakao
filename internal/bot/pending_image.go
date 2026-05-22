package bot

import (
	"errors"
	"fmt"
	"net/url"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	pendingImageTTL       = 30 * time.Second
	pendingImageKeyPrefix = "bot:pending:image:"
	pendingScopeThread    = "thread:"
	pendingScopeAnchor    = "anchor:"
	pendingScopeRoomRoot  = "room-root"
)

var ErrPendingImageCoordinationKey = errors.New("pending image coordination key unavailable")

type pendingImageQuestion struct {
	prompt   string
	kind     parse.CommandKind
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
	Prompt   string            `json:"prompt"`
	Kind     parse.CommandKind `json:"kind,omitempty"`
	Meta     pendingImageMeta  `json:"meta"`
	StoredAt time.Time         `json:"storedAt"`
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

func newPendingImageRecord(prompt string, kind parse.CommandKind, meta *messageContext, now time.Time) pendingImageRecord {
	return pendingImageRecord{
		Prompt:   prompt,
		Kind:     normalizePendingImageKind(kind),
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
		kind:     normalizePendingImageKind(r.Kind),
		meta:     r.Meta.toMessageContext(),
		storedAt: r.StoredAt,
	}
}

func normalizePendingImageKind(kind parse.CommandKind) parse.CommandKind {
	switch kind {
	case parse.CommandDrawImageEdit:
		return parse.CommandDrawImageEdit
	default:
		return parse.CommandAskImage
	}
}

// pendingImageStoreKeys는 Store 시 저장할 키 목록을 반환한다.
func pendingImageStoreKeys(meta *messageContext) ([]string, error) {
	keys, err := pendingImageScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve pending image store keys: %w", err)
	}

	return keys, nil
}

// pendingImageTakeScopes는 Take 시 탐색할 키 목록을 반환한다.
func pendingImageTakeScopes(meta *messageContext) ([]string, error) {
	keys, err := pendingImageScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve pending image take scopes: %w", err)
	}

	return keys, nil
}

// pendingImageScopes는 pending image 키 목록을 생성한다.
// 키 형식: bot:pending:image:encodedRoom:scope:encodedUser.
func pendingImageScopes(meta *messageContext) ([]string, error) {
	if meta == nil {
		return nil, ErrPendingImageCoordinationKey
	}

	room := strings.TrimSpace(meta.roomID)
	user := strings.TrimSpace(meta.userID)

	if room == "" || user == "" {
		return nil, ErrPendingImageCoordinationKey
	}

	encodedRoom := escapePendingImageKeyPart(room)
	encodedUser := escapePendingImageKeyPart(user)

	build := func(scope string) string {
		return pendingImageKeyPrefix + encodedRoom + ":" + scope + ":" + encodedUser
	}

	if tid := strings.TrimSpace(meta.observedThreadID); tid != "" {
		keys := []string{build(pendingScopeThread + escapePendingImageKeyPart(tid))}

		keys = append(keys, build(pendingScopeAnchor+escapePendingImageKeyPart(tid)))

		return keys, nil
	}

	if anchor := strings.TrimSpace(meta.chatLogID); anchor != "" {
		return []string{build(pendingScopeAnchor + escapePendingImageKeyPart(anchor))}, nil
	}

	return []string{build(pendingScopeRoomRoot)}, nil
}

func pendingImageLookupScopes(meta *messageContext) []string {
	scopes, err := pendingImageScopes(meta)
	if err != nil {
		return nil
	}

	return scopes
}

func escapePendingImageKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}
