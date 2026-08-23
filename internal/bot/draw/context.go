package draw

import (
	"context"
	"strconv"
	"strings"

	stringutil "github.com/park285/shared-go/v2/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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

func replyClientRequestID(meta *types.MessageContext, kind, payload string) string {
	if meta == nil {
		return ""
	}

	seed := replyDedupSeed(meta)
	if seed == "" {
		return ""
	}

	parts := []string{
		"chatbotgo",
		stringutil.TruncatedHash(seed),
		strings.TrimSpace(kind),
		stringutil.TruncatedHash(payload),
	}

	return strings.Join(parts, ":")
}

func replyDedupSeed(meta *types.MessageContext) string {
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
