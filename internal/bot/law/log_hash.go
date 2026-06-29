package law

import (
	"crypto/sha256"
	"encoding/hex"
	"log/slog"
	"strings"
)

func normalizeForLog(value string) string {
	return strings.Join(strings.Fields(strings.TrimSpace(value)), " ")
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
	return slog.StringValue(hashForLog(string(h)))
}
