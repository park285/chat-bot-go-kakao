package draw

import (
	"net/url"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func snapshotDrawStateMeta(meta *types.MessageContext) drawStateMeta {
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

func drawStateMetaToMessageMeta(meta drawStateMeta) *types.MessageContext {
	return &types.MessageContext{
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

func drawStateKeys(meta *types.MessageContext) ([]string, error) {
	if meta == nil {
		return nil, ErrDrawStateCoordinationKey
	}

	room := strings.TrimSpace(meta.RoomID)
	user := strings.TrimSpace(meta.UserID)

	if room == "" || user == "" {
		return nil, ErrDrawStateCoordinationKey
	}

	encodedUser := escapeDrawStateKeyPart(user)
	prefix := drawStateKeyPrefix + "{" + escapeDrawStateKeyPart(room) + ":" + encodedUser + "}:"
	suffix := ":" + encodedUser

	if tid := strings.TrimSpace(meta.ObservedThreadID); tid != "" {
		keys := []string{prefix + pendingScopeThread + escapeDrawStateKeyPart(tid) + suffix}

		if types.IsOpenChatContext(meta) {
			keys = append(keys, prefix+pendingScopeAnchor+escapeDrawStateKeyPart(tid)+suffix)
		}

		return keys, nil
	}

	if tid := strings.TrimSpace(meta.ThreadID); tid != "" {
		return []string{prefix + pendingScopeThread + escapeDrawStateKeyPart(tid) + suffix}, nil
	}

	if types.IsOpenChatContext(meta) {
		if anchor := strings.TrimSpace(meta.ChatLogID); anchor != "" {
			return []string{prefix + pendingScopeAnchor + escapeDrawStateKeyPart(anchor) + suffix}, nil
		}
	}

	return []string{prefix + pendingScopeRoomRoot + suffix}, nil
}

func escapeDrawStateKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}

func isTaggedDrawStateKey(key string) bool {
	suffix := strings.TrimPrefix(key, drawStateKeyPrefix)
	return suffix != key && strings.HasPrefix(suffix, "{") && strings.Contains(suffix, "}:")
}

func truncateDrawStatePrompt(prompt string) string {
	const maxRunes = 4000

	if utf8.RuneCountInString(prompt) <= maxRunes {
		return strings.TrimSpace(prompt)
	}

	runes := []rune(prompt)

	return strings.TrimSpace(string(runes[:maxRunes]))
}
