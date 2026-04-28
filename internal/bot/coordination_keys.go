package bot

import (
	"errors"
	"fmt"
	"net/url"
	"strings"
)

const (
	coordinationScopeThread   = "thread:"
	coordinationScopeAnchor   = "anchor:"
	coordinationScopeRoomRoot = "room-root"
)

type coordinationMeta struct {
	RoomID           string `json:"roomId"`
	ThreadID         string `json:"threadId"`
	ThreadScope      int    `json:"threadScope"`
	ObservedThreadID string `json:"observedThreadId"`
	ChatLogID        string `json:"chatLogId"`
	RoomType         string `json:"roomType"`
	RoomLinkID       string `json:"roomLinkId"`
	UserID           string `json:"userId"`
}

func snapshotCoordinationMeta(meta *messageContext) coordinationMeta {
	if meta == nil {
		return coordinationMeta{}
	}

	return coordinationMeta{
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

func (m *coordinationMeta) toMessageContext() messageContext {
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

type coordinationKeyOptions struct {
	prefix                  string
	unavailableErr          error
	includeThreadIDFallback bool
}

func coordinationScopes(meta *messageContext, opt coordinationKeyOptions) ([]string, error) {
	if meta == nil {
		return nil, opt.err()
	}

	room := strings.TrimSpace(meta.roomID)
	user := strings.TrimSpace(meta.userID)
	if room == "" || user == "" {
		return nil, opt.err()
	}

	encodedRoom := escapeCoordinationKeyPart(room)
	encodedUser := escapeCoordinationKeyPart(user)

	build := func(scope string) string {
		return opt.prefix + encodedRoom + ":" + scope + ":" + encodedUser
	}

	if tid := strings.TrimSpace(meta.observedThreadID); tid != "" {
		keys := []string{build(coordinationScopeThread + escapeCoordinationKeyPart(tid))}
		if isOpenChat(meta) {
			keys = append(keys, build(coordinationScopeAnchor+escapeCoordinationKeyPart(tid)))
		}

		return keys, nil
	}

	if opt.includeThreadIDFallback {
		if tid := strings.TrimSpace(meta.threadID); tid != "" {
			return []string{build(coordinationScopeThread + escapeCoordinationKeyPart(tid))}, nil
		}
	}

	if isOpenChat(meta) {
		if anchor := strings.TrimSpace(meta.chatLogID); anchor != "" {
			return []string{build(coordinationScopeAnchor + escapeCoordinationKeyPart(anchor))}, nil
		}
	}

	return []string{build(coordinationScopeRoomRoot)}, nil
}

func (o coordinationKeyOptions) err() error {
	if o.unavailableErr != nil {
		return o.unavailableErr
	}

	return errors.New("coordination key unavailable")
}

func escapeCoordinationKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}

func coordinationScopeError(label string, err error) error {
	if err == nil {
		return nil
	}

	return fmt.Errorf("resolve %s coordination scopes: %w", label, err)
}
