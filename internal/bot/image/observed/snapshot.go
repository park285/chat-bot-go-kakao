package observed

import (
	"net/url"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type MessageSnapshot struct {
	RoomID                 string `json:"roomId"`
	ThreadID               string `json:"threadId"`
	ThreadScope            int    `json:"threadScope"`
	ObservedThreadID       string `json:"observedThreadId"`
	ChatLogID              string `json:"chatLogId"`
	RoomType               string `json:"roomType"`
	RoomLinkID             string `json:"roomLinkId"`
	UserID                 string `json:"userId"`
	CanonicalMessageID     string `json:"canonicalMessageId"`
	ThreadFromChatLogGraft bool   `json:"threadFromChatLogGraft"`
	ThreadIdentityKnown    bool   `json:"threadIdentityKnown"`
	ThreadRepliesEnabled   bool   `json:"threadRepliesEnabled"`
	ThreadRepliesKnown     bool   `json:"threadRepliesKnown"`
}

func SnapshotMessage(meta *types.MessageContext) MessageSnapshot {
	if meta == nil {
		return MessageSnapshot{}
	}

	return MessageSnapshot{
		RoomID:                 meta.RoomID,
		ThreadID:               meta.ThreadID,
		ThreadScope:            meta.ThreadScope,
		ObservedThreadID:       meta.ObservedThreadID,
		ChatLogID:              meta.ChatLogID,
		RoomType:               meta.RoomType,
		RoomLinkID:             meta.RoomLinkID,
		UserID:                 meta.UserID,
		CanonicalMessageID:     meta.CanonicalMessageID,
		ThreadFromChatLogGraft: meta.ThreadFromChatLogGraft,
		ThreadIdentityKnown:    true,
		ThreadRepliesEnabled:   meta.ThreadRepliesEnabled,
		ThreadRepliesKnown:     meta.ThreadRepliesKnown,
	}
}

func (m *MessageSnapshot) ToMessageMeta() types.MessageContext {
	if m == nil {
		return types.MessageContext{}
	}

	threadFromChatLogGraft := m.ThreadFromChatLogGraft || !m.ThreadIdentityKnown

	return types.MessageContext{
		RoomID:                 m.RoomID,
		ThreadID:               m.ThreadID,
		ThreadScope:            m.ThreadScope,
		ObservedThreadID:       m.ObservedThreadID,
		ChatLogID:              m.ChatLogID,
		RoomType:               m.RoomType,
		RoomLinkID:             m.RoomLinkID,
		UserID:                 m.UserID,
		CanonicalMessageID:     m.CanonicalMessageID,
		ThreadFromChatLogGraft: threadFromChatLogGraft,
		ThreadRepliesEnabled:   m.ThreadRepliesEnabled,
		ThreadRepliesKnown:     m.ThreadRepliesKnown,
	}
}

func EscapeKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}
