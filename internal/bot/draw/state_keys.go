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

	legacy, err := drawStateScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve legacy draw state lookup scopes: %w", err)
	}

	return appendUniqueDrawStateKeys(keys, legacy), nil
}

func drawStateScopes(meta *types.MessageContext) ([]string, error) {
	keys, err := drawStateScopesWithBuilder(meta, func(encodedRoom, encodedUser, scope string) string {
		return drawStateKeyPrefix + encodedRoom + ":" + scope + ":" + encodedUser
	})
	if err != nil {
		return nil, fmt.Errorf("build legacy draw state scopes: %w", err)
	}

	return keys, nil
}

func drawStateTaggedScopes(meta *types.MessageContext) ([]string, error) {
	keys, err := drawStateScopesWithBuilder(meta, func(encodedRoom, encodedUser, scope string) string {
		return drawStateKeyPrefix + "{" + encodedRoom + ":" + encodedUser + "}:" + scope + ":" + encodedUser
	})
	if err != nil {
		return nil, fmt.Errorf("build tagged draw state scopes: %w", err)
	}

	return keys, nil
}

func drawStateScopesWithBuilder(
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

func appendUniqueDrawStateKeys(keys, additional []string) []string {
	seen := make(map[string]struct{}, len(keys)+len(additional))
	result := make([]string, 0, len(keys)+len(additional))

	for _, group := range [][]string{keys, additional} {
		for _, key := range group {
			if _, ok := seen[key]; ok {
				continue
			}

			seen[key] = struct{}{}
			result = append(result, key)
		}
	}

	return result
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
