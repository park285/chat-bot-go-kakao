package answer

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const sharedPromptCacheKey = "kakao:v3"

func PromptCacheKey(meta *types.MessageContext) string {
	if meta == nil {
		return ""
	}

	if strings.TrimSpace(meta.ActiveSessionID) != "" {
		return sharedPromptCacheKey
	}

	parts := []string{
		strings.TrimSpace(meta.RoomID),
		meta.SessionThreadKey(),
		strings.TrimSpace(meta.UserID),
	}

	// 단일 공유 key가 동일한 prompt prefix를 conversation별로 다시 예열하지 않게 한다.
	for _, part := range parts {
		if part != "" {
			return sharedPromptCacheKey
		}
	}

	return ""
}
