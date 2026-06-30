package bot

import (
	"crypto/sha256"
	"encoding/hex"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/loghash"
)

func normalizeForLog(value string) string {
	value = strings.Join(strings.Fields(strings.TrimSpace(value)), " ")
	return value
}

func hashForLog(value string) string {
	normalized := normalizeForLog(value)
	if normalized == "" {
		return ""
	}

	sum := sha256.Sum256([]byte(normalized))

	return hex.EncodeToString(sum[:])
}

type lazyHash string

func (h lazyHash) LogValue() slog.Value {
	return slog.StringValue(loghash.Hash(string(h)))
}

func promptCacheKey(meta *messageContext) string {
	if meta.ActiveSessionID != "" {
		parts := []string{meta.ActiveSessionID}
		if meta.SessionModel != "" {
			parts = append(parts, meta.SessionModel)
		}

		return "kakao:" + truncatedHash(strings.Join(parts, ":"))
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

	return "kakao:" + truncatedHash(strings.Join(filtered, ":"))
}

func truncatedHash(input string) string {
	const maxHexChars = 32

	sum := hashForLog(input)
	if len(sum) <= maxHexChars {
		return sum
	}

	return sum[:maxHexChars]
}
