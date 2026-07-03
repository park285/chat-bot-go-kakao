package image

import (
	"net/url"
	"strings"
)

type PendingMeta struct {
	RoomID           string `json:"roomId"`
	ThreadID         string `json:"threadId"`
	ThreadScope      int    `json:"threadScope"`
	ObservedThreadID string `json:"observedThreadId"`
	ChatLogID        string `json:"chatLogId"`
	UserID           string `json:"userId"`
}

func SnapshotPendingMeta(meta *MessageMeta) PendingMeta {
	if meta == nil {
		return PendingMeta{}
	}

	return PendingMeta{
		RoomID:           meta.RoomID,
		ThreadID:         meta.ThreadID,
		ThreadScope:      meta.ThreadScope,
		ObservedThreadID: meta.ObservedThreadID,
		ChatLogID:        meta.ChatLogID,
		UserID:           meta.UserID,
	}
}

func (m *PendingMeta) ToMessageMeta() MessageMeta {
	if m == nil {
		return MessageMeta{}
	}

	return MessageMeta{
		RoomID:           m.RoomID,
		ThreadID:         m.ThreadID,
		ThreadScope:      m.ThreadScope,
		ObservedThreadID: m.ObservedThreadID,
		ChatLogID:        m.ChatLogID,
		UserID:           m.UserID,
	}
}

func EscapeKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}
