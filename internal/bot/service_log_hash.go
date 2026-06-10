package bot

import (
	"crypto/sha256"
	"encoding/hex"
	"log/slog"
	"strings"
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

// 레벨 미달로 버려지는 레코드에서 SHA-256 선평가를 피하기 위해 emit 시점에 해시한다.
type lazyHash string

func (h lazyHash) LogValue() slog.Value {
	return slog.StringValue(hashForLog(string(h)))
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
