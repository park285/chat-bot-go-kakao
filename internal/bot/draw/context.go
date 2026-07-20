package draw

import (
	"context"
	"strconv"
	"strings"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	pendingScopeThread   = "thread:"
	pendingScopeAnchor   = "anchor:"
	pendingScopeRoomRoot = "room-root"

	messageRoleUser      = "user"
	messageRoleAssistant = "assistant"
)

func replyContext(ctx context.Context) context.Context {
	if ctx == nil {
		return context.Background()
	}

	return ctx
}

func replyClientRequestID(meta *MessageMeta, kind, payload string) string {
	if meta == nil {
		return ""
	}

	seed := replyDedupSeed(meta)
	if seed == "" {
		return ""
	}

	parts := []string{
		"chatbotgo",
		bottypes.TruncatedHash(seed),
		strings.TrimSpace(kind),
		bottypes.TruncatedHash(payload),
	}

	return strings.Join(parts, ":")
}

func replyDedupSeed(meta *MessageMeta) string {
	if chatLogID := strings.TrimSpace(meta.ChatLogID); chatLogID != "" {
		return chatLogID
	}

	roomID := strings.TrimSpace(meta.RoomID)
	if roomID == "" {
		return ""
	}

	return strings.Join([]string{
		"fb",
		roomID,
		strings.TrimSpace(meta.UserID),
		strings.TrimSpace(meta.ThreadID),
		strconv.Itoa(meta.ThreadScope),
	}, "\x1f")
}
