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

// replyDedupSeed는 draw 이미지 reply의 dedup seed로 canonical message ID만 쓴다. 값이 없으면 빈 seed이고,
// 빈 clientRequestId는 전송 경계(image.SendWithClientRequestIDReissue)에서 거절된다. 이전의 chatLogID와
// room·user·thread 합성("fb") 폴백은 stack-audit 2026-09-26(T17)에서 삭제했다.
func replyDedupSeed(meta *types.MessageContext) string {
	return strings.TrimSpace(meta.CanonicalMessageID)
}
