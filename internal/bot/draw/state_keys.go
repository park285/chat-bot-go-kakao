package draw

import (
	"fmt"
	"net/url"
	"strings"
	"unicode/utf8"
)

func snapshotDrawStateMeta(meta *MessageMeta) drawStateMeta {
	if meta == nil {
		return drawStateMeta{}
	}

	return drawStateMeta{
		RoomID:           meta.RoomID,
		ThreadID:         meta.ThreadID,
		ThreadScope:      meta.ThreadScope,
		ObservedThreadID: meta.ObservedThreadID,
		ChatLogID:        meta.ChatLogID,
		RoomType:         meta.RoomType,
		RoomLinkID:       meta.RoomLinkID,
		UserID:           meta.UserID,
	}
}

func drawStateMetaToMessageMeta(meta drawStateMeta) *MessageMeta {
	return &MessageMeta{
		RoomID:           meta.RoomID,
		ThreadID:         meta.ThreadID,
		ThreadScope:      meta.ThreadScope,
		ObservedThreadID: meta.ObservedThreadID,
		ChatLogID:        meta.ChatLogID,
		RoomType:         meta.RoomType,
		RoomLinkID:       meta.RoomLinkID,
		UserID:           meta.UserID,
	}
}

func drawStateStoreKeys(meta *MessageMeta) ([]string, error) {
	keys, err := drawStateScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve draw state store keys: %w", err)
	}

	return keys, nil
}

func drawStateLookupScopes(meta *MessageMeta) ([]string, error) {
	keys, err := drawStateScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve draw state lookup scopes: %w", err)
	}

	return keys, nil
}

func drawStateScopes(meta *MessageMeta) ([]string, error) {
	if meta == nil {
		return nil, ErrDrawStateCoordinationKey
	}

	room := strings.TrimSpace(meta.RoomID)
	user := strings.TrimSpace(meta.UserID)

	if room == "" || user == "" {
		return nil, ErrDrawStateCoordinationKey
	}

	encodedRoom := escapeDrawStateKeyPart(room)
	encodedUser := escapeDrawStateKeyPart(user)

	build := func(scope string) string {
		return drawStateKeyPrefix + encodedRoom + ":" + scope + ":" + encodedUser
	}

	if tid := strings.TrimSpace(meta.ObservedThreadID); tid != "" {
		keys := []string{build(pendingScopeThread + escapeDrawStateKeyPart(tid))}

		if isOpenChat(meta) {
			keys = append(keys, build(pendingScopeAnchor+escapeDrawStateKeyPart(tid)))
		}

		return keys, nil
	}

	if tid := strings.TrimSpace(meta.ThreadID); tid != "" {
		return []string{build(pendingScopeThread + escapeDrawStateKeyPart(tid))}, nil
	}

	if isOpenChat(meta) {
		if anchor := strings.TrimSpace(meta.ChatLogID); anchor != "" {
			return []string{build(pendingScopeAnchor + escapeDrawStateKeyPart(anchor))}, nil
		}
	}

	return []string{build(pendingScopeRoomRoot)}, nil
}

func escapeDrawStateKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}

func truncateDrawStatePrompt(prompt string) string {
	const maxRunes = 4000

	if utf8.RuneCountInString(prompt) <= maxRunes {
		return strings.TrimSpace(prompt)
	}

	runes := []rune(prompt)

	return strings.TrimSpace(string(runes[:maxRunes]))
}
