package image

import (
	"errors"
	"fmt"
	"net/url"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	PendingTTL           = 30 * time.Second
	PendingKeyPrefix     = "bot:pending:image:"
	pendingScopeThread   = "thread:"
	pendingScopeAnchor   = "anchor:"
	pendingScopeRoomRoot = "room-root"
)

var ErrPendingCoordinationKey = errors.New("pending image coordination key unavailable")

type PendingQuestion struct {
	Prompt   string
	Kind     parse.CommandKind
	Meta     MessageMeta
	StoredAt time.Time
}

type PendingMeta struct {
	RoomID                 string `json:"roomId"`
	ThreadID               string `json:"threadId"`
	ThreadScope            int    `json:"threadScope"`
	ObservedThreadID       string `json:"observedThreadId"`
	ChatLogID              string `json:"chatLogId"`
	RoomType               string `json:"roomType"`
	RoomLinkID             string `json:"roomLinkId"`
	UserID                 string `json:"userId"`
	ThreadFromChatLogGraft bool   `json:"threadFromChatLogGraft"`
}

type PendingRecord struct {
	Prompt   string            `json:"prompt"`
	Kind     parse.CommandKind `json:"kind,omitempty"`
	Meta     PendingMeta       `json:"meta"`
	StoredAt time.Time         `json:"storedAt"`
}

func SnapshotPendingMeta(meta *MessageMeta) PendingMeta {
	if meta == nil {
		return PendingMeta{}
	}

	return PendingMeta{
		RoomID:                 meta.RoomID,
		ThreadID:               meta.ThreadID,
		ThreadScope:            meta.ThreadScope,
		ObservedThreadID:       meta.ObservedThreadID,
		ChatLogID:              meta.ChatLogID,
		RoomType:               meta.RoomType,
		RoomLinkID:             meta.RoomLinkID,
		UserID:                 meta.UserID,
		ThreadFromChatLogGraft: meta.ThreadFromChatLogGraft,
	}
}

func (m *PendingMeta) ToMessageMeta() MessageMeta {
	if m == nil {
		return MessageMeta{}
	}

	return MessageMeta{
		RoomID:                 m.RoomID,
		ThreadID:               m.ThreadID,
		ThreadScope:            m.ThreadScope,
		ObservedThreadID:       m.ObservedThreadID,
		ChatLogID:              m.ChatLogID,
		RoomType:               m.RoomType,
		RoomLinkID:             m.RoomLinkID,
		UserID:                 m.UserID,
		ThreadFromChatLogGraft: m.ThreadFromChatLogGraft,
	}
}

func NewPendingRecord(prompt string, kind parse.CommandKind, meta *MessageMeta, now time.Time) PendingRecord {
	return PendingRecord{
		Prompt:   prompt,
		Kind:     NormalizePendingKind(kind),
		Meta:     SnapshotPendingMeta(meta),
		StoredAt: now,
	}
}

func (r *PendingRecord) ToQuestion() *PendingQuestion {
	if r == nil {
		return nil
	}

	return &PendingQuestion{
		Prompt:   r.Prompt,
		Kind:     NormalizePendingKind(r.Kind),
		Meta:     r.Meta.ToMessageMeta(),
		StoredAt: r.StoredAt,
	}
}

func NormalizePendingKind(kind parse.CommandKind) parse.CommandKind {
	switch kind {
	case parse.CommandDrawImageEdit:
		return parse.CommandDrawImageEdit
	default:
		return parse.CommandAskImage
	}
}

func PendingStoreKeys(meta *MessageMeta) ([]string, error) {
	keys, err := PendingScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve pending image store keys: %w", err)
	}

	return keys, nil
}

func PendingTakeScopes(meta *MessageMeta) ([]string, error) {
	keys, err := PendingScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve pending image take scopes: %w", err)
	}

	return keys, nil
}

func PendingScopes(meta *MessageMeta) ([]string, error) {
	if meta == nil {
		return nil, ErrPendingCoordinationKey
	}

	room := strings.TrimSpace(meta.RoomID)
	user := strings.TrimSpace(meta.UserID)

	if room == "" || user == "" {
		return nil, ErrPendingCoordinationKey
	}

	encodedRoom := EscapeKeyPart(room)
	encodedUser := EscapeKeyPart(user)

	build := func(scope string) string {
		return PendingKeyPrefix + encodedRoom + ":" + scope + ":" + encodedUser
	}

	if tid := strings.TrimSpace(meta.ObservedThreadID); tid != "" {
		keys := make([]string, 0, 2)

		keys = append(keys,
			build(pendingScopeThread+EscapeKeyPart(tid)),
			build(pendingScopeAnchor+EscapeKeyPart(tid)),
		)

		return keys, nil
	}

	if anchor := strings.TrimSpace(meta.ChatLogID); anchor != "" {
		return []string{build(pendingScopeAnchor + EscapeKeyPart(anchor))}, nil
	}

	return []string{build(pendingScopeRoomRoot)}, nil
}

func PendingLookupScopes(meta *MessageMeta) []string {
	scopes, err := PendingScopes(meta)
	if err != nil {
		return nil
	}

	return scopes
}

func EscapeKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}
