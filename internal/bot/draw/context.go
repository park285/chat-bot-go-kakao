package draw

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"strconv"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sanitize"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	pendingScopeThread   = "thread:"
	pendingScopeAnchor   = "anchor:"
	pendingScopeRoomRoot = "room-root"

	messageRoleSystem    = "system"
	messageRoleUser      = "user"
	messageRoleAssistant = "assistant"
)

func replyContext(ctx context.Context) context.Context {
	return context.WithoutCancel(ctx)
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
		truncatedHash(seed),
		strings.TrimSpace(kind),
		truncatedHash(payload),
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

func truncatedHash(input string) string {
	const maxHexChars = 32

	sum := sha256.Sum256([]byte(input))

	return hex.EncodeToString(sum[:])[:maxHexChars]
}

func sessionTurnMessages(sess session.Session) []cliproxy.Message {
	var messages []cliproxy.Message

	if trimmed := strings.TrimSpace(sess.Summary); trimmed != "" {
		msg := sanitize.BuildUntrustedContextMessage("draw session memory", trimmed)
		if msg.Content != "" {
			messages = append(messages, msg)
		}
	}

	messages = append(messages, normalizeSessionTurns(sess.Turns)...)

	return messages
}

func normalizeSessionTurns(turns []session.Turn) []cliproxy.Message {
	messages := make([]cliproxy.Message, 0, len(turns))
	for _, turn := range turns {
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}

		role := strings.ToLower(strings.TrimSpace(turn.Role))
		if role != messageRoleAssistant {
			role = messageRoleUser
		}

		messages = append(messages, cliproxy.Message{Role: role, Content: turn.Content})
	}

	return messages
}
