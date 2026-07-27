package bot

import (
	"strings"

	stringutil "github.com/park285/shared-go/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func promptCacheKey(meta *types.MessageContext) string {
	if meta.ActiveSessionID != "" {
		parts := []string{meta.ActiveSessionID}
		if meta.SessionModel != "" {
			parts = append(parts, meta.SessionModel)
		}

		return "kakao:" + stringutil.TruncatedLogHash(strings.Join(parts, ":"))
	}

	parts := []string{
		strings.TrimSpace(meta.RoomID),
		meta.SessionThreadKey(),
		strings.TrimSpace(meta.UserID),
	}

	filtered := make([]string, 0, len(parts))
	for _, part := range parts {
		if part == "" {
			continue
		}

		filtered = append(filtered, part)
	}

	if len(filtered) == 0 {
		return ""
	}

	return "kakao:" + stringutil.TruncatedLogHash(strings.Join(filtered, ":"))
}
