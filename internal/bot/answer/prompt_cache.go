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

	for _, part := range parts {
		if part != "" {
			return sharedPromptCacheKey
		}
	}

	return ""
}
