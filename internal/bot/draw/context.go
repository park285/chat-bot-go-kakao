package draw

import (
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

func imageReplyRequestID(meta *types.MessageContext, payload string) string {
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
		"image",
		stringutil.TruncatedHash(payload),
	}

	return strings.Join(parts, ":")
}

// replyDedupSeed는 canonical message ID만 쓴다. 값이 없으면 빈 seed를 반환하고 전송 경계가 거절한다.
func replyDedupSeed(meta *types.MessageContext) string {
	return strings.TrimSpace(meta.CanonicalMessageID)
}
