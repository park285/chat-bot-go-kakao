package image

import (
	"net/url"
	"strings"
)

type PendingMeta struct {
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
	ThreadRepliesEnabled   bool   `json:"threadRepliesEnabled"`
	ThreadRepliesKnown     bool   `json:"threadRepliesKnown"`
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
		CanonicalMessageID:     meta.CanonicalMessageID,
		ThreadFromChatLogGraft: meta.ThreadFromChatLogGraft,
		ThreadRepliesEnabled:   meta.ThreadRepliesEnabled,
		ThreadRepliesKnown:     meta.ThreadRepliesKnown,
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
		CanonicalMessageID:     m.CanonicalMessageID,
		ThreadFromChatLogGraft: m.ThreadFromChatLogGraft,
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
