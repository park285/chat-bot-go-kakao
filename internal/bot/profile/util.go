package profile

import (
	"strings"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
)

func NormalizeEventTimestamp(timestamp int64) int64 {
	const millisecondEpochThreshold = int64(1_000_000_000_000)

	if timestamp >= millisecondEpochThreshold || timestamp <= -millisecondEpochThreshold {
		return timestamp / 1000
	}

	return timestamp
}

func FormatNicknameHistoryTimestamp(timestamp int64) string {
	return time.Unix(NormalizeEventTimestamp(timestamp), 0).In(nicknameHistoryTimeZone).Format("060102 15:04")
}

func nicknameHistoryDisplayValue(value, placeholder string) string {
	trimmed := displayNickname(value)
	if trimmed == "" {
		return placeholder
	}

	return trimmed
}

func displayNickname(value string) string {
	return strings.TrimSpace(plaintext.StripBidiControls(value))
}

func normalizeStringSet(values []string) map[string]struct{} {
	return bottypes.NormalizeStringSet(values)
}
