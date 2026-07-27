package draw

import (
	"fmt"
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

func drawStateStoreKeys(meta *types.MessageContext) ([]string, error) {
	keys, err := drawStateTaggedScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve draw state store keys: %w", err)
	}

	return keys, nil
}

func drawStateLookupScopes(meta *types.MessageContext) ([]string, error) {
	keys, err := drawStateTaggedScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve draw state lookup scopes: %w", err)
	}

	return keys, nil
}

func drawStateTaggedScopes(meta *types.MessageContext) ([]string, error) {
	keys, err := buildDrawStateKeys(meta, func(encodedRoom, encodedUser, scope string) string {
		return drawStateKeyPrefix + "{" + encodedRoom + ":" + encodedUser + "}:" + scope + ":" + encodedUser
	})
	if err != nil {
		return nil, fmt.Errorf("build tagged draw state scopes: %w", err)
	}

	return keys, nil
}

func buildDrawStateKeys(
	meta *types.MessageContext,
	build func(encodedRoom, encodedUser, scope string) string,
) ([]string, error) {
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

	if tid := strings.TrimSpace(meta.ObservedThreadID); tid != "" {
		keys := []string{build(encodedRoom, encodedUser, pendingScopeThread+escapeDrawStateKeyPart(tid))}

		if isOpenChat(meta) {
			keys = append(keys, build(encodedRoom, encodedUser, pendingScopeAnchor+escapeDrawStateKeyPart(tid)))
		}

		return keys, nil
	}

	if tid := strings.TrimSpace(meta.ThreadID); tid != "" {
		return []string{build(encodedRoom, encodedUser, pendingScopeThread+escapeDrawStateKeyPart(tid))}, nil
	}

	if isOpenChat(meta) {
		if anchor := strings.TrimSpace(meta.ChatLogID); anchor != "" {
			return []string{build(encodedRoom, encodedUser, pendingScopeAnchor+escapeDrawStateKeyPart(anchor))}, nil
		}
	}

	return []string{build(encodedRoom, encodedUser, pendingScopeRoomRoot)}, nil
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
